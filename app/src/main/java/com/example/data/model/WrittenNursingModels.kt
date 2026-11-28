package com.example.data.model

enum class NursingEssayTopic(
    val id: String,
    val titleKh: String,
    val shortTitleKh: String
) {
    FUNDAMENTALS(
        id = "WN_FUNDAMENTALS",
        titleKh = "មូលដ្ឋានគ្រឹះថែទាំ និងបច្ចេកទេសគិលានុបដ្ឋាក",
        shortTitleKh = "មូលដ្ឋានថែទាំ"
    ),
    MEDICAL_SURGICAL(
        id = "WN_MED_SURG",
        titleKh = "ថែទាំវេជ្ជសាស្ត្រ និងសល្យសាស្ត្រ",
        shortTitleKh = "វេជ្ជ-សល្យសាស្ត្រ"
    ),
    MATERNAL_PEDIATRIC(
        id = "WN_MAT_PED",
        titleKh = "ថែទាំមាតា ទារក និងកុមារ",
        shortTitleKh = "មាតា-កុមារ"
    ),
    EMERGENCY_IPC(
        id = "WN_EMERG_IPC",
        titleKh = "សង្គ្រោះបន្ទាន់ និងបង្ការការឆ្លងរោគ (IPC)",
        shortTitleKh = "សង្គ្រោះ & IPC"
    ),
    PHARMACOLOGY(
        id = "WN_PHARMA",
        titleKh = "ឱសថវិទ្យា និងសុវត្ថិភាពផ្តល់ថ្នាំ",
        shortTitleKh = "ឱសថវិទ្យា"
    ),
    ETHICS_ADMIN(
        id = "WN_ETHICS_ADMIN",
        titleKh = "ក្រមសីលធម៌ ច្បាប់ និងរដ្ឋបាលគិលានុបដ្ឋាក",
        shortTitleKh = "ក្រមសីលធម៌"
    );

    companion object {
        fun fromIdOrNull(id: String): NursingEssayTopic? =
            entries.firstOrNull { it.id == id }
    }
}

data class WrittenNursingQuestion(
    val id: String,
    val topic: NursingEssayTopic,
    val question: String,
    val modelAnswer: String,
    val keyPoints: List<String>,
    val reference: String,
    val difficulty: QuestionDifficulty = QuestionDifficulty.MEDIUM
)

data class WrittenEssayEvaluation(
    val questionId: String,
    val scoreOutOf10: Int,
    val strengthsKh: String,
    val missingPointsKh: String,
    val suggestionKh: String
)
