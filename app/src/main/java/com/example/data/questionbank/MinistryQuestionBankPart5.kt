package com.example.data.questionbank

import com.example.data.model.CambodiaMinistry
import com.example.data.model.ExamCategory
import com.example.data.model.ExamQuestion
import com.example.data.model.QuestionDifficulty

internal object MinistryQuestionBankPart5 {

    val mohQuestionsExtra2: List<ExamQuestion> = listOf(
        ExamQuestion(
            id = "q_moh_11",
            category = ExamCategory.GENERAL_KNOWLEDGE,
            ministry = CambodiaMinistry.MOH,
            question = "តាមស្តង់ដារថែទាំសុខភាពមាតា តើស្ត្រីមានផ្ទៃពោះគួរទៅពិនិត្យផ្ទៃពោះ (ANC) នៅមូលដ្ឋានសុខាភិបាលយ៉ាងតិចប៉ុន្មានដង?",
            options = listOf("១ ដង", "២ ដង", "យ៉ាងតិច ៤ ដង ឡើងទៅ", "មិនចាំបាច់ពិនិត្យទេ"),
            correctIndex = 2,
            explanation = "ការពិនិត្យផ្ទៃពោះយ៉ាងតិច ៤ ដងឡើងទៅ (និងតាមការណែនាំគ្រូពេទ្យ) ជួយរកឃើញសញ្ញាគ្រោះថ្នាក់ទាន់ពេល ផ្តល់ជាតិដែក-វ៉ាក់សាំង និងធានាសុវត្ថិភាពម្តាយ និងទារក។",
            reference = "គោលការណ៍ណែនាំសុខភាពមាតា និងទារក MoH",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_moh_12",
            category = ExamCategory.GENERAL_KNOWLEDGE,
            ministry = CambodiaMinistry.MOH,
            question = "តើ «កម្មវិធីជាតិផ្តល់ថ្នាំបង្ការ» (EPI) ផ្តល់វ៉ាក់សាំងការពារជំងឺសំខាន់ៗដល់ទារក និងកុមារនៅកម្ពុជាដោយគិតថ្លៃដែរឬទេ?",
            options = listOf(
                "ផ្តល់ជូនដោយឥតគិតថ្លៃនៅតាមមណ្ឌលសុខភាព និងមន្ទីរពេទ្យសាធារណៈទូទាំងប្រទេស",
                "តម្រូវឱ្យបង់ថ្លៃខ្ពស់គ្រប់ករណី",
                "ផ្តល់តែនៅក្នុងខេត្តចំនួន ៣ ប៉ុណ្ណោះ",
                "ចាក់តែសម្រាប់មនុស្សចាស់"
            ),
            correctIndex = 0,
            explanation = "កម្មវិធីជាតិផ្តល់ថ្នាំបង្ការផ្តល់វ៉ាក់សាំងការពារជំងឺធ្ងន់ធ្ងរ (ដូចជារបេង រលាកថ្លើម B កញ្ជ្រឹល ស្អូច ក្អកមាន់ តេតាណូស ស្វិតដៃជើង) ដោយឥតគិតថ្លៃដល់កុមារគ្រប់រូប។",
            reference = "កម្មវិធីជាតិផ្តល់ថ្នាំបង្ការ (NIP) MoH",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_moh_13",
            category = ExamCategory.ADMINISTRATION,
            ministry = CambodiaMinistry.MOH,
            question = "តើ «ការប្រើប្រាស់ឱសថដោយសមហេតុផល» (Rational Drug Use) ជាពិសេសចំពោះថ្នាំផ្សះ (Antibiotics) មានន័យដូចម្តេច?",
            options = listOf(
                "ប្រើឱសថត្រឹមត្រូវតាមវេជ្ជបញ្ជា កម្រិតដូស និងរយៈពេលគ្រប់គ្រាន់ ដើម្បីទប់ស្កាត់ភាពស៊ាំឱសថ (AMR)",
                "ទិញថ្នាំផ្សះលេបរាល់ពេលផ្តាសាយធម្មតា",
                "ឈប់លេបថ្នាំផ្សះភ្លាមពេលធូរស្បើយបន្តិច",
                "ចែកថ្នាំដែលនៅសល់ឱ្យអ្នកដទៃលេបបន្ត"
            ),
            correctIndex = 0,
            explanation = "ការប្រើថ្នាំផ្សះមិនត្រឹមត្រូវបង្កឱ្យបាក់តេរីស៊ាំនឹងថ្នាំ (Antimicrobial Resistance) ដែលជាការគំរាមកំហែងធ្ងន់ធ្ងរដល់សុខភាពសាធារណៈសកល។",
            reference = "គោលនយោបាយឱសថជាតិ ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_moh_14",
            category = ExamCategory.DIGITAL_GOV,
            ministry = CambodiaMinistry.MOH,
            question = "តើប្រព័ន្ធតាមដាន និងព្រមានជាមុន «CamEWARN» និងលេខទូរស័ព្ទទាន់ហេតុការណ៍ ១១៥ ប្រើសម្រាប់គោលបំណងអ្វី?",
            options = listOf(
                "រាយការណ៍ តាមដាន និងឆ្លើយតបបន្ទាន់ចំពោះជំងឺឆ្លងរាតត្បាត និងព្រឹត្តិការណ៍សុខភាពសាធារណៈបន្ទាន់",
                "ទទួលពាក្យស្នើសុំធ្វើលិខិតឆ្លងដែន",
                "កក់សំបុត្ររថយន្តក្រុង",
                "រាយការណ៍តម្លៃកសិផល"
            ),
            correctIndex = 0,
            explanation = "នាយកដ្ឋានប្រយុទ្ធនឹងជំងឺឆ្លង (CDC) ប្រើ CamEWARN និងខ្សែទូរស័ព្ទឥតគិតថ្លៃ ១១៥ ដើម្បីរកឃើញ និងទប់ស្កាត់ការផ្ទុះជំងឺឆ្លងទាន់ពេលវេលា។",
            reference = "នាយកដ្ឋានប្រយុទ្ធនឹងជំងឺឆ្លង (CDC) MoH",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_moh_15",
            category = ExamCategory.ADMINISTRATION,
            ministry = CambodiaMinistry.MOH,
            question = "នៅតាមមន្ទីរពេទ្យ និងមណ្ឌលសុខភាព តើ «ការគ្រប់គ្រងសំណល់វេជ្ជសាស្ត្រ» ដូចជាម្ជុលសឺរ៉ាំង ត្រូវញែកដាក់ក្នុងធុងប្រភេទណា?",
            options = listOf(
                "ប្រអប់សុវត្ថិភាពរឹងមាំការពារការមុត (Safety Box / Sharp Container) ដាច់ដោយឡែកពីសំរាមធម្មតា",
                "ដាក់ចូលថង់សំរាមធម្មតាលាយជាមួយសំណល់ផ្ទះបាយ",
                "បោះចោលតាមប្រឡាយទឹក",
                "លាងសម្អាតយកមកប្រើឡើងវិញ"
            ),
            correctIndex = 0,
            explanation = "សំណល់មុតស្រួច (Sharps) ត្រូវដាក់ក្នុងប្រអប់សុវត្ថិភាពជាក់លាក់ និងដុតកម្ទេចតាមបច្ចេកទេស ដើម្បីការពារការមុតឆ្លងជំងឺរលាកថ្លើម ឬអេដស៍ដល់បុគ្គលិកពេទ្យ និងសហគមន៍។",
            reference = "គោលការណ៍ណែនាំគ្រប់គ្រងសំណល់វេជ្ជសាស្ត្រ MoH",
            difficulty = QuestionDifficulty.EASY
        )
    )
}
