package com.example.ai

import android.util.Log
import com.example.data.model.NursingEssayTopic
import com.example.data.model.QuestionDifficulty
import com.example.data.model.WrittenEssayEvaluation
import com.example.data.model.WrittenNursingQuestion
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.generationConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

class AiWrittenNursingGenerator {

    private val essayItemSchema = Schema.obj(
        properties = mapOf(
            "question" to Schema.string(
                description = "Authentic Cambodian Associate Nurse (គិលានុបដ្ឋាកមធ្យម) written essay exam question in Khmer"
            ),
            "modelAnswer" to Schema.string(
                description = "Comprehensive, well-structured Khmer model essay answer with numbered steps/sections suitable for exam full marks"
            ),
            "keyPoints" to Schema.array(
                items = Schema.string(),
                description = "3 to 5 concise bullet key points required to earn full exam marks in Khmer"
            ),
            "reference" to Schema.string(
                description = "Official Cambodian MoH guideline, Nursing Protocol, WHO, or clinical reference in Khmer"
            ),
            "difficulty" to Schema.enumeration(
                values = listOf("EASY", "MEDIUM", "HARD"),
                description = "Exam difficulty level"
            )
        )
    )

    private val batchSchema = Schema.obj(
        properties = mapOf(
            "questions" to Schema.array(
                items = essayItemSchema,
                description = "List of unique written/essay Associate Nurse Q&As"
            )
        )
    )

    private val evaluationSchema = Schema.obj(
        properties = mapOf(
            "scoreOutOf10" to Schema.integer(
                description = "Fair exam score from 0 to 10"
            ),
            "strengthsKh" to Schema.string(
                description = "Short encouraging feedback in Khmer on what the candidate answered accurately"
            ),
            "missingPointsKh" to Schema.string(
                description = "Key clinical points or steps missing or inaccurate in the candidate's answer in Khmer"
            ),
            "suggestionKh" to Schema.string(
                description = "Practical tip in Khmer on how to structure a 10/10 exam essay response"
            )
        )
    )

    private val generationModel by lazy {
        Firebase.ai.generativeModel(
            modelName = MODEL_NAME,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = batchSchema
                temperature = 0.85f
            }
        )
    }

    private val evaluationModel by lazy {
        Firebase.ai.generativeModel(
            modelName = MODEL_NAME,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = evaluationSchema
                temperature = 0.3f
            }
        )
    }

    suspend fun generateWrittenBatch(
        topic: NursingEssayTopic,
        count: Int,
        avoidSnippets: List<String> = emptyList()
    ): List<WrittenNursingQuestion> {
        val safeCount = count.coerceIn(1, BATCH_SIZE)
        val avoidBlock = if (avoidSnippets.isNotEmpty()) {
            "\nហាមដាច់ខាតបង្កើតសំណួរជាន់គ្នា ឬស្រដៀងនឹងសំណួរចាស់ទាំងនេះ៖\n" +
                avoidSnippets.takeLast(30).joinToString("\n") { "- $it" }
        } else {
            ""
        }

        val prompt = """
            អ្នកគឺជាសាស្ត្រាចារ្យគិលានុបដ្ឋាកជាន់ខ្ពស់ និងជាគណៈកម្មការតាក់តែងវិញ្ញាសាប្រឡងប្រជែងក្រសួងសុខាភិបាលកម្ពុជា សម្រាប់ជំនាញ «គិលានុបដ្ឋាកមធ្យម (Associate Degree in Nursing - ADN)»។
            សូមបង្កើតសំណួរ-ចម្លើយសរសេរបកស្រាយ (Written/Essay Exam Q&A) ថ្មីស្រឡាងចំនួន $safeCount សំណួរ ដែលមានគុណភាពខ្ពស់ និងត្រឹមត្រូវតាមពិធីសារក្រសួងសុខាភិបាល។

            ប្រធានបទគោលដៅ៖ ${topic.titleKh} (${topic.shortTitleKh})

            លក្ខខណ្ឌតឹងរ៉ឹង៖
            1. បង្កើតសំណួរសរសេរបកស្រាយឱ្យបានគ្រប់ចំនួន $safeCount សំណួរ ដូចសំណួរប្រឡងក្របខ័ណ្ឌ/មន្ត្រីកិច្ចព្រមព្រៀងពិតប្រាកដ (ឧ. ចូររៀបរាប់..., ចូរបកស្រាយ..., ចូរពន្យល់នីតិវិធី..., ករណីសិក្សាអ្នកជំងឺ...)។
            2. ចម្លើយគំរូ (modelAnswer) ត្រូវសរសេរជាភាសាខ្មែរក្បោះក្បាយ ច្បាស់លាស់ រៀបរាប់ជាចំណុចលេខរៀង (១, ២, ៣...) និងមានហេតុផលគ្លីនិកត្រឹមត្រូវ។
            3. ចំណុចស្នូល (keyPoints) ត្រូវមានពី ៣ ទៅ ៥ ចំណុចខ្លីៗដែលបេក្ខជនត្រូវចាំដាក់ក្នុងចម្លើយដើម្បីបានពិន្ទុពេញ។
            4. ផ្តល់ឯកសារយោង (reference) ត្រឹមត្រូវ (ដូចជា គោលការណ៍ណែនាំក្រសួងសុខាភិបាល, គណៈគិលានុបដ្ឋាកកម្ពុជា, WHO, IPC)។
            5. ហាមប្រើពាក្យខុសអក្ខរាវិរុទ្ធ ឬព័ត៌មានវេជ្ជសាស្ត្រមិនពិតប្រាកដ។
            6. វាក្យស័ព្ទបច្ចេកទេសគិលានុបដ្ឋាក៖ ពាក្យ Assessment ត្រូវបកប្រែជាភាសាខ្មែរថា «ការប៉ាន់ប្រមាណ» (រីឯ Evaluation ជា «ការវាយតម្លៃ») តាមកម្មវិធីសិក្សាគិលានុបដ្ឋាកកម្ពុជា។
            $avoidBlock
        """.trimIndent()

        val response = try {
            withTimeout(TIMEOUT_MS) {
                generationModel.generateContent(prompt)
            }
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Written nursing generation timed out for ${topic.id}", e)
            throw e
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Written nursing generation failed for ${topic.id}", e)
            throw e
        }

        val jsonText = response.text
            ?: throw IllegalStateException("ម៉ូដែល AI មិនបានបញ្ជូនទិន្នន័យត្រឡប់មកវិញទេ។")

        val root = JSONObject(jsonText)
        val array = root.optJSONArray("questions") ?: return emptyList()
        val stamp = System.currentTimeMillis()
        val result = mutableListOf<WrittenNursingQuestion>()

        for (i in 0 until array.length()) {
            val item = array.optJSONObject(i) ?: continue
            val qText = item.optString("question").trim()
            val answerText = item.optString("modelAnswer").trim()
            if (qText.length < 10 || answerText.length < 20) continue

            val kpArr = item.optJSONArray("keyPoints")
            val keyPoints = buildList {
                if (kpArr != null) {
                    for (j in 0 until kpArr.length()) {
                        val pt = kpArr.optString(j).trim()
                        if (pt.isNotBlank()) add(pt)
                    }
                }
            }.ifEmpty { listOf("រៀបរាប់នីតិវិធី និងគោលការណ៍គ្លីនិកឱ្យបានគ្រប់ជ្រុងជ្រោយ") }

            val diff = when (item.optString("difficulty").uppercase()) {
                "EASY" -> QuestionDifficulty.EASY
                "HARD" -> QuestionDifficulty.HARD
                else -> QuestionDifficulty.MEDIUM
            }
            val ref = item.optString("reference").trim().ifBlank { topic.titleKh }

            result.add(
                WrittenNursingQuestion(
                    id = "ai_wn_${stamp}_$i",
                    topic = topic,
                    question = qText,
                    modelAnswer = answerText,
                    keyPoints = keyPoints,
                    reference = ref,
                    difficulty = diff
                )
            )
        }
        return result
    }

    suspend fun evaluateUserEssay(
        question: WrittenNursingQuestion,
        userAnswer: String
    ): WrittenEssayEvaluation {
        val trimmed = userAnswer.trim()
        require(trimmed.length >= 5) { "សូមសរសេរចម្លើយរបស់អ្នកជាមុនសិន។" }

        val prompt = """
            អ្នកគឺជាគណៈកម្មការកែវិញ្ញាសាប្រឡងប្រជែងជំនាញ «គិលានុបដ្ឋាកមធ្យម» នៃក្រសួងសុខាភិបាលកម្ពុជា។
            សូមកែ និងដាក់ពិន្ទុលើចម្លើយសរសេររបស់បេក្ខជន (ពិន្ទុពី 0 ដល់ 10) ដោយយុត្តិធម៌ និងលើកទឹកចិត្ត។

            សំណួរ៖ ${question.question}
            ចំណុចស្នូលគំរូ៖ ${question.keyPoints.joinToString("; ")}
            ចម្លើយគំរូ៖ ${question.modelAnswer}

            ចម្លើយរបស់បេក្ខជន៖
            $trimmed

            សូមផ្តល់ពិន្ទុ (scoreOutOf10), ចំណុចល្អ (strengthsKh), ចំណុចខ្វះខាត/ត្រូវកែ (missingPointsKh) និងយោបល់ណែនាំដើម្បីបានពិន្ទុខ្ពស់ (suggestionKh) ជាភាសាខ្មែរច្បាស់លាស់។
        """.trimIndent()

        val response = try {
            withTimeout(TIMEOUT_MS) {
                evaluationModel.generateContent(prompt)
            }
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Essay evaluation timed out", e)
            throw e
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Essay evaluation failed", e)
            throw e
        }

        val jsonText = response.text
            ?: throw IllegalStateException("មិនអាចទទួលលទ្ធផលកែចម្លើយពី AI បានទេ។")
        val obj = JSONObject(jsonText)
        return WrittenEssayEvaluation(
            questionId = question.id,
            scoreOutOf10 = obj.optInt("scoreOutOf10", 5).coerceIn(0, 10),
            strengthsKh = obj.optString("strengthsKh").trim().ifBlank { "អ្នកបានព្យាយាមបកស្រាយចំប្រធានបទ។" },
            missingPointsKh = obj.optString("missingPointsKh").trim().ifBlank { "សូមផ្ទៀងផ្ទាត់បន្ថែមជាមួយចម្លើយគំរូ។" },
            suggestionKh = obj.optString("suggestionKh").trim().ifBlank { "រៀបចំចម្លើយជាចំណុចលេខរៀងឱ្យច្បាស់លាស់។" }
        )
    }

    companion object {
        private const val TAG = "AiWrittenNursingGen"
        private const val MODEL_NAME = "gemini-3.8-flash"
        const val BATCH_SIZE = 5
        private const val TIMEOUT_MS = 60_000L
    }
}
