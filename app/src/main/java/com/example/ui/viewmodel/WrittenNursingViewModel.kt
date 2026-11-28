package com.example.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.AiWrittenNursingGenerator
import com.example.data.model.NursingEssayTopic
import com.example.data.model.WrittenEssayEvaluation
import com.example.data.model.WrittenNursingQuestion
import com.example.data.questionbank.DynamicWrittenQuestionStore
import com.example.data.questionbank.WrittenNursingQuestionBank
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

sealed class WrittenBuilderState {
    data object Idle : WrittenBuilderState()

    data class Running(
        val generatedThisRun: Int,
        val targetAdd: Int,
        val totalInBank: Int,
        val goalTotal: Int,
        val currentTopicKh: String
    ) : WrittenBuilderState()

    data class Paused(
        val generatedThisRun: Int,
        val totalInBank: Int,
        val goalTotal: Int
    ) : WrittenBuilderState()

    data class Completed(
        val generatedThisRun: Int,
        val totalInBank: Int,
        val goalTotal: Int
    ) : WrittenBuilderState()

    data class Error(
        val message: String,
        val generatedThisRun: Int,
        val totalInBank: Int,
        val goalTotal: Int
    ) : WrittenBuilderState()
}

class WrittenNursingViewModel(
    private val store: DynamicWrittenQuestionStore,
    private val aiGenerator: AiWrittenNursingGenerator
) : ViewModel() {

    private val _questions = MutableStateFlow(WrittenNursingQuestionBank.allQuestions)
    val questions: StateFlow<List<WrittenNursingQuestion>> = _questions.asStateFlow()

    private val _masteredIds = MutableStateFlow<Set<String>>(emptySet())
    val masteredIds: StateFlow<Set<String>> = _masteredIds.asStateFlow()

    private val _builderState = MutableStateFlow<WrittenBuilderState>(WrittenBuilderState.Idle)
    val builderState: StateFlow<WrittenBuilderState> = _builderState.asStateFlow()

    private val _evaluatingQuestionId = MutableStateFlow<String?>(null)
    val evaluatingQuestionId: StateFlow<String?> = _evaluatingQuestionId.asStateFlow()

    private val _evaluations = MutableStateFlow<Map<String, WrittenEssayEvaluation>>(emptyMap())
    val evaluations: StateFlow<Map<String, WrittenEssayEvaluation>> = _evaluations.asStateFlow()

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    private var buildJob: Job? = null
    private var evalJob: Job? = null

    init {
        viewModelScope.launch {
            val (persisted, mastered) = withContext(Dispatchers.IO) {
                store.loadAll() to store.loadMasteredIds()
            }
            if (persisted.isNotEmpty()) {
                WrittenNursingQuestionBank.registerDynamicQuestions(persisted)
            }
            _questions.value = WrittenNursingQuestionBank.allQuestions
            _masteredIds.value = mastered
        }
    }

    fun startBuildWrittenBank(
        topicFilter: NursingEssayTopic? = null,
        targetAddCount: Int = 25
    ) {
        if (buildJob?.isActive == true) return

        val goal = DynamicWrittenQuestionStore.GOAL_WRITTEN_NURSING
        val initialTotal = WrittenNursingQuestionBank.totalCount
        val remainingToGoal = (goal - initialTotal).coerceAtLeast(0)
        if (remainingToGoal == 0) {
            _builderState.value = WrittenBuilderState.Completed(
                generatedThisRun = 0,
                totalInBank = initialTotal,
                goalTotal = goal
            )
            _snackbarMessage.value = "ឃ្លាំងសំណួរសរសេរបកស្រាយគិលានុបដ្ឋាកមធ្យមមានគ្រប់ $goal សំណួររួចហើយ!"
            return
        }

        val effectiveTarget = targetAddCount.coerceIn(1, remainingToGoal)
        var generatedThisRun = 0

        buildJob = viewModelScope.launch {
            var consecutiveFailures = 0
            try {
                while (isActive && generatedThisRun < effectiveTarget && WrittenNursingQuestionBank.totalCount < goal) {
                    val chosenTopic = topicFilter ?: pickLeastCoveredTopic()
                    val currentTotal = WrittenNursingQuestionBank.totalCount
                    val stillNeeded = minOf(
                        effectiveTarget - generatedThisRun,
                        goal - currentTotal,
                        AiWrittenNursingGenerator.BATCH_SIZE
                    ).coerceAtLeast(1)

                    _builderState.value = WrittenBuilderState.Running(
                        generatedThisRun = generatedThisRun,
                        targetAdd = effectiveTarget,
                        totalInBank = currentTotal,
                        goalTotal = goal,
                        currentTopicKh = chosenTopic.shortTitleKh
                    )

                    val batch = try {
                        val avoid = WrittenNursingQuestionBank.recentSnippets(chosenTopic, limit = 30)
                        withContext(Dispatchers.IO) {
                            aiGenerator.generateWrittenBatch(
                                topic = chosenTopic,
                                count = stillNeeded,
                                avoidSnippets = avoid
                            )
                        }
                    } catch (e: TimeoutCancellationException) {
                        consecutiveFailures++
                        Log.w(TAG, "Timeout generating written nursing batch ($consecutiveFailures)", e)
                        if (consecutiveFailures >= MAX_RETRIES) {
                            val totalNow = WrittenNursingQuestionBank.totalCount
                            _builderState.value = WrittenBuilderState.Error(
                                message = "ការភ្ជាប់ AI យឺតពេក (អស់ពេលកំណត់)។ សំណួរដែលបង្កើតបានត្រូវបានរក្សាទុករួចហើយ។",
                                generatedThisRun = generatedThisRun,
                                totalInBank = totalNow,
                                goalTotal = goal
                            )
                            _snackbarMessage.value = "បានផ្អាកដោយសារអ៊ីនធឺណិតយឺត — សូមសាកល្បងបន្តម្តងទៀត។"
                            return@launch
                        }
                        delay(1200L * consecutiveFailures)
                        continue
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        consecutiveFailures++
                        Log.e(TAG, "Error generating written nursing batch ($consecutiveFailures)", e)
                        if (consecutiveFailures >= MAX_RETRIES) {
                            val totalNow = WrittenNursingQuestionBank.totalCount
                            _builderState.value = WrittenBuilderState.Error(
                                message = "មិនអាចបង្កើតសំណួរបន្ថែមបានទេ៖ ${e.localizedMessage ?: "សូមពិនិត្យអ៊ីនធឺណិត"}",
                                generatedThisRun = generatedThisRun,
                                totalInBank = totalNow,
                                goalTotal = goal
                            )
                            _snackbarMessage.value = "មិនអាចភ្ជាប់ AI បានទេ សូមពិនិត្យអ៊ីនធឺណិតរបស់អ្នក។"
                            return@launch
                        }
                        delay(1200L * consecutiveFailures)
                        continue
                    }

                    if (batch.isNotEmpty()) {
                        consecutiveFailures = 0
                        val beforeCount = WrittenNursingQuestionBank.totalCount
                        withContext(Dispatchers.IO) {
                            store.appendAndSave(batch)
                        }
                        WrittenNursingQuestionBank.registerDynamicQuestions(batch)
                        val afterCount = WrittenNursingQuestionBank.totalCount
                        val actuallyAdded = (afterCount - beforeCount).coerceAtLeast(0)
                        generatedThisRun += actuallyAdded
                        _questions.value = WrittenNursingQuestionBank.allQuestions

                        if (actuallyAdded == 0) {
                            consecutiveFailures++
                            if (consecutiveFailures >= MAX_RETRIES) break
                        }
                    } else {
                        consecutiveFailures++
                        if (consecutiveFailures >= MAX_RETRIES) {
                            val totalNow = WrittenNursingQuestionBank.totalCount
                            _builderState.value = WrittenBuilderState.Error(
                                message = "AI មិនបានបង្កើតសំណួរថ្មីទេ។ សូមសាកល្បងម្តងទៀត។",
                                generatedThisRun = generatedThisRun,
                                totalInBank = totalNow,
                                goalTotal = goal
                            )
                            return@launch
                        }
                    }
                }

                val finalTotal = WrittenNursingQuestionBank.totalCount
                _builderState.value = WrittenBuilderState.Completed(
                    generatedThisRun = generatedThisRun,
                    totalInBank = finalTotal,
                    goalTotal = goal
                )
                _snackbarMessage.value = "បានបង្កើត និងរក្សាទុកសំណួរថ្មីចំនួន $generatedThisRun សំណួរ (សរុប $finalTotal / $goal)!"
            } catch (e: CancellationException) {
                val totalNow = WrittenNursingQuestionBank.totalCount
                _builderState.value = WrittenBuilderState.Paused(
                    generatedThisRun = generatedThisRun,
                    totalInBank = totalNow,
                    goalTotal = goal
                )
                throw e
            }
        }
    }

    fun stopBuildWrittenBank() {
        buildJob?.cancel()
        buildJob = null
    }

    fun toggleMastered(questionId: String) {
        val updated = _masteredIds.value.toMutableSet().apply {
            if (!add(questionId)) remove(questionId)
        }
        _masteredIds.value = updated
        viewModelScope.launch(Dispatchers.IO) {
            store.saveMasteredIds(updated)
        }
    }

    fun evaluateUserAnswer(
        question: WrittenNursingQuestion,
        userAnswer: String
    ) {
        val trimmed = userAnswer.trim()
        if (trimmed.length < 5) {
            _snackbarMessage.value = "សូមសរសេរចម្លើយរបស់អ្នកយ៉ាងតិច ៥ តួអក្សរជាមុនសិន។"
            return
        }
        evalJob?.cancel()
        evalJob = viewModelScope.launch {
            _evaluatingQuestionId.value = question.id
            try {
                val evaluation = withContext(Dispatchers.IO) {
                    aiGenerator.evaluateUserEssay(question, trimmed)
                }
                _evaluations.update { current -> current + (question.id to evaluation) }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Failed to evaluate written answer", e)
                _snackbarMessage.value = "មិនអាចឱ្យ AI កែចម្លើយបានទេ៖ ${e.localizedMessage ?: "សូមពិនិត្យអ៊ីនធឺណិត"}"
            } finally {
                if (_evaluatingQuestionId.value == question.id) {
                    _evaluatingQuestionId.value = null
                }
            }
        }
    }

    fun clearSnackbar() {
        _snackbarMessage.value = null
    }

    private fun pickLeastCoveredTopic(): NursingEssayTopic =
        NursingEssayTopic.entries.minByOrNull { WrittenNursingQuestionBank.countByTopic(it) }
            ?: NursingEssayTopic.FUNDAMENTALS

    companion object {
        private const val TAG = "WrittenNursingVM"
        private const val MAX_RETRIES = 3
    }
}
