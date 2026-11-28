package com.example.ui.viewmodel

import android.os.SystemClock
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.AiQuestionGenerator
import com.example.data.model.ActiveExamSession
import com.example.data.model.BookmarkedQuestion
import com.example.data.model.CambodiaMinistry
import com.example.data.model.ExamAttempt
import com.example.data.model.ExamCategory
import com.example.data.model.ExamConfig
import com.example.data.model.ExamMode
import com.example.data.model.ExamQuestion
import com.example.data.model.ExamResultSummary
import com.example.data.model.HealthSpecialty
import com.example.data.model.HealthSpecialtyProgressStat
import com.example.data.model.MinistryProgressStat
import com.example.data.model.SubjectProgressStat
import com.example.data.model.UiState
import com.example.data.model.UserProfile
import com.example.data.questionbank.DynamicQuestionStore
import com.example.data.questionbank.KhmerExamQuestionBank
import com.example.data.repository.ExamDataSource
import com.example.ui.components.toKhmerNumber
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.math.roundToInt
import kotlin.random.Random

sealed interface AiGenerationState {
    data object Idle : AiGenerationState
    data class Generating(
        val generatedCount: Int,
        val targetCount: Int,
        val labelKh: String
    ) : AiGenerationState
    data class Error(val message: String) : AiGenerationState
}

sealed interface VaultBuilderState {
    data object Idle : VaultBuilderState
    data class Running(
        val generatedThisRun: Int,
        val targetAdd: Int,
        val totalInBank: Int,
        val goalTotal: Int,
        val currentTrackKh: String
    ) : VaultBuilderState
    data class Paused(
        val generatedThisRun: Int,
        val totalInBank: Int
    ) : VaultBuilderState
    data class Completed(
        val generatedThisRun: Int,
        val totalInBank: Int
    ) : VaultBuilderState
    data class Error(
        val message: String,
        val generatedThisRun: Int,
        val totalInBank: Int
    ) : VaultBuilderState
}

class ExamPrepViewModel(
    private val repository: ExamDataSource,
    val currentUserId: String,
    private val initialDisplayName: String,
    private val dynamicQuestionStore: DynamicQuestionStore? = null,
    private val aiQuestionGenerator: AiQuestionGenerator = AiQuestionGenerator(),
    private val bundledMcqLoader: (() -> List<ExamQuestion>)? = null,
    private val clockMillis: () -> Long = { SystemClock.elapsedRealtime() }
) : ViewModel() {

    val userProfile: StateFlow<UserProfile?> = repository.observeUserProfile(currentUserId)
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            Log.w(TAG, "Failed to observe user profile", firestoreError ?: error)
            emit(null)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
            initialValue = null
        )

    val attemptsState: StateFlow<UiState<List<ExamAttempt>>> =
        repository.observeExamAttempts(currentUserId)
            .map<List<ExamAttempt>, UiState<List<ExamAttempt>>> { UiState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, "Error observing exam attempts", rootError)
                emit(UiState.Error(rootError.message ?: "មិនអាចផ្ទុកប្រវត្តិប្រឡងបានទេ។"))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = UiState.Loading
            )

    val bookmarksState: StateFlow<UiState<List<BookmarkedQuestion>>> =
        repository.observeBookmarks(currentUserId)
            .map<List<BookmarkedQuestion>, UiState<List<BookmarkedQuestion>>> { UiState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, "Error observing bookmarks", rootError)
                emit(UiState.Error(rootError.message ?: "មិនអាចផ្ទុកសំណួរចំណាំបានទេ។"))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = UiState.Loading
            )

    private val _activeSession = MutableStateFlow<ActiveExamSession?>(null)
    val activeSession: StateFlow<ActiveExamSession?> = _activeSession.asStateFlow()

    private val _lastResult = MutableStateFlow<ExamResultSummary?>(null)
    val lastResult: StateFlow<ExamResultSummary?> = _lastResult.asStateFlow()

    private val _isSubmitting = MutableStateFlow(false)
    val isSubmitting: StateFlow<Boolean> = _isSubmitting.asStateFlow()

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    private val _autoAdvanceEnabled = MutableStateFlow(true)
    val autoAdvanceEnabled: StateFlow<Boolean> = _autoAdvanceEnabled.asStateFlow()

    private val _aiGenerationState = MutableStateFlow<AiGenerationState>(AiGenerationState.Idle)
    val aiGenerationState: StateFlow<AiGenerationState> = _aiGenerationState.asStateFlow()

    private val _isAutoRefreshingForExam = MutableStateFlow(false)
    val isAutoRefreshingForExam: StateFlow<Boolean> = _isAutoRefreshingForExam.asStateFlow()

    private val _totalQuestionsCount = MutableStateFlow(KhmerExamQuestionBank.allQuestions.size)
    val totalQuestionsCount: StateFlow<Int> = _totalQuestionsCount.asStateFlow()

    private val _dynamicQuestionsCount = MutableStateFlow(KhmerExamQuestionBank.dynamicQuestionsCount)
    val dynamicQuestionsCount: StateFlow<Int> = _dynamicQuestionsCount.asStateFlow()

    private val _allQuestionsSnapshot = MutableStateFlow(KhmerExamQuestionBank.allQuestions)
    val allQuestionsSnapshot: StateFlow<List<ExamQuestion>> = _allQuestionsSnapshot.asStateFlow()

    private val _vaultBuilderState = MutableStateFlow<VaultBuilderState>(VaultBuilderState.Idle)
    val vaultBuilderState: StateFlow<VaultBuilderState> = _vaultBuilderState.asStateFlow()

    private var timerJob: Job? = null
    private var autoAdvanceJob: Job? = null
    private var aiGenerationJob: Job? = null
    private var backgroundPrefetchJob: Job? = null
    private var vaultStockpileJob: Job? = null
    private var backgroundPrefetchCategoryId: String? = null
    private var lastStepNavigationAtMs: Long? = null
    private val seenQuestionIds = linkedSetOf<String>()
    private val recentConceptKeys = linkedSetOf<String>()
    private var lastRoundQuestionIds: Set<String> = emptySet()
    private var pendingAutoExamConfig: ExamConfig? = null

    private var bundledAssetsInitJob: Job? = null

    init {
        bundledAssetsInitJob = viewModelScope.launch {
            if (!KhmerExamQuestionBank.isBundledAssetsLoaded && bundledMcqLoader != null) {
                val bundledFromAssets = withContext(Dispatchers.IO) { bundledMcqLoader.invoke() }
                if (bundledFromAssets.isNotEmpty()) {
                    KhmerExamQuestionBank.registerBundledAssetQuestions(bundledFromAssets)
                    refreshQuestionBankCounters()
                }
            } else {
                refreshQuestionBankCounters()
            }
            if (dynamicQuestionStore != null) {
                val cached = withContext(Dispatchers.IO) { dynamicQuestionStore.loadAll() }
                val persistedSeen = withContext(Dispatchers.IO) {
                    dynamicQuestionStore.loadSeenQuestionIds()
                }
                seenQuestionIds.addAll(persistedSeen)
                // Seed recent concept window from the most recently seen questions
                persistedSeen.toList().takeLast(RECENT_CONCEPT_WINDOW).forEach { seenId ->
                    KhmerExamQuestionBank.getQuestionById(seenId)?.let { q ->
                        recentConceptKeys.add(KhmerExamQuestionBank.conceptKeyOf(q))
                    }
                }
                if (cached.isNotEmpty()) {
                    KhmerExamQuestionBank.registerDynamicQuestions(cached)
                    refreshQuestionBankCounters()
                }
            }
            repository.ensureUserProfile(
                displayName = initialDisplayName.ifBlank { "បេក្ខជនប្រឡងប្រជែង" },
                targetPosition = "មន្ត្រីកិច្ចព្រមព្រៀងការងារ"
            )
        }
    }

    private fun markQuestionsSeen(questions: Collection<ExamQuestion>) {
        if (questions.isEmpty()) return
        // Update LRU order: remove-then-add moves each shown question to the newest end
        questions.forEach { q ->
            if (q.id.isNotBlank()) {
                seenQuestionIds.remove(q.id)
                seenQuestionIds.add(q.id)
                val concept = KhmerExamQuestionBank.conceptKeyOf(q)
                recentConceptKeys.remove(concept)
                recentConceptKeys.add(concept)
            }
        }
        // Keep a rolling window of recent concepts so consecutive tests stay maximally diverse
        while (recentConceptKeys.size > RECENT_CONCEPT_WINDOW) {
            val oldest = recentConceptKeys.firstOrNull() ?: break
            recentConceptKeys.remove(oldest)
        }
        if (dynamicQuestionStore != null) {
            val snapshot = LinkedHashSet(seenQuestionIds)
            viewModelScope.launch(Dispatchers.IO) {
                dynamicQuestionStore.saveSeenQuestionIds(snapshot)
            }
        }
    }

    /**
     * All 13,500+ questions are pre-bundled offline inside the app — zero runtime API prefetch needed.
     */
    @Suppress("UNUSED_PARAMETER")
    private fun maybePrefetchNextRoundInBackground(
        categoryId: String,
        desiredReserve: Int = PREFETCH_MIN_RESERVE
    ) {
        // 100% offline bundled mode: no background network/AI calls.
    }

    private fun refreshQuestionBankCounters() {
        val all = KhmerExamQuestionBank.allQuestions
        _allQuestionsSnapshot.value = all
        _totalQuestionsCount.value = all.size
        _dynamicQuestionsCount.value = KhmerExamQuestionBank.dynamicQuestionsCount
    }

    private fun currentCountForScope(scopeId: String): Int {
        val specialty = HealthSpecialty.fromIdOrNull(scopeId)
        val ministry = CambodiaMinistry.fromIdOrNull(scopeId)
        return when {
            specialty != null -> KhmerExamQuestionBank.countByHealthSpecialty(specialty)
            scopeId == VAULT_SCOPE_ALL_MOH_SPECIALTIES ->
                HealthSpecialty.entries.sumOf { KhmerExamQuestionBank.countByHealthSpecialty(it) }
            ministry != null -> KhmerExamQuestionBank.countByMinistry(ministry)
            scopeId == ExamCategory.GENERAL_KNOWLEDGE.id ->
                KhmerExamQuestionBank.countByCategory(ExamCategory.GENERAL_KNOWLEDGE)
            else -> KhmerExamQuestionBank.allQuestions.size
        }
    }

    private fun goalTotalForScope(scopeId: String): Int {
        val specialty = HealthSpecialty.fromIdOrNull(scopeId)
        return when {
            specialty != null -> specialty.targetQuestionsCount
            scopeId == VAULT_SCOPE_ALL_MOH_SPECIALTIES ->
                HealthSpecialty.entries.sumOf { it.targetQuestionsCount }
            scopeId == ExamCategory.GENERAL_KNOWLEDGE.id ->
                DynamicQuestionStore.GOAL_GENERAL_CULTURE
            else -> DynamicQuestionStore.GOAL_TOTAL_QUESTIONS
        }
    }

    /**
     * Continuously pre-generates and permanently saves batches of authentic Khmer Q&As
     * toward either a 1,000-question MoH specialty goal (or 6,000 across all 6 MoH specialties)
     * or the 5,000-question general/ministry bank goal, persisting every batch immediately.
     */
    fun startStockpileQuestions(scopeId: String, targetAddCount: Int) {
        if (vaultStockpileJob?.isActive == true) return
        val specialtyScope = HealthSpecialty.fromIdOrNull(scopeId)
        val goalTotal = goalTotalForScope(scopeId)
        val currentScopedTotal = currentCountForScope(scopeId)
        val remainingCapacity = (goalTotal - currentScopedTotal).coerceAtLeast(0)
        if (remainingCapacity == 0) {
            _vaultBuilderState.value = VaultBuilderState.Completed(
                generatedThisRun = 0,
                totalInBank = currentScopedTotal
            )
            _snackbarMessage.value = when {
                specialtyScope != null ->
                    "ឯកទេស «${specialtyScope.shortNameKh}» មានគ្រប់ 1,000 សំណួររួចហើយ!"
                scopeId == VAULT_SCOPE_ALL_MOH_SPECIALTIES ->
                    "ឯកទេសសុខាភិបាលទាំង ${HealthSpecialty.entries.size.toKhmerNumber()} មានគ្រប់ ${goalTotal.toKhmerNumber(withGrouping = true)} សំណួររួចហើយ!"
                scopeId == ExamCategory.GENERAL_KNOWLEDGE.id ->
                    "ផ្នែកវប្បធម៌ទូទៅ គោលនយោបាយ ប្រវត្តិសាស្ត្រ និងសង្គម មានគ្រប់ 1,000 សំណួររួចហើយ!"
                else ->
                    "ឃ្លាំងសំណួរមានគ្រប់ 5,000 សំណួររួចហើយ!"
            }
            return
        }

        val safeTargetAdd = targetAddCount.coerceIn(10.coerceAtMost(remainingCapacity), remainingCapacity)
        vaultStockpileJob = viewModelScope.launch {
            var generatedThisRun = 0
            var consecutiveFailures = 0
            try {
                while (generatedThisRun < safeTargetAdd &&
                    currentCountForScope(scopeId) < goalTotal
                ) {
                    val nextCategoryId = pickNextStockpileCategory(scopeId)
                    val labelKh = ExamCategory.shortNameForId(nextCategoryId)
                    val remainingThisRun = (safeTargetAdd - generatedThisRun).coerceAtLeast(1)
                    val remainingToGoal = (goalTotal - currentCountForScope(scopeId)).coerceAtLeast(1)
                    val batchTarget = minOf(VAULT_BATCH_SIZE, remainingThisRun, remainingToGoal)

                    _vaultBuilderState.value = VaultBuilderState.Running(
                        generatedThisRun = generatedThisRun,
                        targetAdd = safeTargetAdd,
                        totalInBank = currentCountForScope(scopeId),
                        goalTotal = goalTotal,
                        currentTrackKh = labelKh
                    )

                    val avoidSnippets = KhmerExamQuestionBank.recentQuestionSnippets(
                        categoryId = nextCategoryId,
                        limit = 45
                    )

                    val batch = try {
                        withContext(Dispatchers.IO) {
                            aiQuestionGenerator.generateQuestions(
                                categoryId = nextCategoryId,
                                targetCount = batchTarget,
                                customTopic = "",
                                avoidQuestionSnippets = avoidSnippets
                            )
                        }
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: TimeoutCancellationException) {
                        Log.w(TAG, "Vault batch timed out for $nextCategoryId", e)
                        consecutiveFailures++
                        if (consecutiveFailures >= 3) {
                            _vaultBuilderState.value = VaultBuilderState.Error(
                                message = "ការតភ្ជាប់យឺតឬអស់ពេលកំណត់ ប៉ុន្តែសំណួរដែលបង្កើតរួច (${generatedThisRun.toKhmerNumber()}) ត្រូវបានរក្សាទុកហើយ។",
                                generatedThisRun = generatedThisRun,
                                totalInBank = currentCountForScope(scopeId)
                            )
                            return@launch
                        }
                        delay(1200L)
                        continue
                    } catch (e: Exception) {
                        Log.e(TAG, "Vault batch failed for $nextCategoryId", e)
                        consecutiveFailures++
                        if (consecutiveFailures >= 3) {
                            _vaultBuilderState.value = VaultBuilderState.Error(
                                message = e.localizedMessage?.takeIf { it.isNotBlank() }
                                    ?: "មានបញ្ហាបណ្តាញពេលបង្កើតសំណួរ។ សំណួរដែលបង្កើតរួច (${generatedThisRun.toKhmerNumber()}) ត្រូវបានរក្សាទុកហើយ។",
                                generatedThisRun = generatedThisRun,
                                totalInBank = currentCountForScope(scopeId)
                            )
                            return@launch
                        }
                        delay(1200L)
                        continue
                    }

                    if (batch.isNotEmpty()) {
                        consecutiveFailures = 0
                        val beforeSize = currentCountForScope(scopeId)
                        withContext(Dispatchers.IO) {
                            dynamicQuestionStore?.appendAndSave(batch)
                        }
                        KhmerExamQuestionBank.registerDynamicQuestions(batch)
                        refreshQuestionBankCounters()
                        val actualAdded = (currentCountForScope(scopeId) - beforeSize)
                            .coerceAtLeast(batch.size)
                        generatedThisRun += actualAdded
                    } else {
                        consecutiveFailures++
                        if (consecutiveFailures >= 3) break
                    }

                    _vaultBuilderState.value = VaultBuilderState.Running(
                        generatedThisRun = generatedThisRun.coerceAtMost(safeTargetAdd),
                        targetAdd = safeTargetAdd,
                        totalInBank = currentCountForScope(scopeId),
                        goalTotal = goalTotal,
                        currentTrackKh = labelKh
                    )
                }

                val finalScopedTotal = currentCountForScope(scopeId)
                _vaultBuilderState.value = VaultBuilderState.Completed(
                    generatedThisRun = generatedThisRun,
                    totalInBank = finalScopedTotal
                )
                _snackbarMessage.value = when {
                    specialtyScope != null ->
                        "បានបង្កើតសំណួរ «${specialtyScope.shortNameKh}» +${generatedThisRun.toKhmerNumber()} (សរុប ${finalScopedTotal.toKhmerNumber(withGrouping = true)} / 1,000)!"
                    scopeId == VAULT_SCOPE_ALL_MOH_SPECIALTIES ->
                        "បានបង្កើតសំណួរឯកទេសសុខាភិបាល +${generatedThisRun.toKhmerNumber()} (សរុប ${finalScopedTotal.toKhmerNumber(withGrouping = true)} / ${goalTotal.toKhmerNumber(withGrouping = true)})!"
                    scopeId == ExamCategory.GENERAL_KNOWLEDGE.id ->
                        "បានបង្កើតសំណួរវប្បធម៌ទូទៅ និងសង្គម +${generatedThisRun.toKhmerNumber()} (សរុប ${finalScopedTotal.toKhmerNumber(withGrouping = true)} / 1,000)!"
                    else ->
                        "បានបង្កើត និងស្តុកទុកសំណួរថ្មី +${generatedThisRun.toKhmerNumber()} សំណួរ (សរុប ${finalScopedTotal.toKhmerNumber(withGrouping = true)} / 5,000)!"
                }
            } catch (e: CancellationException) {
                val finalScopedTotal = currentCountForScope(scopeId)
                _vaultBuilderState.value = VaultBuilderState.Paused(
                    generatedThisRun = generatedThisRun,
                    totalInBank = finalScopedTotal
                )
                throw e
            }
        }
    }

    fun stopStockpileQuestions() {
        if (vaultStockpileJob?.isActive == true) {
            vaultStockpileJob?.cancel()
            vaultStockpileJob = null
            _snackbarMessage.value = "បានផ្អាកការបង្កើតសំណួរ — សំណួរទាំងអស់ដែលបង្កើតរួចត្រូវបានរក្សាទុកជាស្រេច។"
        }
    }

    fun dismissVaultBuilderStatus() {
        if (vaultStockpileJob?.isActive != true) {
            _vaultBuilderState.value = VaultBuilderState.Idle
        }
    }

    private fun pickNextStockpileCategory(scopeId: String): String {
        if (scopeId == VAULT_SCOPE_ALL_MOH_SPECIALTIES) {
            val underGoal = HealthSpecialty.entries
                .map { it to KhmerExamQuestionBank.countByHealthSpecialty(it) }
                .filter { (spec, count) -> count < spec.targetQuestionsCount }
            if (underGoal.isEmpty()) return HealthSpecialty.MEDICINE.id
            val minCount = underGoal.minOf { it.second }
            return underGoal.filter { it.second <= minCount + 5 }.random().first.id
        }
        if (scopeId != VAULT_SCOPE_BALANCED_5000) return scopeId
        // Balance evenly across all 9 ministries + 6 core subjects by picking whichever currently has the fewest questions
        val ministryCounts = CambodiaMinistry.entries.map { it.id to KhmerExamQuestionBank.countByMinistry(it) }
        val coreCounts = ExamCategory.entries.map { it.id to KhmerExamQuestionBank.countByCategory(it) }
        val allBuckets = ministryCounts + coreCounts
        val minCount = allBuckets.minOf { it.second }
        return allBuckets.filter { it.second <= minCount + 5 }.random().first
    }

    fun cancelAiGeneration() {
        aiGenerationJob?.cancel()
        aiGenerationJob = null
        _isAutoRefreshingForExam.value = false
        pendingAutoExamConfig = null
        _aiGenerationState.value = AiGenerationState.Idle
    }

    fun retryAutoFreshExam() {
        val pending = pendingAutoExamConfig ?: return
        _aiGenerationState.value = AiGenerationState.Idle
        startExam(pending)
    }

    fun startPendingExamWithExistingQuestions() {
        val pending = pendingAutoExamConfig ?: return
        _isAutoRefreshingForExam.value = false
        pendingAutoExamConfig = null
        _aiGenerationState.value = AiGenerationState.Idle

        val fallback = KhmerExamQuestionBank.selectQuestionsForExam(
            categoryId = pending.categoryId,
            requestedCount = pending.questionCount,
            excludeIds = seenQuestionIds,
            recentConceptKeys = recentConceptKeys,
            lastRoundIds = lastRoundQuestionIds
        )
        if (fallback.isNotEmpty()) {
            launchSessionWithQuestions(pending, fallback)
        }
    }

    fun startExam(config: ExamConfig): Boolean {
        if (config.categoryId == ExamCategory.CATEGORY_BOOKMARKS ||
            config.categoryId == ExamCategory.CATEGORY_WRONG_REVIEW
        ) {
            val currentBookmarks = (bookmarksState.value as? UiState.Success)?.data
                ?.map { it.questionId }
                ?.toSet()
                ?: emptySet()
            val wrongIds = collectWrongQuestionIds(
                (attemptsState.value as? UiState.Success)?.data.orEmpty()
            )
            val reviewQuestions = KhmerExamQuestionBank.selectQuestionsForExam(
                categoryId = config.categoryId,
                requestedCount = config.questionCount,
                bookmarkedIds = currentBookmarks,
                wrongQuestionIds = wrongIds,
                excludeIds = emptySet(),
                recentConceptKeys = emptySet(),
                lastRoundIds = lastRoundQuestionIds
            )
            if (reviewQuestions.isEmpty()) {
                _snackbarMessage.value = when (config.categoryId) {
                    ExamCategory.CATEGORY_BOOKMARKS -> "មិនទាន់មានសំណួរចំណាំសម្រាប់ធ្វើតេស្តនៅឡើយទេ។"
                    else -> "អបអរសាទរ! មិនមានសំណួរឆ្លើយខុសសម្រាប់រំលឹកទេ។"
                }
                return false
            }
            launchSessionWithQuestions(config, reviewQuestions)
            return true
        }

        val requested = config.questionCount.coerceIn(1, 50)
        // Wait for bundled 13,000+ asset bank & persisted seen history before picking
        if (bundledAssetsInitJob?.isActive == true) {
            viewModelScope.launch {
                bundledAssetsInitJob?.join()
                val picked = KhmerExamQuestionBank.selectQuestionsForExam(
                    categoryId = config.categoryId,
                    requestedCount = requested,
                    excludeIds = seenQuestionIds,
                    recentConceptKeys = recentConceptKeys,
                    lastRoundIds = lastRoundQuestionIds
                )
                if (picked.isNotEmpty()) {
                    launchSessionWithQuestions(config, picked)
                } else {
                    _snackbarMessage.value = "មិនទាន់មានសំណួរសម្រាប់ផ្នែកនេះទេ។"
                }
            }
            return true
        }

        val selected = KhmerExamQuestionBank.selectQuestionsForExam(
            categoryId = config.categoryId,
            requestedCount = requested,
            excludeIds = seenQuestionIds,
            recentConceptKeys = recentConceptKeys,
            lastRoundIds = lastRoundQuestionIds
        )
        if (selected.isEmpty()) {
            _snackbarMessage.value = "មិនទាន់មានសំណួរសម្រាប់ផ្នែកនេះទេ។"
            return false
        }
        launchSessionWithQuestions(config, selected)
        return true
    }

    private fun launchSessionWithQuestions(
        config: ExamConfig,
        questions: List<ExamQuestion>
    ) {
        val sessionRng = Random(System.nanoTime() xor System.currentTimeMillis())
        val randomizedQuestions = questions
            .shuffled(sessionRng)
            .map { shuffleQuestionOptions(it, sessionRng) }

        lastRoundQuestionIds = randomizedQuestions.mapTo(HashSet()) { it.id }

        // Mark the entire selected test batch as most-recently-seen and persist LRU recency
        if (config.categoryId != ExamCategory.CATEGORY_BOOKMARKS &&
            config.categoryId != ExamCategory.CATEGORY_WRONG_REVIEW
        ) {
            markQuestionsSeen(randomizedQuestions)
        }

        val adjustedTimeSeconds = if (config.mode == ExamMode.TIMED_EXAM) {
            config.timeLimitSeconds.coerceAtLeast(randomizedQuestions.size * 45)
        } else {
            0
        }
        val finalConfig = config.copy(
            questionCount = randomizedQuestions.size,
            timeLimitSeconds = adjustedTimeSeconds
        )

        autoAdvanceJob?.cancel()
        autoAdvanceJob = null
        lastStepNavigationAtMs = null
        _lastResult.value = null
        _activeSession.value = ActiveExamSession(
            config = finalConfig,
            questions = randomizedQuestions,
            currentIndex = 0,
            selectedAnswers = emptyMap(),
            remainingSeconds = adjustedTimeSeconds,
            elapsedSeconds = 0
        )
        startSessionTimer()

        maybePrefetchNextRoundInBackground(
            categoryId = finalConfig.categoryId,
            desiredReserve = finalConfig.questionCount.coerceAtLeast(PREFETCH_MIN_RESERVE)
        )
    }

    private fun shuffleQuestionOptions(question: ExamQuestion, rng: Random): ExamQuestion {
        val options = question.options
        if (options.size < 2 || question.correctIndex !in options.indices) return question
        val hasPositionalOption = options.any { opt ->
            val lower = opt.lowercase()
            opt.contains("ខាងលើ") ||
                opt.contains("ទាំងអស់") ||
                opt.contains("ក និង ខ") ||
                lower.contains("all of the above") ||
                lower.contains("none of the above") ||
                lower.contains("both ")
        }
        if (hasPositionalOption) return question

        val indexed = options.mapIndexed { idx, text -> idx to text }.shuffled(rng)
        val newCorrectIndex = indexed.indexOfFirst { it.first == question.correctIndex }
        if (newCorrectIndex == -1) return question
        return question.copy(
            options = indexed.map { it.second },
            correctIndex = newCorrectIndex
        )
    }

    private fun startSessionTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                if (_activeSession.value == null) break
                var shouldAutoSubmit = false
                _activeSession.update { session ->
                    if (session == null) return@update null
                    val nextElapsed = session.elapsedSeconds + 1
                    if (session.config.mode == ExamMode.TIMED_EXAM) {
                        val nextRemaining = (session.remainingSeconds - 1).coerceAtLeast(0)
                        if (nextRemaining == 0) {
                            shouldAutoSubmit = true
                        }
                        session.copy(
                            remainingSeconds = nextRemaining,
                            elapsedSeconds = nextElapsed
                        )
                    } else {
                        session.copy(elapsedSeconds = nextElapsed)
                    }
                }
                if (shouldAutoSubmit) {
                    submitExam()
                    break
                }
            }
        }
    }

    fun toggleAutoAdvance() {
        val next = !_autoAdvanceEnabled.value
        _autoAdvanceEnabled.value = next
        if (!next) {
            autoAdvanceJob?.cancel()
            autoAdvanceJob = null
        }
    }

    fun selectAnswer(questionId: String, optionIndex: Int) {
        var accepted = false
        var fromIndex = -1
        var canAdvance = false
        var examMode = ExamMode.PRACTICE

        _activeSession.update { session ->
            if (session == null) return@update null
            // In Practice mode, lock answer after selection so the explanation stays consistent
            if (session.config.mode == ExamMode.PRACTICE && session.selectedAnswers.containsKey(questionId)) {
                return@update session
            }
            accepted = true
            examMode = session.config.mode
            val currentQuestion = session.questions.getOrNull(session.currentIndex)
            if (currentQuestion?.id == questionId && session.currentIndex < session.questions.lastIndex) {
                fromIndex = session.currentIndex
                canAdvance = true
            }
            session.copy(selectedAnswers = session.selectedAnswers + (questionId to optionIndex))
        }

        if (!accepted) return

        // While the user is actively answering, ensure the next round's fresh question reserve is stocked
        _activeSession.value?.let { session ->
            maybePrefetchNextRoundInBackground(
                categoryId = session.config.categoryId,
                desiredReserve = session.config.questionCount.coerceAtLeast(PREFETCH_MIN_RESERVE)
            )
        }

        autoAdvanceJob?.cancel()
        autoAdvanceJob = null

        if (canAdvance && _autoAdvanceEnabled.value && fromIndex >= 0) {
            val targetFromIndex = fromIndex
            val delayMs = if (examMode == ExamMode.TIMED_EXAM) {
                AUTO_ADVANCE_TIMED_MS
            } else {
                AUTO_ADVANCE_PRACTICE_MS
            }
            autoAdvanceJob = viewModelScope.launch {
                delay(delayMs)
                _activeSession.update { session ->
                    if (session == null) return@update null
                    if (session.currentIndex == targetFromIndex &&
                        session.currentIndex < session.questions.lastIndex
                    ) {
                        session.copy(currentIndex = targetFromIndex + 1)
                    } else {
                        session
                    }
                }
            }
        }
    }

    fun goToQuestion(index: Int) {
        autoAdvanceJob?.cancel()
        autoAdvanceJob = null
        _activeSession.update { session ->
            if (session == null) return@update null
            val bounded = index.coerceIn(0, (session.questions.size - 1).coerceAtLeast(0))
            session.copy(currentIndex = bounded)
        }
    }

    fun nextQuestion(expectedFromIndex: Int? = null) {
        autoAdvanceJob?.cancel()
        autoAdvanceJob = null
        val now = clockMillis()
        val lastNav = lastStepNavigationAtMs
        if (lastNav != null && now - lastNav < STEP_NAV_DEBOUNCE_MS) return
        var moved = false
        _activeSession.update { session ->
            if (session == null) return@update null
            if (expectedFromIndex != null && session.currentIndex != expectedFromIndex) {
                return@update session
            }
            if (session.currentIndex < session.questions.lastIndex) {
                moved = true
                session.copy(currentIndex = session.currentIndex + 1)
            } else {
                session
            }
        }
        if (moved) {
            lastStepNavigationAtMs = now
        }
    }

    fun previousQuestion(expectedFromIndex: Int? = null) {
        autoAdvanceJob?.cancel()
        autoAdvanceJob = null
        val now = clockMillis()
        val lastNav = lastStepNavigationAtMs
        if (lastNav != null && now - lastNav < STEP_NAV_DEBOUNCE_MS) return
        var moved = false
        _activeSession.update { session ->
            if (session == null) return@update null
            if (expectedFromIndex != null && session.currentIndex != expectedFromIndex) {
                return@update session
            }
            if (session.currentIndex > 0) {
                moved = true
                session.copy(currentIndex = session.currentIndex - 1)
            } else {
                session
            }
        }
        if (moved) {
            lastStepNavigationAtMs = now
        }
    }

    fun submitExam() {
        val session = _activeSession.value ?: return
        if (_isSubmitting.value) return
        autoAdvanceJob?.cancel()
        autoAdvanceJob = null
        timerJob?.cancel()
        timerJob = null
        _isSubmitting.value = true

        var correct = 0
        var unanswered = 0
        val wrongIds = mutableListOf<String>()

        session.questions.forEach { q ->
            val selected = session.selectedAnswers[q.id]
            when {
                selected == null -> {
                    unanswered++
                    wrongIds.add(q.id)
                }
                selected == q.correctIndex -> correct++
                else -> wrongIds.add(q.id)
            }
        }

        val total = session.questions.size.coerceAtLeast(1)
        val wrongCount = (total - correct - unanswered).coerceAtLeast(0)
        val scorePercent = ((correct * 100.0) / total).roundToInt().coerceIn(0, 100)
        val passed = scorePercent >= PASSING_THRESHOLD_PERCENT
        val duration = session.elapsedSeconds.coerceIn(1, 14400)

        val attempt = ExamAttempt(
            userId = currentUserId,
            mode = session.config.mode.id,
            categoryId = session.config.categoryId,
            totalQuestions = total,
            correctCount = correct,
            unansweredCount = unanswered,
            scorePercent = scorePercent,
            durationSeconds = duration,
            passed = passed,
            wrongQuestionIds = wrongIds.take(60)
        )

        viewModelScope.launch {
            val saveResult = repository.saveExamAttempt(attempt)
            _activeSession.value = null
            _isSubmitting.value = false
            _lastResult.value = ExamResultSummary(
                config = session.config,
                questions = session.questions,
                selectedAnswers = session.selectedAnswers,
                correctCount = correct,
                wrongCount = wrongCount,
                unansweredCount = unanswered,
                scorePercent = scorePercent,
                durationSeconds = duration,
                passed = passed,
                savedToCloud = saveResult.isSuccess,
                saveErrorMessage = saveResult.exceptionOrNull()?.localizedMessage
            )
            if (saveResult.isFailure) {
                _snackbarMessage.value = "បញ្ចប់តេស្តរួចរាល់ ប៉ុន្តែមិនអាចរក្សាទុកលើ Cloud បានភ្លាមៗទេ។"
            }
        }
    }

    fun cancelActiveExam() {
        autoAdvanceJob?.cancel()
        autoAdvanceJob = null
        timerJob?.cancel()
        timerJob = null
        lastStepNavigationAtMs = null
        _activeSession.value = null
    }

    fun dismissResult() {
        _lastResult.value = null
    }

    fun retakeLastExam() {
        val result = _lastResult.value ?: return
        startExam(result.config)
    }

    fun toggleBookmark(question: ExamQuestion) {
        val currentList = (bookmarksState.value as? UiState.Success)?.data.orEmpty()
        val isCurrentlyBookmarked = currentList.any { it.questionId == question.id }
        viewModelScope.launch {
            val res = repository.toggleBookmark(question, isCurrentlyBookmarked)
            res.onSuccess { nowBookmarked ->
                _snackbarMessage.value = if (nowBookmarked) {
                    "បានចំណាំសំណួរទុកសម្រាប់រំលឹក"
                } else {
                    "បានដកសំណួរចេញពីបញ្ជីចំណាំ"
                }
            }.onFailure {
                _snackbarMessage.value = "មិនអាចធ្វើបច្ចុប្បន្នភាពចំណាំបានទេ។"
            }
        }
    }

    fun updateBookmarkNote(questionId: String, note: String) {
        viewModelScope.launch {
            val res = repository.updateBookmarkNote(questionId, note)
            res.onSuccess {
                _snackbarMessage.value = "បានរក្សាទុកកំណត់ចំណាំផ្ទាល់ខ្លួន"
            }.onFailure {
                _snackbarMessage.value = "មិនអាចរក្សាទុកកំណត់ចំណាំបានទេ។"
            }
        }
    }

    fun deleteAttempt(attemptId: String) {
        viewModelScope.launch {
            val res = repository.deleteExamAttempt(attemptId)
            res.onSuccess {
                _snackbarMessage.value = "បានលុបកំណត់ត្រាប្រឡងរួចរាល់"
            }.onFailure {
                _snackbarMessage.value = "មិនអាចលុបកំណត់ត្រាប្រឡងបានទេ។"
            }
        }
    }

    fun updateTargetPosition(displayName: String, targetPosition: String) {
        viewModelScope.launch {
            val res = repository.updateTargetPosition(displayName, targetPosition)
            res.onSuccess {
                _snackbarMessage.value = "បានធ្វើបច្ចុប្បន្នភាពព័ត៌មានបេក្ខជន"
            }.onFailure {
                _snackbarMessage.value = "មិនអាចធ្វើបច្ចុប្បន្នភាពព័ត៌មានបានទេ។"
            }
        }
    }

    fun updateTargetMinistry(ministry: CambodiaMinistry) {
        val currentName = userProfile.value?.displayName?.takeIf { it.isNotBlank() } ?: initialDisplayName
        viewModelScope.launch {
            val res = repository.updateTargetMinistry(ministry.id, currentName)
            res.onSuccess {
                _snackbarMessage.value = "បានកំណត់ «${ministry.shortNameKh}» ជាក្រសួងគោលដៅរបស់អ្នក"
            }.onFailure {
                _snackbarMessage.value = "មិនអាចរក្សាទុកក្រសួងគោលដៅបានទេ។"
            }
        }
    }

    fun clearSnackbar() {
        _snackbarMessage.value = null
    }

    fun buildSubjectStats(attempts: List<ExamAttempt>): List<SubjectProgressStat> {
        return ExamCategory.entries.map { category ->
            val matching = attempts.filter { it.categoryId == category.id }
            val avg = if (matching.isNotEmpty()) {
                matching.map { it.scorePercent }.average().roundToInt()
            } else {
                null
            }
            SubjectProgressStat(
                category = category,
                attemptsCount = matching.size,
                averageScore = avg,
                totalQuestionsInBank = KhmerExamQuestionBank.countByCategory(category)
            )
        }
    }

    fun buildMinistryStats(attempts: List<ExamAttempt>): List<MinistryProgressStat> {
        return CambodiaMinistry.entries.map { ministry ->
            val matching = attempts.filter { attempt ->
                attempt.categoryId == ministry.id ||
                    (ministry == CambodiaMinistry.MOH && HealthSpecialty.fromIdOrNull(attempt.categoryId) != null)
            }
            val avg = if (matching.isNotEmpty()) {
                matching.map { it.scorePercent }.average().roundToInt()
            } else {
                null
            }
            MinistryProgressStat(
                ministry = ministry,
                attemptsCount = matching.size,
                averageScore = avg,
                specializedQuestionsCount = KhmerExamQuestionBank.countByMinistry(ministry)
            )
        }
    }

    fun buildHealthSpecialtyStats(attempts: List<ExamAttempt>): List<HealthSpecialtyProgressStat> {
        return HealthSpecialty.entries.map { specialty ->
            val matching = attempts.filter { it.categoryId == specialty.id }
            val avg = if (matching.isNotEmpty()) {
                matching.map { it.scorePercent }.average().roundToInt()
            } else {
                null
            }
            HealthSpecialtyProgressStat(
                specialty = specialty,
                attemptsCount = matching.size,
                averageScore = avg,
                questionsInBankCount = KhmerExamQuestionBank.countByHealthSpecialty(specialty)
            )
        }
    }

    fun collectWrongQuestionIds(attempts: List<ExamAttempt>): Set<String> {
        return attempts.take(15).flatMap { it.wrongQuestionIds }.toSet()
    }

    override fun onCleared() {
        super.onCleared()
        aiGenerationJob?.cancel()
        backgroundPrefetchJob?.cancel()
        vaultStockpileJob?.cancel()
        autoAdvanceJob?.cancel()
        timerJob?.cancel()
    }

    companion object {
        private const val TAG = "ExamPrepVM"
        private const val STOP_TIMEOUT_MILLIS = 5000L
        private const val STEP_NAV_DEBOUNCE_MS = 350L
        private const val AUTO_ADVANCE_TIMED_MS = 400L
        private const val AUTO_ADVANCE_PRACTICE_MS = 1100L
        private const val PREFETCH_MIN_RESERVE = 15
        private const val PREFETCH_BATCH_MAX = 10
        private const val VAULT_BATCH_SIZE = 10
        private const val RECENT_CONCEPT_WINDOW = 160
        const val VAULT_SCOPE_BALANCED_5000 = "VAULT_BALANCED_5000"
        const val VAULT_SCOPE_ALL_MOH_SPECIALTIES = "VAULT_MOH_SPECIALTIES_6000"
        const val PASSING_THRESHOLD_PERCENT = 50
    }
}
