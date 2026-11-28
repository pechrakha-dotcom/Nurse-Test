package com.example.data.questionbank

import android.content.Context
import android.util.Log
import com.example.data.model.NursingEssayTopic
import com.example.data.model.QuestionDifficulty
import com.example.data.model.WrittenNursingQuestion
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

/**
 * Atomic on-device JSON store persisting Associate Nurse written/essay Q&As (200 pre-bundled)
 * and the candidate's mastered question IDs.
 */
class DynamicWrittenQuestionStore(context: Context) {

    private val appContext = context.applicationContext
    private val bankFile = File(appContext.filesDir, BANK_FILE_NAME)
    private val bankTmpFile = File(appContext.filesDir, "$BANK_FILE_NAME.tmp")
    private val masteredFile = File(appContext.filesDir, MASTERED_FILE_NAME)
    private val masteredTmpFile = File(appContext.filesDir, "$MASTERED_FILE_NAME.tmp")

    @Synchronized
    fun loadAll(): List<WrittenNursingQuestion> {
        if (!bankFile.exists()) return emptyList()
        val raw = runCatching { bankFile.readText(Charsets.UTF_8) }.getOrNull() ?: return emptyList()
        return parseJson(raw)
    }

    @Synchronized
    fun appendAndSave(newQuestions: List<WrittenNursingQuestion>): List<WrittenNursingQuestion> {
        if (newQuestions.isEmpty()) return loadAll()
        val existing = loadAll()
        val seenNorm = existing.mapTo(HashSet()) { normalizeText(it.question) }
        val existingIds = existing.mapTo(HashSet()) { it.id }

        val toAppend = newQuestions.filter { q ->
            val norm = normalizeText(q.question)
            q.id.isNotBlank() &&
                q.id !in existingIds &&
                norm.length >= 8 &&
                seenNorm.add(norm)
        }
        if (toAppend.isEmpty()) return existing

        val merged = (existing + toAppend).takeLast(MAX_STORED_WRITTEN_QUESTIONS)
        saveList(merged)
        return merged
    }

    @Synchronized
    fun loadMasteredIds(): Set<String> {
        if (!masteredFile.exists()) return emptySet()
        return try {
            val arr = JSONArray(masteredFile.readText(Charsets.UTF_8))
            val set = LinkedHashSet<String>(arr.length())
            for (i in 0 until arr.length()) {
                val id = arr.optString(i)
                if (id.isNotBlank()) set.add(id)
            }
            set
        } catch (e: Exception) {
            Log.e(TAG, "Failed to load mastered written nursing IDs", e)
            emptySet()
        }
    }

    @Synchronized
    fun saveMasteredIds(ids: Set<String>) {
        try {
            val arr = JSONArray(ids.toList())
            writeTextAtomically(masteredFile, masteredTmpFile, arr.toString())
        } catch (e: Exception) {
            Log.e(TAG, "Failed to save mastered written nursing IDs", e)
        }
    }

    private fun parseJson(raw: String): List<WrittenNursingQuestion> {
        return try {
            val arr = JSONArray(raw)
            val result = ArrayList<WrittenNursingQuestion>(arr.length())
            for (i in 0 until arr.length()) {
                val obj = arr.optJSONObject(i) ?: continue
                val id = obj.optString("id").trim()
                val question = obj.optString("question").trim()
                val modelAnswer = obj.optString("modelAnswer").trim()
                if (id.isBlank() || question.isBlank() || modelAnswer.isBlank()) continue

                val topic = NursingEssayTopic.fromIdOrNull(obj.optString("topic"))
                    ?: NursingEssayTopic.FUNDAMENTALS
                val kpArr = obj.optJSONArray("keyPoints")
                val keyPoints = buildList {
                    if (kpArr != null) {
                        for (j in 0 until kpArr.length()) {
                            val pt = kpArr.optString(j).trim()
                            if (pt.isNotBlank()) add(pt)
                        }
                    }
                }
                val difficulty = when (obj.optString("difficulty")) {
                    QuestionDifficulty.EASY.name -> QuestionDifficulty.EASY
                    QuestionDifficulty.HARD.name -> QuestionDifficulty.HARD
                    else -> QuestionDifficulty.MEDIUM
                }
                result.add(
                    WrittenNursingQuestion(
                        id = id,
                        topic = topic,
                        question = question,
                        modelAnswer = modelAnswer,
                        keyPoints = keyPoints,
                        reference = obj.optString("reference").ifBlank { topic.titleKh },
                        difficulty = difficulty
                    )
                )
            }
            result
        } catch (e: Exception) {
            Log.e(TAG, "Failed to parse written nursing Q&A cache", e)
            emptyList()
        }
    }

    private fun saveList(items: List<WrittenNursingQuestion>) {
        try {
            val arr = JSONArray()
            items.forEach { q ->
                val obj = JSONObject()
                    .put("id", q.id)
                    .put("topic", q.topic.id)
                    .put("question", q.question)
                    .put("modelAnswer", q.modelAnswer)
                    .put("keyPoints", JSONArray(q.keyPoints))
                    .put("reference", q.reference)
                    .put("difficulty", q.difficulty.name)
                arr.put(obj)
            }
            writeTextAtomically(bankFile, bankTmpFile, arr.toString())
        } catch (e: Exception) {
            Log.e(TAG, "Failed to save written nursing Q&As", e)
        }
    }

    private fun writeTextAtomically(target: File, tmp: File, content: String) {
        tmp.writeText(content, Charsets.UTF_8)
        if (!tmp.renameTo(target)) {
            target.writeText(content, Charsets.UTF_8)
            tmp.delete()
        }
    }

    private fun normalizeText(text: String): String =
        text.lowercase().replace(Regex("\\s+"), " ").trim()

    companion object {
        private const val TAG = "WrittenNursingStore"
        private const val BANK_FILE_NAME = "written_nursing_500_v1.json"
        private const val MASTERED_FILE_NAME = "written_nursing_mastered_v1.json"
        const val GOAL_WRITTEN_NURSING = 200
        const val MAX_STORED_WRITTEN_QUESTIONS = 250
    }
}
