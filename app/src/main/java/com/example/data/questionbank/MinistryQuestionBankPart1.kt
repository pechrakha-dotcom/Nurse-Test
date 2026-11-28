package com.example.data.questionbank

import com.example.data.model.CambodiaMinistry
import com.example.data.model.ExamCategory
import com.example.data.model.ExamQuestion
import com.example.data.model.QuestionDifficulty

internal object MinistryQuestionBankPart1 {

    val mohQuestions: List<ExamQuestion> = listOf(
        ExamQuestion(
            id = "q_moh_01",
            category = ExamCategory.GENERAL_KNOWLEDGE,
            ministry = CambodiaMinistry.MOH,
            question = "តើ «មណ្ឌលសុខភាព» (Health Center) នៅថ្នាក់មូលដ្ឋានផ្តល់កញ្ចប់សេវាសុខាភិបាលកម្រិតណា?",
            options = listOf(
                "កញ្ចប់សកម្មភាពអប្បបរមា (MPA — Minimum Package of Activities)",
                "កញ្ចប់សកម្មភាពបំពេញបន្ថែម (CPA3)",
                "ការវះកាត់បេះដូងឯកទេសកម្រិតជាតិ",
                "តែការលក់ឱសថប៉ុណ្ណោះ"
            ),
            correctIndex = 0,
            explanation = "មណ្ឌលសុខភាពផ្តល់សេវាថែទាំសុខភាពបឋមតាមកញ្ចប់សកម្មភាពអប្បបរមា (MPA) ដូចជាពិគ្រោះជំងឺទូទៅ ថែទាំផ្ទៃពោះ សម្រាលកូន ការចាក់វ៉ាក់សាំង និងការអប់រំសុខភាព ចំណែកមន្ទីរពេទ្យបង្អែកផ្តល់កញ្ចប់ CPA។",
            reference = "ប្រព័ន្ធសេវាសុខាភិបាលសាធារណៈកម្ពុជា",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_moh_02",
            category = ExamCategory.GENERAL_KNOWLEDGE,
            ministry = CambodiaMinistry.MOH,
            question = "តើ «ការគ្របដណ្តប់សុខភាពជាសកល» (Universal Health Coverage - UHC) មានគោលដៅសំខាន់អ្វី?",
            options = listOf(
                "ធានាឱ្យប្រជាពលរដ្ឋគ្រប់រូបទទួលបានសេវាសុខាភិបាលមានគុណភាព ដោយមិនជួបការលំបាកផ្នែកហិរញ្ញវត្ថុ",
                "ផ្តល់សេវាសុខាភិបាលតែក្នុងរាជធានីភ្នំពេញ",
                "តម្រូវឱ្យអ្នកជំងឺបង់ថ្លៃសេវាខ្ពស់ទាំងអស់",
                "លុបបំបាត់មូលនិធិសមធម៌សុខាភិបាល"
            ),
            correctIndex = 0,
            explanation = "ផែនទីបង្ហាញផ្លូវឆ្ពោះទៅការគ្របដណ្តប់សុខភាពជាសកលនៅកម្ពុជា (២០២៤–២០៣៥) មានគោលដៅពង្រីកការគាំពារសុខភាពតាមរយៈ ប.ស.ស. និងមូលនិធិសមធម៌ ព្រមទាំងលើកកម្ពស់គុណភាពសេវា។",
            reference = "ផែនទីបង្ហាញផ្លូវ UHC កម្ពុជា ២០២៤–២០៣៥",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_moh_03",
            category = ExamCategory.CIVIL_SERVICE_LAW,
            ministry = CambodiaMinistry.MOH,
            question = "ក្នុងក្រមសីលធម៌វិជ្ជាជីវៈសុខាភិបាល តើមន្ត្រីសុខាភិបាលត្រូវប្រកាន់ខ្ជាប់គោលការណ៍អ្វីចំពោះព័ត៌មានជំងឺរបស់អ្នកជំងឺ?",
            options = listOf(
                "រក្សាការសម្ងាត់វេជ្ជសាស្ត្រ មិនត្រូវផ្សព្វផ្សាយ ឬបង្ហាញដល់អ្នកដទៃដោយគ្មានការយល់ព្រម ឬបញ្ញត្តិច្បាប់",
                "អាចបង្ហោះកំណត់ត្រាជំងឺលើបណ្តាញសង្គមដើម្បីកម្សាន្ត",
                "និយាយប្រាប់អ្នកជិតខាងរបស់អ្នកជំងឺដោយសេរី",
                "មិនចាំបាច់រក្សាទុកឯកសារអ្នកជំងឺ"
            ),
            correctIndex = 0,
            explanation = "ការសម្ងាត់វិជ្ជាជីវៈវេជ្ជសាស្ត្រជាសិទ្ធិមូលដ្ឋានរបស់អ្នកជំងឺ និងជាកាតព្វកិច្ចផ្លូវច្បាប់ និងក្រមសីលធម៌ដាច់ខាតរបស់បុគ្គលិកសុខាភិបាល។",
            reference = "ក្រមសីលធម៌វិជ្ជាជីវៈសុខាភិបាល",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_moh_04",
            category = ExamCategory.ADMINISTRATION,
            ministry = CambodiaMinistry.MOH,
            question = "តើការបង្ការ និងគ្រប់គ្រងការឆ្លងរោគ (IPC) ដ៏មានប្រសិទ្ធភាព និងជាមូលដ្ឋានបំផុតនៅតាមមូលដ្ឋានសុខាភិបាលគឺជាអ្វី?",
            options = listOf(
                "អនាម័យដៃត្រឹមត្រូវ (លាងដៃតាមពេលវេលាទាំង ៥) និងការប្រើប្រាស់ឧបករណ៍ការពារសមស្រប",
                "ការបិទទ្វារមន្ទីរពេទ្យ",
                "ការប្រើថ្នាំផ្សះសម្រាប់គ្រប់ករណីដោយគ្មានវេជ្ជបញ្ជា",
                "ការរក្សាទុកសំរាមវេជ្ជសាស្ត្រលាយឡំជាមួយសំរាមធម្មតា"
            ),
            correctIndex = 0,
            explanation = "អនាម័យដៃត្រឹមត្រូវតាមស្តង់ដារ WHO (5 Moments for Hand Hygiene) និងការញែកសំណល់វេជ្ជសាស្ត្រត្រឹមត្រូវ ជាវិធានការគន្លឹះក្នុងការទប់ស្កាត់ការឆ្លងរោគក្នុងមន្ទីរពេទ្យ។",
            reference = "គោលការណ៍ណែនាំ IPC ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_moh_05",
            category = ExamCategory.GENERAL_KNOWLEDGE,
            ministry = CambodiaMinistry.MOH,
            question = "តើវិធានការគន្លឹះក្នុងវិស័យសុខាភិបាលរបស់រាជរដ្ឋាភិបាលនីតិកាលទី៧ ផ្តោតអាទិភាពដំបូងលើការពង្រឹងមូលដ្ឋានណា?",
            options = listOf(
                "ពង្រឹងសមត្ថភាពផ្តល់សេវាសុខភាពបឋមនៅតាមមណ្ឌលសុខភាព និងមន្ទីរពេទ្យបង្អែកស្រុក",
                "សាងសង់តែមន្ទីរពេទ្យឯកជន",
                "កាត់បន្ថយបុគ្គលិកនៅតាមជនបទ",
                "ផ្អាកកម្មវិធីចាក់វ៉ាក់សាំងកុមារ"
            ),
            correctIndex = 0,
            explanation = "វិធានការគន្លឹះវិស័យសុខាភិបាលផ្តោតលើការពង្រឹងមណ្ឌលសុខភាព (បម្រើសេវា ២៤ ម៉ោង) និងមន្ទីរពេទ្យបង្អែក ទាំងបុគ្គលិក ឱសថ បរិក្ខារពេទ្យ និងក្រមសីលធម៌វិជ្ជាជីវៈ។",
            reference = "វិធានការគន្លឹះវិស័យសុខាភិបាល នីតិកាលទី៧",
            difficulty = QuestionDifficulty.MEDIUM
        )
    )
}
