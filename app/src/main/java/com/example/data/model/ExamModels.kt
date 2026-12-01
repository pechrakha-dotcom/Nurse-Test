package com.example.data.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

enum class ExamCategory(
    val id: String,
    val titleKh: String,
    val shortTitleKh: String,
    val subtitleKh: String
) {
    GENERAL_KNOWLEDGE(
        id = "GENERAL_KNOWLEDGE",
        titleKh = "វប្បធម៌ទូទៅ គោលនយោបាយ ប្រវត្តិសាស្ត្រ និងព្រឹត្តិការណ៍សង្គម",
        shortTitleKh = "វប្បធម៌ទូទៅ",
        subtitleKh = "វប្បធម៌ខ្មែរ • គោលនយោបាយជាតិ • ប្រវត្តិសាស្ត្រ • ព្រឹត្តិការណ៍សង្គមថ្មីៗ"
    ),
    CIVIL_SERVICE_LAW(
        id = "CIVIL_SERVICE_LAW",
        titleKh = "ច្បាប់មុខងារសាធារណៈ និងកិច្ចព្រមព្រៀងការងារ",
        shortTitleKh = "ច្បាប់មុខងារសាធារណៈ",
        subtitleKh = "សហលក្ខន្តិកៈមន្ត្រី • អនុក្រឹត្យមន្ត្រីកិច្ចព្រមព្រៀងការងារ"
    ),
    ADMINISTRATION(
        id = "ADMINISTRATION",
        titleKh = "វិជ្ជាជីវៈរដ្ឋបាល និងលិខិតរដ្ឋបាល",
        shortTitleKh = "រដ្ឋបាលសាធារណៈ",
        subtitleKh = "បទដ្ឋានគតិយុត្ត • លិខិតរដ្ឋបាល • សេវាសាធារណៈ"
    ),
    LOGIC_IQ(
        id = "LOGIC_IQ",
        titleKh = "តក្កវិទ្យា និងការវិភាគ (IQ)",
        shortTitleKh = "តក្កវិទ្យា & IQ",
        subtitleKh = "លំដាប់លេខ • ការគិតវិភាគ • គណិតវិទ្យារដ្ឋបាល"
    ),
    DIGITAL_GOV(
        id = "DIGITAL_GOV",
        titleKh = "បច្ចេកវិទ្យា និងរដ្ឋាភិបាលឌីជីថល",
        shortTitleKh = "ឌីជីថល",
        subtitleKh = "រដ្ឋាភិបាលឌីជីថល 2022–2035 • Verify.gov.kh"
    ),
    ENGLISH(
        id = "ENGLISH",
        titleKh = "វេយ្យាករណ៍អង់គ្លេស (Grammar QCM)",
        shortTitleKh = "Grammar QCM",
        subtitleKh = "Tenses • Passive • Conditionals • Prepositions • Modals • Clauses"
    );

    companion object {
        const val CATEGORY_ALL = "ALL"
        const val CATEGORY_BOOKMARKS = "BOOKMARKS"
        const val CATEGORY_WRONG_REVIEW = "WRONG_REVIEW"

        fun fromIdOrNull(id: String): ExamCategory? =
            entries.firstOrNull { it.id == id }

        fun displayNameForId(categoryId: String): String = when (categoryId) {
            CATEGORY_ALL -> "វិញ្ញាសាចម្រុះគ្រប់មុខវិជ្ជា"
            CATEGORY_BOOKMARKS -> "សំណួរដែលបានចំណាំ"
            CATEGORY_WRONG_REVIEW -> "រំលឹកសំណួរធ្លាប់ឆ្លើយខុស"
            else -> HealthSpecialty.fromIdOrNull(categoryId)?.nameKh
                ?: CambodiaMinistry.fromIdOrNull(categoryId)?.nameKh
                ?: fromIdOrNull(categoryId)?.titleKh
                ?: "វិញ្ញាសាសាកល្បង"
        }

        fun shortNameForId(categoryId: String): String = when (categoryId) {
            CATEGORY_ALL -> "គ្រប់មុខវិជ្ជា"
            CATEGORY_BOOKMARKS -> "សំណួរចំណាំ"
            CATEGORY_WRONG_REVIEW -> "រំលឹកចម្លើយខុស"
            else -> HealthSpecialty.fromIdOrNull(categoryId)?.shortNameKh
                ?: CambodiaMinistry.fromIdOrNull(categoryId)?.shortNameKh
                ?: fromIdOrNull(categoryId)?.shortTitleKh
                ?: "ទូទៅ"
        }
    }
}

enum class ExamMode(val id: String, val labelKh: String) {
    TIMED_EXAM("TIMED_EXAM", "ប្រឡងដូចពិត (កំណត់ម៉ោង)"),
    PRACTICE("PRACTICE", "ហ្វឹកហាត់រៀន (ពន្យល់ភ្លាមៗ)");

    companion object {
        fun fromId(id: String): ExamMode =
            entries.firstOrNull { it.id == id } ?: PRACTICE
    }
}

enum class QuestionDifficulty(val labelKh: String) {
    EASY("កម្រិតមូលដ្ឋាន"),
    MEDIUM("កម្រិតមធ្យម"),
    HARD("កម្រិតប្រកួតប្រជែង")
}

data class ExamQuestion(
    val id: String,
    val category: ExamCategory,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val reference: String,
    val difficulty: QuestionDifficulty = QuestionDifficulty.MEDIUM,
    val ministry: CambodiaMinistry? = null,
    val healthSpecialty: HealthSpecialty? = null
) {
    val effectiveCategoryId: String
        get() = healthSpecialty?.id ?: ministry?.id ?: category.id

    val effectiveShortLabelKh: String
        get() = healthSpecialty?.shortNameKh ?: ministry?.shortNameKh ?: category.shortTitleKh
}

@Keep
@IgnoreExtraProperties
data class UserProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "",
    val targetPosition: String = "មន្ត្រីកិច្ចព្រមព្រៀងការងារ",
    val targetMinistryId: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class ExamAttempt(
    @DocumentId val id: String = "",
    val userId: String = "",
    val mode: String = ExamMode.TIMED_EXAM.id,
    val categoryId: String = ExamCategory.CATEGORY_ALL,
    val totalQuestions: Int = 0,
    val correctCount: Int = 0,
    val unansweredCount: Int = 0,
    val scorePercent: Int = 0,
    val durationSeconds: Int = 0,
    val passed: Boolean = false,
    val wrongQuestionIds: List<String> = emptyList(),
    @ServerTimestamp val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class BookmarkedQuestion(
    @DocumentId val id: String = "",
    val userId: String = "",
    val questionId: String = "",
    val categoryId: String = ExamCategory.GENERAL_KNOWLEDGE.id,
    val note: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

data class ExamConfig(
    val mode: ExamMode,
    val categoryId: String,
    val questionCount: Int,
    val timeLimitSeconds: Int
)

data class ActiveExamSession(
    val config: ExamConfig,
    val questions: List<ExamQuestion>,
    val currentIndex: Int = 0,
    val selectedAnswers: Map<String, Int> = emptyMap(),
    val remainingSeconds: Int = config.timeLimitSeconds,
    val elapsedSeconds: Int = 0
)

data class ExamResultSummary(
    val config: ExamConfig,
    val questions: List<ExamQuestion>,
    val selectedAnswers: Map<String, Int>,
    val correctCount: Int,
    val wrongCount: Int,
    val unansweredCount: Int,
    val scorePercent: Int,
    val durationSeconds: Int,
    val passed: Boolean,
    val savedToCloud: Boolean,
    val saveErrorMessage: String? = null
)

data class SubjectProgressStat(
    val category: ExamCategory,
    val attemptsCount: Int,
    val averageScore: Int?,
    val totalQuestionsInBank: Int
)

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}
