package com.example.data.questionbank

import com.example.data.model.CambodiaMinistry
import com.example.data.model.ExamCategory
import com.example.data.model.ExamQuestion
import com.example.data.model.QuestionDifficulty

internal object MinistryQuestionBankPart10 {

    val mohQuestionsExtra3: List<ExamQuestion> = listOf(
        ExamQuestion(
            id = "q_moh_16",
            category = ExamCategory.ADMINISTRATION,
            ministry = CambodiaMinistry.MOH,
            question = "ក្នុងរចនាសម្ព័ន្ធសុខាភិបាលកម្ពុជា តើ «ស្រុកប្រតិបត្តិ» (Operational District - OD) មានតួនាទីសំខាន់អ្វី?",
            options = listOf(
                "គ្រប់គ្រង និងសម្របសម្រួលប្រព័ន្ធបញ្ជូនអ្នកជំងឺរវាងមណ្ឌលសុខភាព និងមន្ទីរពេទ្យបង្អែកក្នុងដែនសមត្ថកិច្ច",
                "ចេញប័ណ្ណបើកបរយានយន្ត",
                "កំណត់អត្រាពន្ធគយ",
                "គ្រប់គ្រងសាលាបឋមសិក្សា"
            ),
            correctIndex = 0,
            explanation = "ស្រុកប្រតិបត្តិ (OD) ជាអង្គភាពគ្រប់គ្រងសុខាភិបាលមូលដ្ឋាន ដែលភ្ជាប់សេវា MPA នៅមណ្ឌលសុខភាព ជាមួយសេវា CPA នៅមន្ទីរពេទ្យបង្អែក។",
            reference = "ផែនការយុទ្ធសាស្ត្រសុខាភិបាល (HSP4) MoH",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_moh_17",
            category = ExamCategory.ADMINISTRATION,
            ministry = CambodiaMinistry.MOH,
            question = "តើ «កញ្ចប់សកម្មភាពអប្បបរមា» (MPA) ត្រូវបានផ្តល់ជូននៅមូលដ្ឋានសុខាភិបាលកម្រិតណា?",
            options = listOf(
                "មន្ទីរពេទ្យជាតិ",
                "មណ្ឌលសុខភាព (Health Center) និងប៉ុស្តិ៍សុខភាព",
                "ក្រសួងសេដ្ឋកិច្ច",
                "ឱសថស្ថានឯកជន"
            ),
            correctIndex = 1,
            explanation = "មណ្ឌលសុខភាពផ្តល់កញ្ចប់សកម្មភាពអប្បបរមា (MPA) ដូចជាពិនិត្យផ្ទៃពោះ សម្រាលធម្មតា ចាក់វ៉ាក់សាំង និងពិគ្រោះជំងឺក្រៅ រីឯមន្ទីរពេទ្យបង្អែកផ្តល់កញ្ចប់សកម្មភាពបំពេញបន្ថែម (CPA)។",
            reference = "គោលការណ៍ណែនាំ MPA និង CPA MoH",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_moh_18",
            category = ExamCategory.GENERAL_KNOWLEDGE,
            ministry = CambodiaMinistry.MOH,
            question = "តើ «ការគ្របដណ្តប់សុខភាពជាសកល» (Universal Health Coverage - UHC) មានគោលដៅចម្បងអ្វី?",
            options = listOf(
                "ធានាឱ្យពលរដ្ឋគ្រប់រូបទទួលបានសេវាសុខាភិបាលចាំបាច់មានគុណភាព ដោយមិនជួបវិបត្តិហិរញ្ញវត្ថុធ្ងន់ធ្ងរ",
                "ផ្តល់សេវាពេទ្យតែដល់អ្នករស់នៅទីក្រុង",
                "ដំឡើងថ្លៃសេវាព្យាបាលឱ្យខ្ពស់បំផុត",
                "លុបចោលប័ណ្ណ ប.ស.ស. និងប័ណ្ណសមធម៌"
            ),
            correctIndex = 0,
            explanation = "ផែនទីបង្ហាញផ្លូវឆ្ពោះទៅ UHC (២០២៤–២០៣៥) ពង្រីកការគាំពារសុខភាពសង្គមតាមរយៈ ប.ស.ស. និងមូលនិធិសមធម៌សុខាភិបាល។",
            reference = "ផែនទីបង្ហាញផ្លូវឆ្ពោះទៅ UHC កម្ពុជា",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_moh_19",
            category = ExamCategory.GENERAL_KNOWLEDGE,
            ministry = CambodiaMinistry.MOH,
            question = "តើ «ជំងឺមិនឆ្លង» (Non-Communicable Diseases - NCDs) សំខាន់ៗដែលកំពុងកើនឡើងខ្លាំងនៅកម្ពុជារួមមានអ្វីខ្លះ?",
            options = listOf(
                "ជំងឺលើសសម្ពាធឈាម ជំងឺទឹកនោមផ្អែម ជំងឺបេះដូង-សរសៃឈាម និងជំងឺមហារីក",
                "គ្រុនចាញ់ និងគ្រុនឈាម",
                "កញ្ជ្រឹល និងស្អូច",
                "ជំងឺផ្តាសាយធម្មតា"
            ),
            correctIndex = 0,
            explanation = "ក្រសួងសុខាភិបាលកំពុងពង្រីកសេវាពិនិត្យស្វែងរក និងព្យាបាលជំងឺលើសឈាម និងទឹកនោមផ្អែម (WHO PEN) ដល់កម្រិតមណ្ឌលសុខភាព។",
            reference = "ផែនការយុទ្ធសាស្ត្រជាតិប្រយុទ្ធនឹងជំងឺមិនឆ្លង MoH",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_moh_20",
            category = ExamCategory.GENERAL_KNOWLEDGE,
            ministry = CambodiaMinistry.MOH,
            question = "តើវិធានការ «បង្ការ និងគ្រប់គ្រងការចម្លងរោគ» (IPC) ដ៏សាមញ្ញ និងមានប្រសិទ្ធភាពបំផុតសម្រាប់បុគ្គលិកសុខាភិបាលគឺអ្វី?",
            options = listOf(
                "ការលាងសម្អាតដៃឱ្យបានត្រឹមត្រូវតាមពេលវេលាសំខាន់ទាំង ៥ (WHO 5 Moments for Hand Hygiene)",
                "ប្រើស្រោមដៃតែមួយគូពេញមួយថ្ងៃសម្រាប់អ្នកជំងឺគ្រប់គ្នា",
                "មិនបាច់សម្លាប់មេរោគឧបករណ៍ពេទ្យ",
                "បិទបង្អួចបន្ទប់អ្នកជំងឺកុំឱ្យមានខ្យល់ចេញចូល"
            ),
            correctIndex = 0,
            explanation = "អនាម័យដៃ (សាប៊ូ ឬអាល់កុលជែល) មុន និងក្រោយប៉ះពាល់អ្នកជំងឺ កាត់បន្ថយការចម្លងរោគនៅមន្ទីរពេទ្យបានយ៉ាងមានប្រសិទ្ធភាព។",
            reference = "គោលការណ៍ណែនាំជាតិ IPC ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_moh_21",
            category = ExamCategory.GENERAL_KNOWLEDGE,
            ministry = CambodiaMinistry.MOH,
            question = "តើអង្គការសុខភាពពិភពលោក និងក្រសួងសុខាភិបាលណែនាំឱ្យបំបៅដោះកូនដោយ «ទឹកដោះម្តាយសុទ្ធ» រយៈពេលប៉ុន្មានខែដំបូង?",
            options = listOf("១ ខែដំបូង", "៣ ខែដំបូង", "៦ ខែដំបូង", "១២ ខែដោយមិនបាច់ឱ្យអាហារបន្ថែម"),
            correctIndex = 2,
            explanation = "ការបំបៅទឹកដោះម្តាយសុទ្ធរយៈពេល ៦ ខែដំបូង (ដោយមិនបាច់ឱ្យទឹក ឬអាហារផ្សេង) ផ្តល់សារធាតុចិញ្ចឹម និងអង់ទីករការពារជំងឺល្អបំផុតដល់ទារក។",
            reference = "គោលនយោបាយអាហារូបត្ថម្ភទារក និងកុមារតូច MoH",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_moh_22",
            category = ExamCategory.CIVIL_SERVICE_LAW,
            ministry = CambodiaMinistry.MOH,
            question = "តើ «ក្រមសីលធម៌វិជ្ជាជីវៈសុខាភិបាល» តម្រូវឱ្យបុគ្គលិកពេទ្យអនុវត្តគោលការណ៍ណាមួយចំពោះព័ត៌មានអ្នកជំងឺ?",
            options = listOf(
                "រក្សាការសម្ងាត់វេជ្ជសាស្ត្រ និងគោរពសិទ្ធិ-សេចក្តីថ្លៃថ្នូររបស់អ្នកជំងឺដោយគ្មានការរើសអើង",
                "បង្ហោះរូបភាព និងប្រវត្តិជំងឺអ្នកជំងឺលើបណ្តាញសង្គម",
                "បដិសេធមិនជួយសង្គ្រោះករណីបន្ទាន់",
                "ចែករំលែកកំណត់ត្រាវេជ្ជសាស្ត្រដល់អ្នកដទៃដោយគ្មានការអនុញ្ញាត"
            ),
            correctIndex = 0,
            explanation = "ការរក្សាការសម្ងាត់វិជ្ជាជីវៈ និងការផ្តល់សេវាដោយមិនរើសអើង ជាកាតព្វកិច្ចច្បាប់ និងក្រមសីលធម៌ដ៏ខ្ពង់ខ្ពស់របស់គ្រូពេទ្យ និងគិលានុបដ្ឋាក។",
            reference = "ច្បាប់ស្តីពីការគ្រប់គ្រងអ្នកប្រកបវិជ្ជាជីវៈវិស័យសុខាភិបាល",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_moh_23",
            category = ExamCategory.ADMINISTRATION,
            ministry = CambodiaMinistry.MOH,
            question = "តើ «ប្រព័ន្ធព័ត៌មានសុខាភិបាល» (HMIS) នៅតាមមណ្ឌលសុខភាព និងមន្ទីរពេទ្យប្រើសម្រាប់កិច្ចការអ្វី?",
            options = listOf(
                "កត់ត្រា និងរាយការណ៍ទិន្នន័យសេវាព្យាបាល ជំងឺ សម្រាលកូន និងវ៉ាក់សាំង ដើម្បីតាមដានគុណភាព និងរៀបចំផែនការសុខាភិបាល",
                "គណនាពន្ធដារសហគ្រាស",
                "ចុះបញ្ជីរថយន្ត",
                "លក់ធានារ៉ាប់រងផ្ទះសម្បែង"
            ),
            correctIndex = 0,
            explanation = "HMIS ផ្តល់ទិន្នន័យសុខាភិបាលត្រឹមត្រូវទាន់ពេលសម្រាប់ការគ្រប់គ្រងឱសថ ធនធានមនុស្ស និងការឆ្លើយតបបញ្ហាសុខភាពសាធារណៈ។",
            reference = "នាយកដ្ឋានផែនការ និងព័ត៌មានសុខាភិបាល MoH",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_moh_24",
            category = ExamCategory.GENERAL_KNOWLEDGE,
            ministry = CambodiaMinistry.MOH,
            question = "តើជំងឺ «គ្រុនឈាម» (Dengue Fever) ត្រូវបានចម្លងពីមនុស្សម្នាក់ទៅមនុស្សម្នាក់ទៀតតាមរយៈភ្នាក់ងារណា?",
            options = listOf(
                "មូសខ្លាញី (Aedes aegypti) ដែលច្រើនខាំនៅពេលថ្ងៃ",
                "ទឹកភ្លៀងធ្លាក់",
                "ការនិយាយសន្ទនាគ្នា",
                "ការប៉ះពាល់សៀវភៅ"
            ),
            correctIndex = 0,
            explanation = "ការកម្ចាត់ដង្កូវទឹកក្នុងពាង ផើងផ្កា សំបកកង់ចាស់ និងការគេងក្នុងមុង ជាវិធានការបង្ការជំងឺគ្រុនឈាមដ៏មានប្រសិទ្ធភាពបំផុត។",
            reference = "មជ្ឈមណ្ឌលជាតិប្រយុទ្ធនឹងជំងឺគ្រុនចាញ់ (CNM) MoH",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_moh_25",
            category = ExamCategory.ADMINISTRATION,
            ministry = CambodiaMinistry.MOH,
            question = "ក្នុងការគ្រប់គ្រងឃ្លាំងឱសថ តើគោលការណ៍ «FEFO» (First Expired, First Out) មានន័យដូចម្តេច?",
            options = listOf(
                "បញ្ចេញឱសថដែលជិតផុតកំណត់ប្រើប្រាស់មុនគេ ដើម្បីកុំឱ្យឱសថខូច ឬហួសសុពលភាព",
                "បញ្ចេញឱសថដែលទើបទិញចូលថ្មីមុនគេ",
                "ទុកឱសថហួសសុពលភាពឱ្យអ្នកជំងឺប្រើ",
                "រក្សាទុកវ៉ាក់សាំងនៅក្រោមពន្លឺថ្ងៃ"
            ),
            correctIndex = 0,
            explanation = "គោលការណ៍ FEFO ជួយការពារការខ្ជះខ្ជាយឱសថ និងធានាសុវត្ថិភាពអ្នកជំងឺឱ្យប្រើតែឱសថមានគុណភាព និងមិនហួសកាលបរិច្ឆេទ។",
            reference = "សៀវភៅណែនាំគ្រប់គ្រងឱសថ និងសម្ភារៈបរិក្ខារពេទ្យ MoH",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_moh_26",
            category = ExamCategory.GENERAL_KNOWLEDGE,
            ministry = CambodiaMinistry.MOH,
            question = "តើ «ប្រព័ន្ធត្រជាក់» (Cold Chain) នៅមណ្ឌលសុខភាពមានតួនាទីសំខាន់បំផុតសម្រាប់រក្សាទុកអ្វី?",
            options = listOf(
                "វ៉ាក់សាំង (ចន្លោះសីតុណ្ហភាព +២°C ដល់ +៨°C) ដើម្បីរក្សាប្រសិទ្ធភាពការពារជំងឺ",
                "សៀវភៅរដ្ឋបាល",
                "សម្ភារៈការិយាល័យ",
                "ភេសជ្ជៈផ្ទាល់ខ្លួនរបស់បុគ្គលិក"
            ),
            correctIndex = 0,
            explanation = "វ៉ាក់សាំងភាគច្រើនងាយខូចប្រសិទ្ធភាពប្រសិនបើក្តៅពេក ឬកក ដូច្នេះត្រូវត្រួតពិនិត្យសីតុណ្ហភាពទូទឹកកកវ៉ាក់សាំង ២ ដងក្នុងមួយថ្ងៃជាប្រចាំ។",
            reference = "កម្មវិធីជាតិផ្តល់ថ្នាំបង្ការ (NIP) MoH",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_moh_27",
            category = ExamCategory.GENERAL_KNOWLEDGE,
            ministry = CambodiaMinistry.MOH,
            question = "តើវិធីសាស្ត្រព្យាបាល «DOTS» (Directly Observed Treatment, Short-course) ត្រូវបានប្រើប្រាស់ជាស្តង់ដាសម្រាប់ជំងឺអ្វី?",
            options = listOf("ជំងឺរបេង (Tuberculosis - TB)", "ជំងឺគ្រុនផ្តាសាយ", "ជំងឺរលាកស្បែក", "ជំងឺឈឺធ្មេញ"),
            correctIndex = 0,
            explanation = "ការព្យាបាលជំងឺរបេងតាមយុទ្ធសាស្ត្រ DOTS ផ្តល់ឱសថដោយឥតគិតថ្លៃ និងមានការតាមដានការលេបថ្នាំទៀងទាត់ ដើម្បីព្យាបាលជាសះស្បើយ និងការពាររបេងស៊ាំថ្នាំ។",
            reference = "មជ្ឈមណ្ឌលជាតិកម្ចាត់រោគរបេង និងហង់សិន (CENAT)",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_moh_28",
            category = ExamCategory.ADMINISTRATION,
            ministry = CambodiaMinistry.MOH,
            question = "តើ «មូលនិធិសមធម៌សុខាភិបាល» (Health Equity Fund - HEF) ផ្តល់អត្ថប្រយោជន៍ដល់ក្រុមពលរដ្ឋណា?",
            options = listOf(
                "គ្រួសារក្រីក្រដែលមានប័ណ្ណសមធម៌ និងក្រុមងាយរងគ្រោះ ឱ្យទទួលសេវាព្យាបាលនៅមន្ទីរពេទ្យសាធារណៈដោយឥតគិតថ្លៃ",
                "តែម្ចាស់ក្រុមហ៊ុនធំៗ",
                "តែភ្ញៀវទេសចរបរទេស",
                "ប្រើសម្រាប់ទិញរថយន្ត"
            ),
            correctIndex = 0,
            explanation = "HEF ជាយន្តការគាំពារសង្គមសុខាភិបាលដ៏សំខាន់ ដែលជួយកាត់បន្ថយចំណាយហោប៉ៅរបស់គ្រួសារក្រីក្រពេលឈឺថ្កាត់។",
            reference = "ប្រព័ន្ធគាំពារសង្គមសុខាភិបាលកម្ពុជា",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_moh_29",
            category = ExamCategory.CIVIL_SERVICE_LAW,
            ministry = CambodiaMinistry.MOH,
            question = "តើ «គណៈវិជ្ជាជីវៈសុខាភិបាលទាំង ៥» នៅកម្ពុជារួមមានអ្វីខ្លះ?",
            options = listOf(
                "គណៈគ្រូពេទ្យ គណៈទន្តពេទ្យ គណៈឱសថការី គណៈឆ្មប និងគណៈគិលានុបដ្ឋាក",
                "គណៈមេធាវី និងគណៈស្ថាបត្យករ",
                "គណៈវិស្វករ និងគណៈគណនេយ្យករ",
                "សមាគមទេសចរណ៍ និងសមាគមដឹកជញ្ជូន"
            ),
            correctIndex = 0,
            explanation = "អ្នកប្រកបវិជ្ជាជីវៈសុខាភិបាលទាំង ៥ ផ្នែកត្រូវចុះបញ្ជិកា និងមានអាជ្ញាប័ណ្ណប្រកបវិជ្ជាជីវៈមានសុពលភាពពីគណៈវិជ្ជាជីវៈសាមី។",
            reference = "ច្បាប់ស្តីពីការគ្រប់គ្រងអ្នកប្រកបវិជ្ជាជីវៈវិស័យសុខាភិបាល",
            difficulty = QuestionDifficulty.HARD
        ),
        ExamQuestion(
            id = "q_moh_30",
            category = ExamCategory.GENERAL_KNOWLEDGE,
            ministry = CambodiaMinistry.MOH,
            question = "តើវិធានការដំបូងសំខាន់បំផុតដើម្បីការពារការបាត់បង់ជាតិទឹកធ្ងន់ធ្ងរចំពោះកុមារដែលមានជំងឺរាកគឺអ្វី?",
            options = listOf(
                "ឱ្យផឹកទឹកអំបិលរំលាយ (ORS / អូរ៉ាលីត) និងស័ង្កសី ព្រមទាំងបន្តបំបៅដោះម្តាយ ឬអាហារតាមការណែនាំពេទ្យ",
                "ហាមកុមារមិនឱ្យផឹកទឹកគ្រប់ប្រភេទ",
                "ឱ្យផឹកភេសជ្ជៈមានជាតិហ្គាសផ្អែមខ្លាំង",
                "ទុកចោលមិនបាច់ទៅជួបពេទ្យទេទោះក្អួតខ្លាំង"
            ),
            correctIndex = 0,
            explanation = "ORS និងគ្រាប់ស័ង្កសី (Zinc) ជួយបំពេញជាតិទឹក-អំបិលរ៉ែឡើងវិញ និងកាត់បន្ថយភាពធ្ងន់ធ្ងរ និងរយៈពេលនៃជំងឺរាកលើកុមារ។",
            reference = "គោលការណ៍ណែនាំគ្រប់គ្រងជំងឺកុមារ (IMCI) MoH",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_moh_31",
            category = ExamCategory.ADMINISTRATION,
            ministry = CambodiaMinistry.MOH,
            question = "តើ «ការវាយតម្លៃគុណភាពសេវាសុខាភិបាល» (NQEPM) របស់ក្រសួងសុខាភិបាល មានគោលបំណងអ្វី?",
            options = listOf(
                "វាស់វែង និងលើកកម្ពស់គុណភាពព្យាបាល សុវត្ថិភាពអ្នកជំងឺ អនាម័យ និងអាកប្បកិរិយាបម្រើសេវានៅមន្ទីរពេទ្យ-មណ្ឌលសុខភាព",
                "ដាក់ពិន័យអ្នកជំងឺ",
                "បិទមណ្ឌលសុខភាពជនបទ",
                "កាត់បន្ថយចំនួនគ្រូពេទ្យ"
            ),
            correctIndex = 0,
            explanation = "ប្រព័ន្ធ NQEPM លើកទឹកចិត្តមូលដ្ឋានសុខាភិបាលកែលម្អគុណភាពសេវាជាបន្តបន្ទាប់ ផ្អែកលើស្តង់ដាវាយតម្លៃច្បាស់លាស់។",
            reference = "នាយកដ្ឋានមន្ទីរពេទ្យ MoH",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_moh_32",
            category = ExamCategory.GENERAL_KNOWLEDGE,
            ministry = CambodiaMinistry.MOH,
            question = "តើគោលការណ៍ «សុខភាពតែមួយ» (One Health) ផ្តោតលើការតភ្ជាប់រវាងវិស័យសំខាន់ៗណាខ្លះ?",
            options = listOf(
                "សុខភាពមនុស្ស សុខភាពសត្វ និងសុខភាពបរិស្ថាន ដើម្បីទប់ស្កាត់ជំងឺឆ្លងពីសត្វមកមនុស្ស (Zoonoses)",
                "តែសុខភាពកីឡាករ",
                "តែការកសាងផ្លូវថ្នល់",
                "តែការនាំចេញសម្លៀកបំពាក់"
            ),
            correctIndex = 0,
            explanation = "ជំងឺឆ្លងថ្មីៗជាច្រើន (ដូចជាផ្តាសាយបក្សី ជំងឺឆ្កួតជ្រូក) ឆ្លងពីសត្វមកមនុស្ស ដូច្នេះវិស័យសុខាភិបាល កសិកម្ម និងបរិស្ថានត្រូវសហការគ្នាជិតស្និទ្ធ។",
            reference = "ក្របខ័ណ្ឌសុខភាពតែមួយ (One Health) កម្ពុជា",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_moh_33",
            category = ExamCategory.ADMINISTRATION,
            ministry = CambodiaMinistry.MOH,
            question = "តើ «ប្រព័ន្ធបញ្ជូនអ្នកជំងឺ» (Referral System) ពីមណ្ឌលសុខភាពទៅមន្ទីរពេទ្យបង្អែក ត្រូវមានធាតុផ្សំសំខាន់អ្វី?",
            options = listOf(
                "លិខិតបញ្ជូនមានព័ត៌មានវេជ្ជសាស្ត្រច្បាស់លាស់ ការទាក់ទងជាមុន និងមធ្យោបាយដឹកជញ្ជូនសង្គ្រោះបន្ទាន់ទាន់ពេល",
                "ឱ្យអ្នកជំងឺដើរទៅខ្លួនឯងដោយគ្មានឯកសារ",
                "រង់ចាំដល់សប្តាហ៍ក្រោយសឹមបញ្ជូនករណីបន្ទាន់",
                "មិនបាច់កត់ត្រាការព្យាបាលដំបូងទេ"
            ),
            correctIndex = 0,
            explanation = "ប្រព័ន្ធបញ្ជូនរហ័ស និងមានព័ត៌មានគ្រប់គ្រាន់ជួយសង្គ្រោះជីវិតអ្នកជំងឺធ្ងន់ធ្ងរ និងមាតាមានបញ្ហាសម្រាលបន្ទាន់បានទាន់ពេលវេលា។",
            reference = "គោលការណ៍ណែនាំប្រព័ន្ធបញ្ជូនអ្នកជំងឺ MoH",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_moh_34",
            category = ExamCategory.GENERAL_KNOWLEDGE,
            ministry = CambodiaMinistry.MOH,
            question = "តើ «ការពិនិត្យសុខភាពក្រោយសម្រាល» (Postnatal Care - PNC) មានសារៈសំខាន់អ្វីចំពោះម្តាយ និងទារកទើបកើត?",
            options = listOf(
                "តាមដានសញ្ញាគ្រោះថ្នាក់ (ការធ្លាក់ឈាម ការបង្ករោគ ក្តៅខ្លួន) លើម្តាយ-ទារក និងគាំទ្រការបំបៅដោះកូន",
                "មិនចាំបាច់ទេក្រោយសម្រាលរួច",
                "ធ្វើតែសម្រាប់ទារកភ្លោះ",
                "ផ្តល់តែវីតាមីនសម្រាប់ឪពុក"
            ),
            correctIndex = 0,
            explanation = "រយៈពេល ២៤–៤៨ ម៉ោងដំបូង និងសប្តាហ៍ដំបូងក្រោយសម្រាល ជាពេលវេលាដ៏រសើបបំផុតដែលត្រូវការការតាមដានជិតស្និទ្ធពីឆ្មប និងគ្រូពេទ្យ។",
            reference = "ស្តង់ដាថែទាំសុខភាពមាតា និងទារក MoH",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_moh_35",
            category = ExamCategory.DIGITAL_GOV,
            ministry = CambodiaMinistry.MOH,
            question = "តើ «ប្រព័ន្ធកំណត់ត្រាវេជ្ជសាស្ត្រអេឡិចត្រូនិក» (EMR / PMRS) នៅតាមមន្ទីរពេទ្យសាធារណៈជួយកែលម្អសេវាដូចម្តេច?",
            options = listOf(
                "រក្សាប្រវត្តិជំងឺអ្នកជំងឺត្រឹមត្រូវ ងាយស្រួលស្វែងរក កាត់បន្ថយពេលរង់ចាំ និងភ្ជាប់ការទូទាត់ ប.ស.ស./HEF មានតម្លាភាព",
                "ធ្វើឱ្យអ្នកជំងឺត្រូវរង់ចាំយូរជាងមុន",
                "លុបប្រវត្តិជំងឺចាស់ៗចោលទាំងអស់",
                "ប្រើបានតែគ្មានអគ្គិសនី"
            ),
            correctIndex = 0,
            explanation = "ប្រព័ន្ធ PMRS (Patient Management and Registration System) ធ្វើទំនើបកម្មការចុះឈ្មោះ ពិនិត្យព្យាបាល និងគ្រប់គ្រងហិរញ្ញវត្ថុមន្ទីរពេទ្យ។",
            reference = "បរិវត្តកម្មឌីជីថលវិស័យសុខាភិបាល MoH",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_moh_36",
            category = ExamCategory.CIVIL_SERVICE_LAW,
            ministry = CambodiaMinistry.MOH,
            question = "តើ «ច្បាប់ស្តីពីការត្រួតពិនិត្យផលិតផលថ្នាំជក់» ហាមឃាត់ការជក់បារីនៅទីកន្លែងណាខ្លះ?",
            options = listOf(
                "មន្ទីរពេទ្យ សាលារៀន កន្លែងធ្វើការ យានជំនិះសាធារណៈ និងទីសាធារណៈបិទជិត ដើម្បីការពារសុខភាពអ្នកមិនជក់បារី",
                "ហាមតែនៅលើកំពូលភ្នំ",
                "អនុញ្ញាតឱ្យជក់ក្នុងបន្ទប់អ្នកជំងឺ",
                "អនុញ្ញាតឱ្យផ្សព្វផ្សាយពាណិជ្ជកម្មបារីក្បែរសាលារៀន"
            ),
            correctIndex = 0,
            explanation = "ច្បាប់ត្រួតពិនិត្យផលិតផលថ្នាំជក់ការពារពលរដ្ឋពីផ្សែងបារីបន្ទាប់បន្សំ និងតម្រូវឱ្យបោះពុម្ពសារព្រមានសុខភាពជារូបភាពលើកញ្ចប់បារី។",
            reference = "ច្បាប់ស្តីពីការត្រួតពិនិត្យផលិតផលថ្នាំជក់",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_moh_37",
            category = ExamCategory.GENERAL_KNOWLEDGE,
            ministry = CambodiaMinistry.MOH,
            question = "តើ «ជំងឺកង្វះអាហារូបត្ថម្ភរ៉ាំរ៉ៃ» ឬភាពក្រិន (Stunting) លើកុមារតូចអាចបង្ការបានល្អបំផុតក្នុងអំឡុងពេលណា?",
            options = listOf(
                "១០០០ ថ្ងៃដំបូងនៃជីវិត (ចាប់ពីពេលម្តាយមានផ្ទៃពោះរហូតដល់កុមារអាយុ ២ ឆ្នាំ)",
                "ពេលកុមារអាយុ ១៥ ឆ្នាំ",
                "ពេលឈានចូលវ័យចាស់",
                "មិនអាចបង្ការបានទេ"
            ),
            correctIndex = 0,
            explanation = "១០០០ ថ្ងៃដំបូងជាឱកាសមាសសម្រាប់ការលូតលាស់រាងកាយ និងខួរក្បាលកុមារ តាមរយៈអាហារូបត្ថម្ភគ្រប់គ្រាន់ ទឹកដោះម្តាយ និងអនាម័យស្អាត។",
            reference = "យុទ្ធសាស្ត្រជាតិសន្តិសុខស្បៀង និងអាហារូបត្ថម្ភ",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_moh_38",
            category = ExamCategory.ADMINISTRATION,
            ministry = CambodiaMinistry.MOH,
            question = "តើ «ក្រុមទ្រទ្រង់សុខភាពភូមិ» (VHSG) មានតួនាទីសំខាន់អ្វីនៅក្នុងសហគមន៍?",
            options = listOf(
                "ជាស្ពានតភ្ជាប់រវាងសហគមន៍ និងមណ្ឌលសុខភាព ក្នុងការអប់រំសុខភាព ជំរុញការចាក់វ៉ាក់សាំង និងរាយការណ៍ជំងឺឆ្លង",
                "វះកាត់អ្នកជំងឺនៅតាមផ្ទះ",
                "ផលិតឱសថបុរាណលក់",
                "ប្រមូលពន្ធប្រចាំភូមិ"
            ),
            correctIndex = 0,
            explanation = "អ្នកស្ម័គ្រចិត្តទ្រទ្រង់សុខភាពភូមិជួយផ្សព្វផ្សាយសារអប់រំសុខភាព និងលើកទឹកចិត្តស្ត្រីមានផ្ទៃពោះ និងកុមារទៅទទួលសេវានៅមណ្ឌលសុខភាព។",
            reference = "គោលនយោបាយការចូលរួមរបស់សហគមន៍ក្នុងវិស័យសុខាភិបាល MoH",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_moh_39",
            category = ExamCategory.GENERAL_KNOWLEDGE,
            ministry = CambodiaMinistry.MOH,
            question = "តើ «សុខភាពផ្លូវចិត្ត» (Mental Health) ត្រូវបានក្រសួងសុខាភិបាលចាត់ទុកយ៉ាងដូចម្តេច?",
            options = listOf(
                "ជាផ្នែកមួយដ៏សំខាន់មិនអាចកាត់ផ្តាច់បាននៃសុខភាពទូទៅ ដែលត្រូវផ្តល់សេវាពិគ្រោះ ព្យាបាល និងលុបបំបាត់ការរើសអើង",
                "មិនមែនជាបញ្ហាសុខាភិបាលទេ",
                "កើតឡើងតែលើមនុស្សចាស់",
                "មិនអាចព្យាបាល ឬជួយសម្រាលបានទេ"
            ),
            correctIndex = 0,
            explanation = "ក្រសួងសុខាភិបាលកំពុងពង្រីកសេវាសុខភាពផ្លូវចិត្តទៅដល់មន្ទីរពេទ្យបង្អែក និងមណ្ឌលសុខភាព ដើម្បីជួយពលរដ្ឋដែលមានជំងឺបាក់ទឹកចិត្ត ឬថប់បារម្ភ។",
            reference = "ផែនការយុទ្ធសាស្ត្រសុខភាពផ្លូវចិត្ត MoH",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_moh_40",
            category = ExamCategory.ADMINISTRATION,
            ministry = CambodiaMinistry.MOH,
            question = "តើ «គោលការណ៍ពិនិត្យឱសថ និងគ្រឿងសម្អាងក្លែងក្លាយ» នៅកម្ពុជា តម្រូវឱ្យផលិតផលមានសញ្ញាសម្គាល់ស្របច្បាប់អ្វី?",
            options = listOf(
                "លេខបញ្ជិកា ឬលេខប្រវេទន៍ចុះបញ្ជីត្រឹមត្រូវពីក្រសួងសុខាភិបាល និងកាលបរិច្ឆេទផុតកំណត់ច្បាស់លាស់",
                "គ្រាន់តែមានប្រអប់ពណ៌ស្អាត",
                "មិនចាំបាច់មានឈ្មោះក្រុមហ៊ុនផលិតទេ",
                "តម្លៃថោកបំផុតនៅលើទីផ្សារ"
            ),
            correctIndex = 0,
            explanation = "នាយកដ្ឋានឱសថ ចំណីអាហារ បរិក្ខារពេទ្យ និងគ្រឿងសម្អាង (DDF) នៃ MoH គ្រប់គ្រងការចុះបញ្ជិកា ដើម្បីការពារអ្នកប្រើប្រាស់ពីឱសថក្លែងក្លាយ។",
            reference = "ច្បាប់ស្តីពីការគ្រប់គ្រងឱសថ MoH",
            difficulty = QuestionDifficulty.MEDIUM
        )
    )
}
