package com.example.data.questionbank

import com.example.data.model.CambodiaMinistry
import com.example.data.model.ExamCategory
import com.example.data.model.ExamQuestion
import com.example.data.model.QuestionDifficulty

internal object MinistryQuestionBankPart3 {

    val mohQuestionsExtra: List<ExamQuestion> = listOf(
        ExamQuestion(
            id = "q_moh_06",
            category = ExamCategory.GENERAL_KNOWLEDGE,
            ministry = CambodiaMinistry.MOH,
            question = "តើ «មូលនិធិសមធម៌សុខាភិបាល» (Health Equity Fund - HEF) បង្កើតឡើងដើម្បីគាំពារក្រុមគោលដៅណា?",
            options = listOf(
                "គ្រួសារក្រីក្រដែលមានប័ណ្ណសមធម៌ (IDPoor) ឱ្យទទួលបានសេវាព្យាបាលដោយឥតគិតថ្លៃនៅមូលដ្ឋានសុខាភិបាលសាធារណៈ",
                "តែអ្នកជំងឺបរទេសដែលមកទេសចរណ៍",
                "តែម្ចាស់ក្រុមហ៊ុនធំៗ",
                "សម្រាប់ទិញសម្ភារៈការិយាល័យ"
            ),
            correctIndex = 0,
            explanation = "មូលនិធិសមធម៌សុខាភិបាលជួយទូទាត់ថ្លៃសេវាព្យាបាល ការធ្វើដំណើរ និងអាហារសម្រាប់គ្រួសារក្រីក្រមានប័ណ្ណសមធម៌ ដើម្បីលុបបំបាត់ឧបសគ្គហិរញ្ញវត្ថុក្នុងការព្យាបាលជំងឺ។",
            reference = "ប្រព័ន្ធគាំពារសង្គមសុខាភិបាលកម្ពុជា",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_moh_07",
            category = ExamCategory.ADMINISTRATION,
            ministry = CambodiaMinistry.MOH,
            question = "តើប្រព័ន្ធបញ្ជូនអ្នកជំងឺ (Referral System) ក្នុងវិស័យសុខាភិបាលសាធារណៈ ដំណើរការតាមលំដាប់ណា?",
            options = listOf(
                "ពីមណ្ឌលសុខភាព (ថ្នាក់បឋម) ទៅមន្ទីរពេទ្យបង្អែកស្រុក/ខេត្ត និងទៅមន្ទីរពេទ្យជាតិក្នុងករណីឯកទេសធ្ងន់ធ្ងរ",
                "ពីមន្ទីរពេទ្យជាតិបញ្ជូនទៅផ្ទះអ្នកជំងឺវិញដោយមិនព្យាបាល",
                "ហាមមិនឱ្យមណ្ឌលសុខភាពបញ្ជូនអ្នកជំងឺធ្ងន់ទៅមន្ទីរពេទ្យបង្អែក",
                "អ្នកជំងឺត្រូវទិញថ្នាំតាមផ្សារដោយខ្លួនឯងជាមុន"
            ),
            correctIndex = 0,
            explanation = "ប្រព័ន្ធបញ្ជូនអ្នកជំងឺធានាថាអ្នកជំងឺទទួលបានការថែទាំសមស្របតាមកម្រិតធ្ងន់ធ្ងរនៃជំងឺ និងជួយកាត់បន្ថយការកកស្ទះនៅមន្ទីរពេទ្យថ្នាក់ជាតិ។",
            reference = "គោលការណ៍ណែនាំប្រព័ន្ធបញ្ជូនអ្នកជំងឺ MoH",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_moh_08",
            category = ExamCategory.GENERAL_KNOWLEDGE,
            ministry = CambodiaMinistry.MOH,
            question = "តើ «ជំងឺមិនឆ្លង» (NCDs) សំខាន់ៗដែលកំពុងកើនឡើង និងជាអាទិភាពការពាររបស់ក្រសួងសុខាភិបាល រួមមានជំងឺអ្វីខ្លះ?",
            options = listOf(
                "ជំងឺលើសសម្ពាធឈាម ទឹកនោមផ្អែម ជំងឺបេះដូង-សរសៃឈាម និងមហារីក",
                "ជំងឺគ្រុនចាញ់ និងគ្រុនឈាម",
                "ជំងឺរបេង និងជំងឺអាសន្នរោគ",
                "ជំងឺកញ្ជ្រឹល និងជំងឺអុតស្វាយ"
            ),
            correctIndex = 0,
            explanation = "ជំងឺមិនឆ្លង (Non-Communicable Diseases) ដូចជាលើសឈាម ទឹកនោមផ្អែម បេះដូង និងមហារីក ទាមទារការពិនិត្យតាមដានសុខភាពជាប្រចាំ និងការកែលម្អរបបអាហារ-ហាត់ប្រាណ។",
            reference = "ផែនការយុទ្ធសាស្ត្រជាតិបង្ការជំងឺមិនឆ្លង MoH",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_moh_09",
            category = ExamCategory.DIGITAL_GOV,
            ministry = CambodiaMinistry.MOH,
            question = "តើប្រព័ន្ធព័ត៌មានគ្រប់គ្រងសុខាភិបាល «HMIS» របស់ក្រសួងសុខាភិបាល មានតួនាទីសំខាន់អ្វី?",
            options = listOf(
                "ប្រមូល រាយការណ៍ និងវិភាគទិន្នន័យជំងឺ សេវាព្យាបាល វ៉ាក់សាំង និងធនធានសុខាភិបាលទូទាំងប្រទេស",
                "គ្រប់គ្រងពន្ធដារក្រុមហ៊ុន",
                "ចុះបញ្ជីដីធ្លីមន្ទីរពេទ្យ",
                "លក់ធានារ៉ាប់រងយានយន្ត"
            ),
            correctIndex = 0,
            explanation = "HMIS (Health Management Information System) ផ្តល់ទិន្នន័យត្រឹមត្រូវ និងទាន់ពេលសម្រាប់ការតាមដានស្ថានភាពជំងឺរាតត្បាត និងការសម្រេចចិត្តគោលនយោបាយសុខាភិបាល។",
            reference = "នាយកដ្ឋានផែនការ និងព័ត៌មានសុខាភិបាល",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_moh_10",
            category = ExamCategory.CIVIL_SERVICE_LAW,
            ministry = CambodiaMinistry.MOH,
            question = "តើការសុំ «ការយល់ព្រមដោយមានការពន្យល់ច្បាស់លាស់» (Informed Consent) មុនធ្វើអន្តរាគមន៍វេជ្ជសាស្ត្រ មានន័យដូចម្តេច?",
            options = listOf(
                "ពន្យល់អ្នកជំងឺ ឬគ្រួសារពីគុណប្រយោជន៍ ហានិភ័យ និងជម្រើសព្យាបាល ឱ្យពួកគាត់សម្រេចចិត្តដោយស្ម័គ្រចិត្ត",
                "ធ្វើការវះកាត់ដោយមិនប្រាប់អ្នកជំងឺជាមុន",
                "តម្រូវឱ្យអ្នកជំងឺចុះហត្ថលេខាដោយមិនអនុញ្ញាតឱ្យសួរសំណួរ",
                "អនុវត្តតែចំពោះអ្នកជំងឺបរទេស"
            ),
            correctIndex = 0,
            explanation = "Informed Consent ជាសិទ្ធិមូលដ្ឋានរបស់អ្នកជំងឺ និងជាគោលការណ៍ក្រមសីលធម៌វេជ្ជសាស្ត្រ ដើម្បីធានាតម្លាភាព និងការគោរពស្វ័យភាពរបស់អ្នកជំងឺ។",
            reference = "សិទ្ធិអ្នកជំងឺ និងក្រមសីលធម៌វេជ្ជសាស្ត្រ MoH",
            difficulty = QuestionDifficulty.HARD
        )
    )
}
