package com.example.data.questionbank

import android.content.Context
import android.util.JsonReader
import android.util.JsonToken
import android.util.Log
import com.example.data.model.CambodiaMinistry
import com.example.data.model.ExamCategory
import com.example.data.model.ExamQuestion
import com.example.data.model.HealthSpecialty
import com.example.data.model.NursingEssayTopic
import com.example.data.model.QuestionDifficulty
import com.example.data.model.WrittenNursingQuestion
import java.io.BufferedInputStream
import java.io.InputStream
import java.io.InputStreamReader
import java.nio.charset.StandardCharsets
import java.util.zip.GZIPInputStream

/**
 * Streams pre-bundled compressed Khmer question banks from `assets/questionbank/`
 * so all 13,200+ MCQ & written nursing questions are immediately available 100% offline
 * with zero runtime API/AI calls required.
 *
 * Uses the `.qbank` extension (instead of `.gz`) so Android's AAPT2 does not strip
 * the `.gz` extension or auto-decompress the files during APK packaging.
 */
object BundledAssetQuestionLoader {

    private const val TAG = "BundledAssetLoader"

    private val MCQ_ASSET_FILES = listOf(
        "questionbank/mcs_5000.qbank",
        "questionbank/moh_specialties_7000.qbank",
        "questionbank/general_knowledge_1000.qbank",
        "questionbank/english_grammar_qcm.qbank"
    )

    private const val WRITTEN_NURSING_ASSET_FILE = "questionbank/written_nursing_200.qbank"

    private fun openJsonStream(raw: InputStream): InputStream {
        val buffered = BufferedInputStream(raw, 16 * 1024)
        buffered.mark(2)
        val b1 = buffered.read()
        val b2 = buffered.read()
        buffered.reset()
        return if (b1 == 0x1f && b2 == 0x8b) {
            GZIPInputStream(buffered, 16 * 1024)
        } else {
            buffered
        }
    }

    fun loadBundledMcqQuestions(context: Context): List<ExamQuestion> {
        val result = ArrayList<ExamQuestion>(13000)
        val appContext = context.applicationContext
        for (assetPath in MCQ_ASSET_FILES) {
            try {
                appContext.assets.open(assetPath).use { raw ->
                    openJsonStream(raw).use { jsonStream ->
                        JsonReader(InputStreamReader(jsonStream, StandardCharsets.UTF_8)).use { reader ->
                            reader.beginArray()
                            while (reader.hasNext()) {
                                readMcqObject(reader)?.let { result.add(it) }
                            }
                            reader.endArray()
                        }
                    }
                }
            } catch (e: Exception) {
                Log.e(TAG, "Failed to load bundled MCQ asset: $assetPath", e)
            }
        }
        return result
    }

    fun loadBundledWrittenNursingQuestions(context: Context): List<WrittenNursingQuestion> {
        val result = ArrayList<WrittenNursingQuestion>(200)
        val appContext = context.applicationContext
        try {
            appContext.assets.open(WRITTEN_NURSING_ASSET_FILE).use { raw ->
                openJsonStream(raw).use { jsonStream ->
                    JsonReader(InputStreamReader(jsonStream, StandardCharsets.UTF_8)).use { reader ->
                        reader.beginArray()
                        while (reader.hasNext()) {
                            readWrittenNursingObject(reader)?.let { result.add(it) }
                        }
                        reader.endArray()
                    }
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to load bundled written nursing asset", e)
        }
        return result
    }

    private fun readMcqObject(reader: JsonReader): ExamQuestion? {
        var id = ""
        var catId = ""
        var question = ""
        val options = ArrayList<String>(4)
        var correctIndex = 0
        var explanation = ""
        var reference = ""
        var difficultyName = "MEDIUM"
        var ministryId: String? = null
        var specialtyId: String? = null

        reader.beginObject()
        while (reader.hasNext()) {
            when (reader.nextName()) {
                "i" -> id = readNullableString(reader).orEmpty()
                "c" -> catId = readNullableString(reader).orEmpty()
                "q" -> question = readNullableString(reader).orEmpty()
                "o" -> {
                    reader.beginArray()
                    while (reader.hasNext()) {
                        readNullableString(reader)?.let { options.add(it) }
                    }
                    reader.endArray()
                }
                "a" -> correctIndex = reader.nextInt()
                "e" -> explanation = readNullableString(reader).orEmpty()
                "r" -> reference = readNullableString(reader).orEmpty()
                "d" -> difficultyName = readNullableString(reader) ?: "MEDIUM"
                "m" -> ministryId = readNullableString(reader)
                "s" -> specialtyId = readNullableString(reader)
                else -> reader.skipValue()
            }
        }
        reader.endObject()

        if (id.isBlank() || question.isBlank() || options.size < 2 || correctIndex !in options.indices) {
            return null
        }

        val category = ExamCategory.fromIdOrNull(catId) ?: ExamCategory.GENERAL_KNOWLEDGE
        val difficulty = runCatching { QuestionDifficulty.valueOf(difficultyName) }
            .getOrDefault(QuestionDifficulty.MEDIUM)
        val ministry = ministryId?.let { CambodiaMinistry.fromIdOrNull(it) }
        val healthSpecialty = specialtyId?.let { HealthSpecialty.fromIdOrNull(it) }

        return ExamQuestion(
            id = id,
            category = category,
            question = question,
            options = options,
            correctIndex = correctIndex,
            explanation = explanation,
            reference = reference,
            difficulty = difficulty,
            ministry = ministry,
            healthSpecialty = healthSpecialty
        )
    }

    private fun readWrittenNursingObject(reader: JsonReader): WrittenNursingQuestion? {
        var id = ""
        var topicId = ""
        var question = ""
        var modelAnswer = ""
        val keyPoints = ArrayList<String>(4)
        var reference = ""
        var difficultyName = "MEDIUM"

        reader.beginObject()
        while (reader.hasNext()) {
            when (reader.nextName()) {
                "i" -> id = readNullableString(reader).orEmpty()
                "t" -> topicId = readNullableString(reader).orEmpty()
                "q" -> question = readNullableString(reader).orEmpty()
                "a" -> modelAnswer = readNullableString(reader).orEmpty()
                "k" -> {
                    reader.beginArray()
                    while (reader.hasNext()) {
                        readNullableString(reader)?.let { keyPoints.add(it) }
                    }
                    reader.endArray()
                }
                "r" -> reference = readNullableString(reader).orEmpty()
                "d" -> difficultyName = readNullableString(reader) ?: "MEDIUM"
                else -> reader.skipValue()
            }
        }
        reader.endObject()

        if (id.isBlank() || question.isBlank() || modelAnswer.isBlank()) {
            return null
        }

        val topic = NursingEssayTopic.fromIdOrNull(topicId) ?: NursingEssayTopic.FUNDAMENTALS
        val difficulty = runCatching { QuestionDifficulty.valueOf(difficultyName) }
            .getOrDefault(QuestionDifficulty.MEDIUM)

        return WrittenNursingQuestion(
            id = id,
            topic = topic,
            question = question,
            modelAnswer = modelAnswer,
            keyPoints = keyPoints,
            reference = reference,
            difficulty = difficulty
        )
    }

    private fun readNullableString(reader: JsonReader): String? {
        return if (reader.peek() == JsonToken.NULL) {
            reader.nextNull()
            null
        } else {
            reader.nextString()
        }
    }
}
