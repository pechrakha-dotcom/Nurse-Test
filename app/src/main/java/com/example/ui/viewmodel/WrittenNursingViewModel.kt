package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.model.WrittenEssayEvaluation
import com.example.data.model.WrittenNursingQuestion
import com.example.data.questionbank.DynamicWrittenQuestionStore
import com.example.data.questionbank.WrittenNursingQuestionBank
import com.example.ui.components.toKhmerNumber
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.math.roundToInt

/**
 * 100% offline ViewModel for the 200 pre-bundled Associate Nurse (គិលានុបដ្ឋាកមធ្យម)
 * written essay Q&As, including instant local self-check scoring against grading key points.
 */
class WrittenNursingViewModel(
    private val store: DynamicWrittenQuestionStore,
    private val bundledWrittenLoader: (() -> List<WrittenNursingQuestion>)? = null
) : ViewModel() {

    private val _questions = MutableStateFlow(WrittenNursingQuestionBank.allQuestions)
    val questions: StateFlow<List<WrittenNursingQuestion>> = _questions.asStateFlow()

    private val _masteredIds = MutableStateFlow<Set<String>>(emptySet())
    val masteredIds: StateFlow<Set<String>> = _masteredIds.asStateFlow()

    private val _evaluatingQuestionId = MutableStateFlow<String?>(null)
    val evaluatingQuestionId: StateFlow<String?> = _evaluatingQuestionId.asStateFlow()

    private val _evaluations = MutableStateFlow<Map<String, WrittenEssayEvaluation>>(emptyMap())
    val evaluations: StateFlow<Map<String, WrittenEssayEvaluation>> = _evaluations.asStateFlow()

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    init {
        viewModelScope.launch {
            if (!WrittenNursingQuestionBank.isBundledAssetsLoaded && bundledWrittenLoader != null) {
                val bundled = withContext(Dispatchers.IO) { bundledWrittenLoader.invoke() }
                if (bundled.isNotEmpty()) {
                    WrittenNursingQuestionBank.registerBundledAssetQuestions(bundled)
                }
            }
            val mastered = withContext(Dispatchers.IO) {
                store.loadMasteredIds()
            }
            _questions.value = WrittenNursingQuestionBank.allQuestions
            _masteredIds.value = mastered
        }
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

    /**
     * Evaluates the candidate's written essay 100% offline by matching Khmer n-grams and
     * clinical/numeric keywords against every rubric keyPoint and the model essay answer.
     */
    fun evaluateUserAnswer(
        question: WrittenNursingQuestion,
        userAnswer: String
    ) {
        val trimmed = userAnswer.trim()
        if (trimmed.length < 5) {
            _snackbarMessage.value = "សូមសរសេរចម្លើយរបស់អ្នកយ៉ាងតិច 5 តួអក្សរជាមុនសិន។"
            return
        }
        _evaluatingQuestionId.value = question.id
        viewModelScope.launch {
            val evaluation = withContext(Dispatchers.Default) {
                scoreWrittenAnswerLocally(question, trimmed)
            }
            _evaluations.update { current -> current + (question.id to evaluation) }
            if (_evaluatingQuestionId.value == question.id) {
                _evaluatingQuestionId.value = null
            }
        }
    }

    fun clearSnackbar() {
        _snackbarMessage.value = null
    }

    private fun scoreWrittenAnswerLocally(
        question: WrittenNursingQuestion,
        userAnswer: String
    ): WrittenEssayEvaluation {
        val normalizedUser = normalizeText(userAnswer)
        val userNgrams = extractKhmerNgrams(normalizedUser)
        val userLatinTokens = extractLatinNumericTokens(userAnswer)

        val matchedPoints = mutableListOf<String>()
        val missedPoints = mutableListOf<String>()

        val rubricPoints = question.keyPoints.ifEmpty { listOf(question.modelAnswer.take(120)) }
        for (point in rubricPoints) {
            val cleanPoint = point.substringAfter("៖", point).trim()
            val pointNorm = normalizeText(cleanPoint)
            val pointNgrams = extractKhmerNgrams(pointNorm)
            val pointLatin = extractLatinNumericTokens(cleanPoint)

            val khmerOverlap = if (pointNgrams.isNotEmpty()) {
                pointNgrams.count { it in userNgrams }.toDouble() / pointNgrams.size.toDouble()
            } else {
                0.0
            }
            val latinOverlap = if (pointLatin.isNotEmpty()) {
                pointLatin.count { it in userLatinTokens }.toDouble() / pointLatin.size.toDouble()
            } else {
                0.0
            }

            val hit = khmerOverlap >= 0.18 ||
                (pointLatin.isNotEmpty() && latinOverlap >= 0.35) ||
                (pointNorm.length >= 8 && normalizedUser.contains(pointNorm.take(12)))

            if (hit) {
                matchedPoints.add(point)
            } else {
                missedPoints.add(point)
            }
        }

        // Also gauge overall coverage against full modelAnswer
        val modelNgrams = extractKhmerNgrams(normalizeText(question.modelAnswer))
        val overallCoverage = if (modelNgrams.isNotEmpty()) {
            (modelNgrams.count { it in userNgrams }.toDouble() / modelNgrams.size.toDouble()).coerceIn(0.0, 1.0)
        } else {
            0.0
        }

        val pointRatio = matchedPoints.size.toDouble() / rubricPoints.size.coerceAtLeast(1).toDouble()
        val lengthBonus = when {
            userAnswer.length >= 220 -> 1.0
            userAnswer.length >= 120 -> 0.6
            userAnswer.length >= 50 -> 0.3
            else -> 0.0
        }

        val rawScore = (pointRatio * 7.5 + (overallCoverage * 3.5).coerceAtMost(2.0) + lengthBonus)
            .roundToInt()
            .coerceIn(1, 10)

        val strengthsKh = if (matchedPoints.isNotEmpty()) {
            "អ្នកបានគ្របដណ្តប់ ${matchedPoints.size.toKhmerNumber()}/${rubricPoints.size.toKhmerNumber()} ចំណុចស្នូល៖ " +
                matchedPoints.joinToString("; ") { it.take(75) }
        } else {
            "អ្នកបានចាប់ផ្តើមបកស្រាយប្រធានបទនេះ ប៉ុន្តែនៅត្រូវបញ្ជាក់ពាក្យគន្លឹះបច្ចេកទេសបន្ថែម។"
        }

        val missingPointsKh = if (missedPoints.isNotEmpty()) {
            "គួរបន្ថែម ${missedPoints.size.toKhmerNumber()} ចំណុចទៀត៖ " +
                missedPoints.joinToString("; ") { it.take(80) }
        } else {
            "ល្អប្រសើរណាស់! អ្នកបានបង្ហាញគ្រប់ចំណុចស្នូលសំខាន់ៗនៃចម្លើយគំរូ។"
        }

        val suggestionKh = when {
            rawScore >= 8 -> "ចម្លើយរបស់អ្នកមានរចនាសម្ព័ន្ធ និងខ្លឹមសារគ្លីនិកល្អណាស់។ សូមរក្សាទម្រង់សរសេរជាចំណុច (ការប៉ាន់ប្រមាណ អន្តរាគមន៍ ការប្រុងប្រយ័ត្ន និងការវាយតម្លៃ) នៅថ្ងៃប្រឡង។"
            rawScore >= 5 -> "ចម្លើយរបស់អ្នកឈានដល់កម្រិតមធ្យមហើយ។ សូមផ្ទៀងផ្ទាត់បន្ថែមចំណុចខ្វះខាតខាងលើ ជាពិសេសតួលេខគ្លីនិក និងសញ្ញាព្រមានគ្រោះថ្នាក់។"
            else -> "សូមអានចម្លើយគំរូ និងចំណុចស្នូលខាងលើម្តងទៀត រួចសាកល្បងសរសេរបកស្រាយជា 4 ផ្នែក (និយមន័យ, ការប៉ាន់ប្រមាណ, អន្តរាគមន៍, ការវាយតម្លៃ) ដើម្បីទទួលបានពិន្ទុខ្ពស់។"
        }

        return WrittenEssayEvaluation(
            questionId = question.id,
            scoreOutOf10 = rawScore,
            strengthsKh = strengthsKh,
            missingPointsKh = missingPointsKh,
            suggestionKh = suggestionKh
        )
    }

    private fun normalizeText(input: String): String {
        val sb = StringBuilder(input.length)
        for (ch in input.lowercase()) {
            if (ch in '\u1780'..'\u17FF' || ch.isLetterOrDigit()) {
                sb.append(ch)
            }
        }
        return sb.toString()
    }

    private fun extractKhmerNgrams(normalized: String, n: Int = 4): Set<String> {
        if (normalized.length < n) {
            return if (normalized.isNotEmpty()) setOf(normalized) else emptySet()
        }
        val grams = HashSet<String>(normalized.length)
        for (i in 0..(normalized.length - n)) {
            grams.add(normalized.substring(i, i + n))
        }
        return grams
    }

    private fun extractLatinNumericTokens(input: String): Set<String> {
        return LATIN_NUM_REGEX.findAll(input.lowercase())
            .map { it.value }
            .filter { it.length >= 2 }
            .toSet()
    }

    companion object {
        private val LATIN_NUM_REGEX = Regex("[a-z0-9]+")
    }
}
