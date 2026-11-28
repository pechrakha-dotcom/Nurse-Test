package com.example.data.questionbank

import android.content.Context
import android.util.Log
import com.example.data.model.CambodiaMinistry
import com.example.data.model.ExamCategory
import com.example.data.model.ExamQuestion
import com.example.data.model.HealthSpecialty
import com.example.data.model.QuestionDifficulty
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

/**
 * High-capacity persistent on-device vault (up to 5,000+ generated Q&As) stored in an
 * atomic app-private JSON file so large 5,000-question banks load fast and never hit
 * SharedPreferences size limits, while seamlessly migrating any older cached questions.
 */
class DynamicQuestionStore(context: Context) {

    private val appContext = context.applicationContext
    private val legacyPrefs = appContext.getSharedPreferences(
        LEGACY_PREFS_NAME,
        Context.MODE_PRIVATE
    )
    private val bankFile = File(appContext.filesDir, BANK_FILE_NAME)
    private val bankTmpFile = File(appContext.filesDir, "$BANK_FILE_NAME.tmp")
    private val seenFile = File(appContext.filesDir, SEEN_FILE_NAME)
    private val seenTmpFile = File(appContext.filesDir, "$SEEN_FILE_NAME.tmp")

    @Synchronized
    fun loadAll(): List<ExamQuestion> {
        val raw = when {
            bankFile.exists() -> runCatching { bankFile.readText(Charsets.UTF_8) }.getOrNull()
            else -> {
                // One-time seamless migration from legacy SharedPreferences storage
                val legacyRaw = legacyPrefs.getString(KEY_QUESTIONS, null)
                if (!legacyRaw.isNullOrBlank()) {
                    writeTextAtomically(bankFile, bankTmpFile, legacyRaw)
                    legacyPrefs.edit().remove(KEY_QUESTIONS).apply()
                }
                legacyRaw
            }
        } ?: return emptyList()

        return parseQuestionsJson(raw)
    }

    @Synchronized
    fun appendAndSave(newQuestions: List<ExamQuestion>): List<ExamQuestion> {
        if (newQuestions.isEmpty()) return loadAll()
        val existing = loadAll()
        val seenTextNorm = existing.mapTo(HashSet()) { normalizeText(it.question) }
        val existingIds = existing.mapTo(HashSet()) { it.id }

        val toAppend = newQuestions.filter { q ->
            val norm = normalizeText(q.question)
            q.id.isNotBlank() &&
                q.id !in existingIds &&
                norm.length >= 6 &&
                seenTextNorm.add(norm)
        }
        if (toAppend.isEmpty()) return existing

        val merged = (existing + toAppend).takeLast(MAX_CACHED_QUESTIONS)
        saveList(merged)
        return merged
    }

    private fun parseQuestionsJson(raw: String): List<ExamQuestion> {
        return try {
            val array = JSONArray(raw)
            val result = ArrayList<ExamQuestion>(array.length())
            for (i in 0 until array.length()) {
                val obj = array.optJSONObject(i) ?: continue
                val id = obj.optString("id").trim()
                val question = obj.optString("question").trim()
                val optsJson = obj.optJSONArray("options") ?: continue
                val options = (0 until optsJson.length()).map { optsJson.optString(it) }
                val correctIndex = obj.optInt("correctIndex", -1)
                if (id.isBlank() || question.isBlank() || options.size != 4 || correctIndex !in 0..3) {
                    continue
                }
                val category = ExamCategory.fromIdOrNull(obj.optString("category"))
                    ?: ExamCategory.GENERAL_KNOWLEDGE
                val ministry = obj.optString("ministry").takeIf { it.isNotBlank() }
                    ?.let { CambodiaMinistry.fromIdOrNull(it) }
                val healthSpecialty = obj.optString("healthSpecialty").takeIf { it.isNotBlank() }
                    ?.let { HealthSpecialty.fromIdOrNull(it) }
                val difficulty = when (obj.optString("difficulty")) {
                    QuestionDifficulty.EASY.name -> QuestionDifficulty.EASY
                    QuestionDifficulty.HARD.name -> QuestionDifficulty.HARD
                    else -> QuestionDifficulty.MEDIUM
                }
                result.add(
                    ExamQuestion(
                        id = id,
                        category = category,
                        question = question,
                        options = options,
                        correctIndex = correctIndex,
                        explanation = obj.optString("explanation"),
                        reference = obj.optString("reference"),
                        difficulty = difficulty,
                        ministry = ministry ?: if (healthSpecialty != null) CambodiaMinistry.MOH else null,
                        healthSpecialty = healthSpecialty
                    )
                )
            }
            result
        } catch (e: Exception) {
            Log.e(TAG, "Failed to load cached dynamic questions", e)
            emptyList()
        }
    }

    private fun saveList(questions: List<ExamQuestion>) {
        try {
            val array = JSONArray()
            questions.forEach { q ->
                val obj = JSONObject()
                    .put("id", q.id)
                    .put("category", q.category.id)
                    .put("question", q.question)
                    .put("options", JSONArray(q.options))
                    .put("correctIndex", q.correctIndex)
                    .put("explanation", q.explanation)
                    .put("reference", q.reference)
                    .put("difficulty", q.difficulty.name)
                    .put("ministry", q.ministry?.id.orEmpty())
                    .put("healthSpecialty", q.healthSpecialty?.id.orEmpty())
                array.put(obj)
            }
            writeTextAtomically(bankFile, bankTmpFile, array.toString())
        } catch (e: Exception) {
            Log.e(TAG, "Failed to save dynamic questions vault", e)
        }
    }

    @Synchronized
    fun loadSeenQuestionIds(): Set<String> {
        return try {
            if (seenFile.exists()) {
                val raw = seenFile.readText(Charsets.UTF_8)
                val arr = JSONArray(raw)
                val set = LinkedHashSet<String>(arr.length())
                for (i in 0 until arr.length()) {
                    val id = arr.optString(i)
                    if (id.isNotBlank()) set.add(id)
                }
                set
            } else {
                val legacySet = legacyPrefs.getStringSet(KEY_SEEN_IDS, emptySet())?.toSet() ?: emptySet()
                if (legacySet.isNotEmpty()) {
                    saveSeenQuestionIds(legacySet)
                    legacyPrefs.edit().remove(KEY_SEEN_IDS).apply()
                }
                legacySet
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to load seen question IDs", e)
            emptySet()
        }
    }

    @Synchronized
    fun saveSeenQuestionIds(ids: Set<String>) {
        try {
            val bounded = if (ids.size > MAX_SEEN_IDS) {
                ids.toList().takeLast(MAX_SEEN_IDS)
            } else {
                ids.toList()
            }
            val arr = JSONArray(bounded)
            writeTextAtomically(seenFile, seenTmpFile, arr.toString())
        } catch (e: Exception) {
            Log.e(TAG, "Failed to save seen question IDs", e)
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
        private const val TAG = "DynamicQuestionStore"
        private const val LEGACY_PREFS_NAME = "khmer_exam_dynamic_questions_v1"
        private const val KEY_QUESTIONS = "generated_questions_json"
        private const val KEY_SEEN_IDS = "seen_question_ids_v1"
        private const val BANK_FILE_NAME = "khmer_exam_question_bank_5000.json"
        private const val SEEN_FILE_NAME = "khmer_exam_seen_ids_v2.json"
        const val GOAL_TOTAL_QUESTIONS = 5000
        const val GOAL_PER_HEALTH_SPECIALTY = 1000
        const val GOAL_GENERAL_CULTURE = 1000
        const val MAX_CACHED_QUESTIONS = 15000
        private const val MAX_SEEN_IDS = 15000
    }
}
