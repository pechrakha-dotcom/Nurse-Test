package com.example.data.questionbank

import com.example.data.model.NursingEssayTopic
import com.example.data.model.WrittenNursingQuestion

object WrittenNursingQuestionBank {

    private fun String.khmerToEnglishDigits(): String {
        var found = false
        for (ch in this) {
            if (ch in '០'..'៩') {
                found = true
                break
            }
        }
        if (!found) return this
        val sb = StringBuilder(length)
        for (ch in this) {
            if (ch in '០'..'៩') {
                sb.append(('0'.code + (ch.code - '០'.code)).toChar())
            } else {
                sb.append(ch)
            }
        }
        return sb.toString()
    }

    private fun WrittenNursingQuestion.withEnglishDigits(): WrittenNursingQuestion = copy(
        question = question.khmerToEnglishDigits(),
        modelAnswer = modelAnswer.khmerToEnglishDigits(),
        keyPoints = keyPoints.map { it.khmerToEnglishDigits() },
        reference = reference.khmerToEnglishDigits()
    )

    private val bundledQuestions: List<WrittenNursingQuestion> = buildList {
        addAll(WrittenNursingQuestionBankPart1.part1Questions)
        addAll(WrittenNursingQuestionBankPart2.part2Questions)
    }.map { it.withEnglishDigits() }

    @Volatile
    private var bundledAssetQuestions: List<WrittenNursingQuestion> = emptyList()

    @Volatile
    var isBundledAssetsLoaded: Boolean = false
        private set

    @Volatile
    private var dynamicQuestions: List<WrittenNursingQuestion> = emptyList()

    @Volatile
    private var _allQuestions: List<WrittenNursingQuestion> = bundledQuestions

    val allQuestions: List<WrittenNursingQuestion>
        get() = _allQuestions

    val totalCount: Int
        get() = _allQuestions.size

    @Synchronized
    fun registerBundledAssetQuestions(questions: List<WrittenNursingQuestion>) {
        if (isBundledAssetsLoaded || questions.isEmpty()) return
        bundledAssetQuestions = questions.map { it.withEnglishDigits() }
        isBundledAssetsLoaded = true
        _allQuestions = (bundledQuestions + bundledAssetQuestions + dynamicQuestions).distinctBy { it.id }
    }

    @Synchronized
    fun registerDynamicQuestions(questions: List<WrittenNursingQuestion>) {
        if (questions.isEmpty()) return
        val mergedDynamic = (dynamicQuestions + questions.map { it.withEnglishDigits() }).distinctBy { it.id }
        dynamicQuestions = mergedDynamic
        _allQuestions = (bundledQuestions + bundledAssetQuestions + mergedDynamic).distinctBy { it.id }
    }

    fun countByTopic(topic: NursingEssayTopic): Int =
        _allQuestions.count { it.topic == topic }

    fun recentSnippets(topic: NursingEssayTopic, limit: Int = 30): List<String> {
        val pool = _allQuestions.filter { it.topic == topic }
        val dynamicFirst = pool.filter { it.id.startsWith("ai_wn_") }.takeLast(limit)
        val remaining = (limit - dynamicFirst.size).coerceAtLeast(0)
        val bundledSample = if (remaining > 0) {
            pool.filterNot { it.id.startsWith("ai_wn_") }.shuffled().take(remaining)
        } else {
            emptyList()
        }
        return (dynamicFirst + bundledSample).map { it.question.take(90) }
    }
}
