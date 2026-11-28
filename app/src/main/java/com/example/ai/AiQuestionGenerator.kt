package com.example.ai

import android.util.Log
import com.example.data.model.CambodiaMinistry
import com.example.data.model.ExamCategory
import com.example.data.model.ExamQuestion
import com.example.data.model.HealthSpecialty
import com.example.data.model.QuestionDifficulty
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.generationConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

class AiQuestionGenerator {

    private val questionItemSchema = Schema.obj(
        properties = mapOf(
            "categoryId" to Schema.enumeration(
                values = listOf(
                    ExamCategory.GENERAL_KNOWLEDGE.id,
                    ExamCategory.CIVIL_SERVICE_LAW.id,
                    ExamCategory.ADMINISTRATION.id,
                    ExamCategory.LOGIC_IQ.id,
                    ExamCategory.DIGITAL_GOV.id,
                    ExamCategory.ENGLISH.id
                ),
                description = "Core civil-service exam subject category ID"
            ),
            "question" to Schema.string(
                description = "Clear, authentic Cambodian contract civil-servant exam question in Khmer (or English for ENGLISH category)"
            ),
            "options" to Schema.array(
                items = Schema.string(),
                description = "Exactly 4 distinct plausible multiple-choice options"
            ),
            "correctIndex" to Schema.integer(
                description = "Zero-based index (0, 1, 2, or 3) of the single correct option"
            ),
            "explanation" to Schema.string(
                description = "Clear, concise explanation in Khmer justifying why the answer is correct"
            ),
            "reference" to Schema.string(
                description = "Official Cambodian law, policy, ministry regulation, or academic reference"
            ),
            "difficulty" to Schema.enumeration(
                values = listOf("EASY", "MEDIUM", "HARD"),
                description = "Difficulty level"
            )
        )
    )

    private val batchResponseSchema = Schema.obj(
        properties = mapOf(
            "questions" to Schema.array(
                items = questionItemSchema,
                description = "List of newly generated unique multiple-choice questions"
            )
        )
    )

    private val model by lazy {
        Firebase.ai.generativeModel(
            modelName = MODEL_NAME,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = batchResponseSchema
                temperature = 0.9f
            }
        )
    }

    /**
     * Generates [targetCount] brand-new, non-repeating exam questions in batches of up to 10
     * using Firebase AI Logic (`gemini-3.8-flash`) with strict structured JSON output.
     */
    suspend fun generateQuestions(
        categoryId: String,
        targetCount: Int,
        customTopic: String = "",
        avoidQuestionSnippets: List<String> = emptyList(),
        onProgress: (generatedSoFar: Int, totalTarget: Int) -> Unit = { _, _ -> }
    ): List<ExamQuestion> {
        val safeTarget = targetCount.coerceIn(1, 50)
        val healthSpecialty = HealthSpecialty.fromIdOrNull(categoryId)
        val ministry = if (healthSpecialty != null) {
            CambodiaMinistry.MOH
        } else {
            CambodiaMinistry.fromIdOrNull(categoryId)
        }
        val fixedCategory = ExamCategory.fromIdOrNull(categoryId)

        val collected = mutableListOf<ExamQuestion>()
        val seenNormalized = avoidQuestionSnippets
            .map { normalizeText(it) }
            .toMutableSet()
        val recentSnippets = avoidQuestionSnippets.takeLast(20).toMutableList()

        val maxAttempts = ((safeTarget + BATCH_SIZE - 1) / BATCH_SIZE) + 2
        var attempt = 0
        val runStamp = System.currentTimeMillis()

        onProgress(0, safeTarget)

        while (collected.size < safeTarget && attempt < maxAttempts) {
            attempt++
            val remaining = safeTarget - collected.size
            val batchCount = remaining.coerceAtMost(BATCH_SIZE)

            val prompt = buildPrompt(
                categoryId = categoryId,
                fixedCategory = fixedCategory,
                ministry = ministry,
                healthSpecialty = healthSpecialty,
                batchCount = batchCount,
                customTopic = customTopic.trim(),
                recentSnippets = recentSnippets.takeLast(20),
                batchNumber = attempt
            )

            val response = try {
                withTimeout(TIMEOUT_MS) {
                    model.generateContent(prompt)
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI question generation timed out on batch $attempt", e)
                if (collected.isNotEmpty()) break
                throw e
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Firebase AI question generation failed on batch $attempt", e)
                if (collected.isNotEmpty()) break
                throw e
            }

            val jsonText = response.text
                ?: throw IllegalStateException("ម៉ូដែល AI មិនបានបញ្ជូនទិន្នន័យត្រឡប់មកវិញទេ។")

            val parsed = parseQuestionsJson(
                jsonText = jsonText,
                fixedCategory = fixedCategory,
                ministry = ministry,
                healthSpecialty = healthSpecialty,
                idPrefix = "ai_${runStamp}_b${attempt}"
            )

            parsed.forEach { q ->
                val norm = normalizeText(q.question)
                if (norm.length >= 8 && seenNormalized.add(norm) && collected.size < safeTarget) {
                    collected.add(q)
                    recentSnippets.add(q.question.take(90))
                }
            }

            onProgress(collected.size, safeTarget)
        }

        if (collected.isEmpty()) {
            throw IllegalStateException("មិនអាចបង្កើតសំណួរថ្មីបានទេ សូមសាកល្បងម្តងទៀត។")
        }

        return collected
    }

    private fun buildPrompt(
        categoryId: String,
        fixedCategory: ExamCategory?,
        ministry: CambodiaMinistry?,
        healthSpecialty: HealthSpecialty?,
        batchCount: Int,
        customTopic: String,
        recentSnippets: List<String>,
        batchNumber: Int
    ): String {
        val focusDescription = when {
            healthSpecialty != null -> buildString {
                append("ក្រសួងគោលដៅ៖ ក្រសួងសុខាភិបាល (MoH) — ផ្នែកឯកទេស៖ ${healthSpecialty.nameKh} (${healthSpecialty.code}). ")
                append("វិសាលភាព៖ ${healthSpecialty.descriptionKh} ")
                append("ប្រធានបទឯកទេសត្រូវផ្តោតសុទ្ធសាធ៖ ${healthSpecialty.topicsKh.joinToString("; ")}. ")
                append("ឯកសារគោល៖ ${healthSpecialty.legalRefKh}. ")
                append("បង្កើតសំណួរឯកទេសវេជ្ជសាស្ត្រ/សុខាភិបាលសុទ្ធសម្រាប់ការប្រឡងក្រសួងសុខាភិបាលផ្នែក ${healthSpecialty.shortNameKh} ដោយហាមលាយឡំជាមួយឯកទេសផ្សេង។")
            }
            ministry != null -> buildString {
                append("ក្រសួងគោលដៅ៖ ${ministry.nameKh} (${ministry.acronym}). ")
                append("បេសកកម្ម៖ ${ministry.missionKh} ")
                append("ប្រធានបទគួរផ្តោត៖ ${ministry.examTopicsKh.joinToString("; ")}. ")
                append("ឯកសារច្បាប់គោល៖ ${ministry.legalRefKh}. ")
                append("បង្កើតសំណួរឯកទេសដែលពាក់ព័ន្ធផ្ទាល់នឹងការប្រឡងជ្រើសរើសមន្ត្រីកិច្ចព្រមព្រៀងការងារនៅក្រសួងនេះ។")
            }
            fixedCategory == ExamCategory.GENERAL_KNOWLEDGE -> {
                "មុខវិជ្ជាគោលដៅ៖ វប្បធម៌ទូទៅ គោលនយោបាយជាតិ ប្រវត្តិសាស្ត្រ និងព្រឹត្តិការណ៍សង្គមថ្មីៗ (GENERAL_KNOWLEDGE)។ " +
                    "ត្រូវបែងចែកសំណួរឱ្យចម្រុះ និងមានតុល្យភាពលើ ៤ ផ្នែកសំខាន់ៗ៖ " +
                    "(១) វប្បធម៌ទូទៅ បេតិកភណ្ឌជាតិ UNESCO ប្រពៃណី អក្សរសិល្ប៍ និងសិល្បៈខ្មែរ, " +
                    "(២) គោលនយោបាយជាតិ យុទ្ធសាស្ត្របញ្ចកោណ កម្មវិធីអាទិភាព ៦ ចំណុច វិធានការគន្លឹះ ៥ និងរដ្ឋធម្មនុញ្ញ, " +
                    "(៣) ប្រវត្តិសាស្ត្រកម្ពុជា (ហ្វូណន ចេនឡា អង្គរ ក្រោយអង្គរ អាណាព្យាបាល សង្គមរាស្ត្រនិយម សម័យទំនើប) និងប្រវត្តិសាស្ត្រតំបន់/ពិភពលោក, " +
                    "(៤) ព្រឹត្តិការណ៍សង្គមថ្មីៗ និងសមិទ្ធផលអភិវឌ្ឍន៍សហសម័យ (ព្រែកជីកហ្វូណនតេជោ ក្រមាខ្មែរ បាគង-KHQR Verify.gov.kh TVET 1.5M បរិស្ថាន សុវត្ថិភាពសាយប័រ អាស៊ាន និងកិច្ចប្រជុំអន្តរជាតិ)។ " +
                    "គ្រប់សំណួរទាំងអស់ត្រូវដាក់ categoryId = \"GENERAL_KNOWLEDGE\"។"
            }
            fixedCategory != null -> {
                "មុខវិជ្ជាគោលដៅ៖ ${fixedCategory.titleKh} (${fixedCategory.id}) — ${fixedCategory.subtitleKh}. " +
                    "គ្រប់សំណួរទាំងអស់ត្រូវដាក់ categoryId = \"${fixedCategory.id}\"។"
            }
            else -> {
                "ចម្រុះគ្រប់មុខវិជ្ជាស្នូលទាំង ៦ សម្រាប់ការប្រឡងប្រជែងមន្ត្រីកិច្ចព្រមព្រៀងការងារនៅប្រទេសកម្ពុជា " +
                    "(GENERAL_KNOWLEDGE, CIVIL_SERVICE_LAW, ADMINISTRATION, LOGIC_IQ, DIGITAL_GOV, ENGLISH) ដោយបែងចែកឱ្យស្មើភាពគ្នា។"
            }
        }

        val customTopicInstruction = if (customTopic.isNotBlank()) {
            "\nប្រធានបទពិសេសដែលបេក្ខជនស្នើសុំបន្ថែម៖ \"$customTopic\" — សូមផ្តោតសំណួរឱ្យចំប្រធានបទនេះ។"
        } else {
            ""
        }

        val avoidSection = if (recentSnippets.isNotEmpty()) {
            "\nហាមដាច់ខាតបង្កើតសំណួរជាន់គ្នា ឬស្រដៀងនឹងសំណួរចាស់ទាំងនេះ៖\n" +
                recentSnippets.joinToString("\n") { "- $it" }
        } else {
            ""
        }

        return """
            អ្នកគឺជាគណៈកម្មការជំនាញរៀបចំវិញ្ញាសាប្រឡងប្រជែងជ្រើសរើសមន្ត្រីកិច្ចព្រមព្រៀងការងារ នៃព្រះរាជាណាចក្រកម្ពុជា។
            សូមបង្កើតសំណួរពហុជ្រើសរើសថ្មីស្រឡាងចំនួន $batchCount សំណួរ (ជុំទី $batchNumber) ដែលមិនជាន់គ្នា មានខ្លឹមសារត្រឹមត្រូវតាមច្បាប់ គោលនយោបាយ និងបរិបទកម្ពុជាពិតប្រាកដ។

            $focusDescription$customTopicInstruction

            លក្ខខណ្ឌតឹងរ៉ឹង៖
            1. បង្កើតសំណួរចំនួន $batchCount ឱ្យបានគ្រប់ចំនួន។
            2. សំណួរនីមួយៗត្រូវមានជម្រើសចម្លើយចំនួន ៤ គត់ (options មាន ៤ ធាតុ) ដែលមានចម្លើយត្រឹមត្រូវតែ ១ គត់។
            3. ចែកចាយ correctIndex (0, 1, 2, 3) ឱ្យចម្រុះគ្នា កុំដាក់តែលេខ 0 ទាំងអស់។
            4. សំណួរ និងជម្រើសត្រូវសរសេរជាភាសាខ្មែរច្បាស់លាស់ ត្រឹមត្រូវតាមអក្ខរាវិរុទ្ធ (លើកលែងតែមុខវិជ្ជា ENGLISH ដែលសំណួរ និងជម្រើសជាភាសាអង់គ្លេសរដ្ឋបាល ប៉ុន្តែ explanation ជាភាសាខ្មែរ)។
            5. ផ្តល់ការបកស្រាយ (explanation) ជាភាសាខ្មែរខ្លីច្បាស់ និងឯកសារយោង (reference) ត្រឹមត្រូវ។
            6. សម្រាប់សំណួរ LOGIC_IQ ត្រូវផ្ទៀងផ្ទាត់ការគណនាគណិតវិទ្យាឱ្យត្រឹមត្រូវ ១០០%។
            $avoidSection
        """.trimIndent()
    }

    private fun parseQuestionsJson(
        jsonText: String,
        fixedCategory: ExamCategory?,
        ministry: CambodiaMinistry?,
        healthSpecialty: HealthSpecialty?,
        idPrefix: String
    ): List<ExamQuestion> {
        val root = JSONObject(jsonText)
        val array = root.optJSONArray("questions") ?: return emptyList()
        val result = mutableListOf<ExamQuestion>()

        for (i in 0 until array.length()) {
            val item = array.optJSONObject(i) ?: continue
            val questionText = item.optString("question").trim()
            val optionsArray = item.optJSONArray("options") ?: continue
            val options = mutableListOf<String>()
            for (j in 0 until optionsArray.length()) {
                val opt = optionsArray.optString(j).trim()
                if (opt.isNotBlank()) options.add(opt)
            }
            if (questionText.isBlank() || options.size != 4) continue

            val correctIndex = item.optInt("correctIndex", -1)
            if (correctIndex !in 0..3) continue

            val category = fixedCategory
                ?: ExamCategory.fromIdOrNull(item.optString("categoryId"))
                ?: ExamCategory.ADMINISTRATION

            val difficulty = when (item.optString("difficulty").uppercase()) {
                "EASY" -> QuestionDifficulty.EASY
                "HARD" -> QuestionDifficulty.HARD
                else -> QuestionDifficulty.MEDIUM
            }

            val explanation = item.optString("explanation").trim()
                .ifBlank { "ចម្លើយត្រឹមត្រូវគឺ (${options[correctIndex]})។" }
            val reference = item.optString("reference").trim()
                .ifBlank { healthSpecialty?.legalRefKh ?: ministry?.legalRefKh ?: category.titleKh }

            result.add(
                ExamQuestion(
                    id = "${idPrefix}_q$i",
                    category = category,
                    question = questionText,
                    options = options,
                    correctIndex = correctIndex,
                    explanation = explanation,
                    reference = reference,
                    difficulty = difficulty,
                    ministry = ministry,
                    healthSpecialty = healthSpecialty
                )
            )
        }
        return result
    }

    private fun normalizeText(text: String): String =
        text.lowercase().replace(Regex("\\s+"), " ").trim()

    companion object {
        private const val TAG = "AiQuestionGenerator"
        private const val MODEL_NAME = "gemini-3.8-flash"
        private const val BATCH_SIZE = 10
        private const val TIMEOUT_MS = 60_000L
    }
}
