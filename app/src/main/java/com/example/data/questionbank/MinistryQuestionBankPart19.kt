package com.example.data.questionbank

import com.example.data.model.CambodiaMinistry
import com.example.data.model.ExamCategory
import com.example.data.model.ExamQuestion
import com.example.data.model.HealthSpecialty
import com.example.data.model.QuestionDifficulty

/**
 * 25 authentic Khmer exam questions dedicated to Health Professional Ethics
 * (ក្រមសីលធម៌វិជ្ជាជីវៈសុខាភិបាល - MOH_ETHICS) under the Ministry of Health (MoH).
 */
internal object MinistryQuestionBankPart19 {

    val mohEthicsQuestions: List<ExamQuestion> = listOf(
        ExamQuestion(
            id = "q_moh_eth_01",
            category = ExamCategory.CIVIL_SERVICE_LAW,
            question = "តើច្បាប់ស្តីពីការគ្រប់គ្រងអ្នកប្រកបវិជ្ជាជីវៈវិស័យសុខាភិបាលនៅព្រះរាជាណាចក្រកម្ពុជា ត្រូវបានប្រកាសឱ្យប្រើនៅឆ្នាំណា?",
            options = listOf(
                "ឆ្នាំ ២០០៨",
                "ឆ្នាំ ២០១៦",
                "ឆ្នាំ ២០១២",
                "ឆ្នាំ ២០២០"
            ),
            correctIndex = 1,
            explanation = "ច្បាប់ស្តីពីការគ្រប់គ្រងអ្នកប្រកបវិជ្ជាជីវៈវិស័យសុខាភិបាល ត្រូវបានប្រកាសឱ្យប្រើដោយព្រះរាជក្រមនៅថ្ងៃទី១៩ ខែវិច្ឆិកា ឆ្នាំ២០១៦។",
            reference = "ច្បាប់ស្តីពីការគ្រប់គ្រងអ្នកប្រកបវិជ្ជាជីវៈវិស័យសុខាភិបាល ២០១៦",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        ),
        ExamQuestion(
            id = "q_moh_eth_02",
            category = ExamCategory.CIVIL_SERVICE_LAW,
            question = "យោងតាមច្បាប់ស្តីពីការគ្រប់គ្រងអ្នកប្រកបវិជ្ជាជីវៈវិស័យសុខាភិបាល តើកម្ពុជាមានគណៈវិជ្ជាជីវៈសុខាភិបាលចំនួនប៉ុន្មាន?",
            options = listOf(
                "៣ គណៈវិជ្ជាជីវៈ",
                "៤ គណៈវិជ្ជាជីវៈ",
                "៥ គណៈវិជ្ជាជីវៈ",
                "៧ គណៈវិជ្ជាជីវៈ"
            ),
            correctIndex = 2,
            explanation = "មាន ៥ គណៈវិជ្ជាជីវៈ គឺ គណៈគ្រូពេទ្យ គណៈទន្តពេទ្យ គណៈគិលានុបដ្ឋាក គណៈឆ្មប និងគណៈឱសថការីកម្ពុជា។",
            reference = "ច្បាប់គ្រប់គ្រងអ្នកប្រកបវិជ្ជាជីវៈសុខាភិបាល មាត្រា ៤",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        ),
        ExamQuestion(
            id = "q_moh_eth_03",
            category = ExamCategory.ADMINISTRATION,
            question = "គោលការណ៍សីលធម៌វេជ្ជសាស្ត្រ «Non-Maleficence» (Primum non nocere) មានន័យដូចម្តេច?",
            options = listOf(
                "ផ្តល់សេវាដោយយុត្តិធម៌ស្មើភាពគ្នា",
                "គោរពសិទ្ធិសម្រេចចិត្តរបស់អ្នកជំងឺ",
                "មិនបង្កគ្រោះថ្នាក់ ឬផលប៉ះពាល់អវិជ្ជមានដល់អ្នកជំងឺ",
                "ផ្សព្វផ្សាយព័ត៌មានសុខភាពជាសាធារណៈ"
            ),
            correctIndex = 2,
            explanation = "Non-Maleficence មានន័យថា «ដំបូងបង្អស់ត្រូវមិនបង្កគ្រោះថ្នាក់» ដោយជៀសវាងការព្យាបាល ឬទង្វើណាដែលនាំឱ្យអ្នកជំងឺរងគ្រោះ។",
            reference = "គោលការណ៍សីលធម៌ជីវសាស្ត្រទាំង ៤ (Bioethics)",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        ),
        ExamQuestion(
            id = "q_moh_eth_04",
            category = ExamCategory.ADMINISTRATION,
            question = "គោលការណ៍ «Autonomy» (ស្វ័យភាពអ្នកជំងឺ) ក្នុងក្រមសីលធម៌វិជ្ជាជីវៈសុខាភិបាល តម្រូវឱ្យគ្រូពេទ្យធ្វើដូចម្តេច?",
            options = listOf(
                "សម្រេចចិត្តវះកាត់ជំនួសអ្នកជំងឺដោយមិនចាំបាច់សួរយោបល់",
                "គោរពសិទ្ធិអ្នកជំងឺក្នុងការទទួលព័ត៌មានពេញលេញ និងសម្រេចចិត្តយល់ព្រម ឬបដិសេធការព្យាបាល",
                "រាយការណ៍ប្រវត្តិជំងឺទៅកាន់មិត្តភក្តិអ្នកជំងឺ",
                "ផ្តល់អាទិភាពតែអ្នកជំងឺដែលមានប្រាក់ច្រើន"
            ),
            correctIndex = 1,
            explanation = "Autonomy គឺការគោរពសិទ្ធិ និងឆន្ទៈរបស់អ្នកជំងឺដែលមានសមត្ថភាពពេញលេញក្នុងការជ្រើសរើស ឬបដិសេធការព្យាបាលក្រោយទទួលបានការពន្យល់ច្បាស់លាស់។",
            reference = "ក្រមសីលធម៌វិជ្ជាជីវៈសុខាភិបាលកម្ពុជា",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        ),
        ExamQuestion(
            id = "q_moh_eth_05",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «ការយល់ព្រមក្រោយការពន្យល់» (Informed Consent) មានធាតុផ្សំសំខាន់ៗអ្វីខ្លះ?",
            options = listOf(
                "គ្រាន់តែឱ្យអ្នកជំងឺចុះហត្ថលេខាដោយមិនចាំបាច់ពន្យល់",
                "ការពន្យល់ព័ត៌មានច្បាស់លាស់ ការយល់ដឹងរបស់អ្នកជំងឺ សមត្ថភាពសម្រេចចិត្ត និងការស្ម័គ្រចិត្តដោយគ្មានការបង្ខិតបង្ខំ",
                "ការសុំការអនុញ្ញាតពីអ្នកជិតខាងរបស់អ្នកជំងឺ",
                "ការចុះហត្ថលេខារបស់គ្រូពេទ្យតែម្នាក់ឯង"
            ),
            correctIndex = 1,
            explanation = "Informed Consent ត្រឹមត្រូវតាមក្រមសីលធម៌ត្រូវមានការពន្យល់អំពីរោគវិនិច្ឆ័យ អត្ថប្រយោជន៍ ហានិភ័យ ជម្រើសផ្សេងៗ និងការស្ម័គ្រចិត្តរបស់អ្នកជំងឺ។",
            reference = "ធម្មនុញ្ញសិទ្ធិអ្នកជំងឺ និងក្រមសីលធម៌គ្រូពេទ្យ",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        ),
        ExamQuestion(
            id = "q_moh_eth_06",
            category = ExamCategory.ADMINISTRATION,
            question = "ក្នុងករណីអ្នកជំងឺសន្លប់បាត់ស្មារតីដោយគ្រោះថ្នាក់ធ្ងន់ធ្ងរ ហើយគ្មានសាច់ញាតិនៅជាមួយ តើក្រុមគ្រូពេទ្យគួរធ្វើដូចម្តេច?",
            options = listOf(
                "រង់ចាំរហូតដល់មានសាច់ញាតិមកចុះហត្ថលេខា ទើបចាប់ផ្តើមសង្គ្រោះ",
                "ផ្តល់ការសង្គ្រោះបន្ទាន់ភ្លាមៗដើម្បីជួយជីវិតអ្នកជំងឺ ដោយកត់ត្រាច្បាស់លាស់ក្នុងសំណុំឯកសារពេទ្យ",
                "បដិសេធមិនទទួលអ្នកជំងឺចូលមន្ទីរពេទ្យ",
                "សួរយោបល់តាមបណ្តាញសង្គមជាមុន"
            ),
            correctIndex = 1,
            explanation = "ក្នុងស្ថានភាពសង្គ្រោះបន្ទាន់គំរាមកំហែងដល់អាយុជីវិត (Implied/Emergency Consent) កាតព្វកិច្ចជួយសង្គ្រោះជីវិតមានអាទិភាពខ្ពស់បំផុត។",
            reference = "ក្រមសីលធម៌វិជ្ជាជីវៈវេជ្ជសាស្ត្រ និងសង្គ្រោះបន្ទាន់",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        ),
        ExamQuestion(
            id = "q_moh_eth_07",
            category = ExamCategory.CIVIL_SERVICE_LAW,
            question = "តើអាជ្ញាប័ណ្ណប្រកបវិជ្ជាជីវៈសុខាភិបាលនៅកម្ពុជាជាទូទៅមានសុពលភាពប៉ុន្មានឆ្នាំ មុនពេលត្រូវស្នើសុំបន្ត?",
            options = listOf(
                "១ ឆ្នាំ",
                "២ ឆ្នាំ",
                "៣ ឆ្នាំ",
                "១០ ឆ្នាំ"
            ),
            correctIndex = 2,
            explanation = "អាជ្ញាប័ណ្ណប្រកបវិជ្ជាជីវៈសុខាភិបាលនៅកម្ពុជាមានសុពលភាព ៣ ឆ្នាំ ហើយអ្នកប្រកបវិជ្ជាជីវៈត្រូវបំពេញពិន្ទុអភិវឌ្ឍន៍វិជ្ជាជីវៈបន្ត (CPD) ដើម្បីបន្តសុពលភាព។",
            reference = "អនុក្រឹត្យស្តីពីលក្ខខណ្ឌផ្តល់អាជ្ញាប័ណ្ណប្រកបវិជ្ជាជីវៈសុខាភិបាល",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        ),
        ExamQuestion(
            id = "q_moh_eth_08",
            category = ExamCategory.ADMINISTRATION,
            question = "តើការថតរូបអ្នកជំងឺ ឬឯកសារព្យាបាលយកទៅបង្ហោះលើបណ្តាញសង្គមដោយគ្មានការយល់ព្រម ត្រូវចាត់ទុកជាអ្វី?",
            options = listOf(
                "ជាការផ្សព្វផ្សាយអប់រំសុខភាពដែលអាចធ្វើបានតាមចិត្ត",
                "ជាការរំលោភយ៉ាងធ្ងន់ធ្ងរលើការរក្សាការសម្ងាត់វេជ្ជសាស្ត្រ និងឯកជនភាពអ្នកជំងឺ",
                "ជាសិទ្ធិផ្ទាល់ខ្លួនរបស់បុគ្គលិកសុខាភិបាល",
                "ជាការអនុវត្តល្អដើម្បីបង្ហាញស្នាដៃ"
            ),
            correctIndex = 1,
            explanation = "ការបង្ហោះរូបភាព ឬព័ត៌មានអ្នកជំងឺលើបណ្តាញសង្គមដោយគ្មានការយល់ព្រម គឺជាការបំពានក្រមសីលធម៌រក្សាការសម្ងាត់វិជ្ជាជីវៈ និងសិទ្ធិឯកជនភាព។",
            reference = "ក្រមសីលធម៌វិជ្ជាជីវៈសុខាភិបាល (ការរក្សាការសម្ងាត់)",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        ),
        ExamQuestion(
            id = "q_moh_eth_09",
            category = ExamCategory.CIVIL_SERVICE_LAW,
            question = "ក្នុងករណីណាដែលអ្នកប្រកបវិជ្ជាជីវៈសុខាភិបាលអាច ឬត្រូវបញ្ចេញព័ត៌មានសម្ងាត់របស់អ្នកជំងឺតាមផ្លូវច្បាប់?",
            options = listOf(
                "ពេលអ្នកសារព័ត៌មានសួរព័ត៌មាន",
                "ពេលជំងឺនោះជាជំងឺឆ្លងគ្រោះថ្នាក់ត្រូវរាយការណ៍តាមច្បាប់ ឬមានដីកាបង្គាប់ពីតុលាការ",
                "ពេលមិត្តរួមការងាររបស់អ្នកជំងឺចង់ដឹង",
                "ពេលគ្រូពេទ្យចង់និយាយលេងជាមួយគ្រួសារខ្លួនឯង"
            ),
            correctIndex = 1,
            explanation = "ករណីលើកលែងផ្លូវច្បាប់នៃការសម្ងាត់វេជ្ជសាស្ត្រ រួមមានការរាយការណ៍ជំងឺឆ្លងគ្រោះថ្នាក់ដល់អាជ្ញាធរសុខាភិបាល ការការពារគ្រោះថ្នាក់ធ្ងន់ធ្ងរ និងដីកាតុលាការ។",
            reference = "ច្បាប់គ្រប់គ្រងអ្នកប្រកបវិជ្ជាជីវៈសុខាភិបាល និងក្រមព្រហ្មទណ្ឌ",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        ),
        ExamQuestion(
            id = "q_moh_eth_10",
            category = ExamCategory.ADMINISTRATION,
            question = "គោលការណ៍ «Beneficence» (ការធ្វើប្រយោជន៍ដល់អ្នកជំងឺ) តម្រូវឱ្យមន្ត្រីសុខាភិបាលអនុវត្តដូចម្តេច?",
            options = listOf(
                "ចេញវេជ្ជបញ្ជាថ្នាំច្រើនមុខដើម្បីបង្កើនចំណូល",
                "ប្រើប្រាស់ចំណេះដឹង និងជំនាញអស់ពីសមត្ថភាពដើម្បីផលប្រយោជន៍ និងសុខុមាលភាពខ្ពស់បំផុតរបស់អ្នកជំងឺ",
                "កាត់បន្ថយពេលវេលាពិនិត្យជំងឺឱ្យខ្លីបំផុត",
                "ជៀសវាងការបញ្ជូនអ្នកជំងឺទៅមន្ទីរពេទ្យជំនាញខ្ពស់ជាង"
            ),
            correctIndex = 1,
            explanation = "Beneficence គឺកាតព្វកិច្ចសកម្មក្នុងការធ្វើអ្វីដែលល្អបំផុតសម្រាប់សុខភាព និងជីវិតរបស់អ្នកជំងឺ រួមទាំងការបញ្ជូនបន្តទាន់ពេលវេលា។",
            reference = "គោលការណ៍សីលធម៌ជីវសាស្ត្រ (Bioethics)",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        ),
        ExamQuestion(
            id = "q_moh_eth_11",
            category = ExamCategory.ADMINISTRATION,
            question = "គោលការណ៍ «Justice» (យុត្តិធម៌ និងសមធម៌) ក្នុងសេវាសុខាភិបាលសាធារណៈសំដៅលើអ្វី?",
            options = listOf(
                "ព្យាបាលតែអ្នកជំងឺដែលស្គាល់គ្នា ឬមានឋានៈខ្ពស់មុនគេ",
                "ផ្តល់សេវាថែទាំព្យាបាលដោយស្មើភាព គ្មានការរើសអើងពូជសាសន៍ ភេទ សាសនា ស្ថានភាពសេដ្ឋកិច្ច ឬជំងឺ",
                "ផ្តល់ថ្នាំខុសគ្នាតាមតំបន់កំណើត",
                "អនុញ្ញាតឱ្យអ្នកមានលទ្ធភាពចូលពិនិត្យកាត់មុខអ្នកជំងឺសង្គ្រោះបន្ទាន់"
            ),
            correctIndex = 1,
            explanation = "យុត្តិធម៌ក្នុងសុខាភិបាលគឺការបែងចែកធនធាន និងផ្តល់សេវាដោយផ្អែកលើភាពបន្ទាន់ផ្នែកវេជ្ជសាស្ត្រ ដោយគ្មានការរើសអើងគ្រប់ទម្រង់។",
            reference = "ធម្មនុញ្ញសិទ្ធិអ្នកជំងឺ ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        ),
        ExamQuestion(
            id = "q_moh_eth_12",
            category = ExamCategory.CIVIL_SERVICE_LAW,
            question = "តើទង្វើទទួលប្រាក់កម្រៃជើងសារ (Kickback) ពីក្រុមហ៊ុនឱសថ ឬមន្ទីរពិសោធន៍ឯកជនដើម្បីបញ្ជូនអ្នកជំងឺទៅប្រើសេវា ជាអ្វី?",
            options = listOf(
                "ជាកិច្ចសហប្រតិបត្តិការធម្មតា",
                "ជាទំនាស់ផលប្រយោជន៍ និងការបំពានក្រមសីលធម៌វិជ្ជាជីវៈធ្ងន់ធ្ងរ",
                "ជាសិទ្ធិរកចំណូលបន្ថែមរបស់មន្ត្រីសុខាភិបាល",
                "ជាវិធីជួយឱ្យអ្នកជំងឺឆាប់ជាសះស្បើយ"
            ),
            correctIndex = 1,
            explanation = "ការទទួលកម្រៃជើងសារធ្វើឱ្យប៉ះពាល់ដល់ភាពឯករាជ្យនៃការសម្រេចចិត្តវេជ្ជសាស្ត្រ បង្កបន្ទុកចំណាយមិនចាំបាច់ដល់អ្នកជំងឺ និងខុសក្រមសីលធម៌។",
            reference = "ក្រមសីលធម៌គ្រូពេទ្យ និងច្បាប់ប្រឆាំងអំពើពុករលួយ",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        ),
        ExamQuestion(
            id = "q_moh_eth_13",
            category = ExamCategory.ADMINISTRATION,
            question = "ប្រសិនបើអ្នកជំងឺជាអនីតិជន (កុមារ) តើនរណាជាអ្នកមានសិទ្ធិផ្តល់ការយល់ព្រមក្រោយការពន្យល់ (Informed Consent)?",
            options = listOf(
                "អ្នកជិតខាង ឬគ្រូបង្រៀន",
                "ឪពុកម្តាយ ឬអាណាព្យាបាលស្របច្បាប់ រួមជាមួយការពន្យល់តាមកម្រិតយល់ដឹងរបស់កុមារ (Assent)",
                "បុគ្គលិកទទួលភ្ញៀវមន្ទីរពេទ្យ",
                "មិនចាំបាច់មានការយល់ព្រមទេ"
            ),
            correctIndex = 1,
            explanation = "សម្រាប់អនីតិជន ការយល់ព្រមស្របច្បាប់ត្រូវធ្វើឡើងដោយឪពុកម្តាយ ឬអាណាព្យាបាល ហើយគួរពន្យល់ឱ្យកុមារយល់តាមវ័យដើម្បីកាត់បន្ថយការភ័យខ្លាច។",
            reference = "គោលការណ៍សិទ្ធិកុមារ និងក្រមសីលធម៌សុខាភិបាល",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        ),
        ExamQuestion(
            id = "q_moh_eth_14",
            category = ExamCategory.CIVIL_SERVICE_LAW,
            question = "តើការប្រកបវិជ្ជាជីវៈវេជ្ជសាស្ត្រ គិលានុបដ្ឋាក ឆ្មប ឬឱសថការីដោយគ្មានការចុះបញ្ជី និងគ្មានអាជ្ញាប័ណ្ណត្រឹមត្រូវ មានទោសទណ្ឌដែរឬទេ?",
            options = listOf(
                "គ្មានទោសទេ ឱ្យតែមានសញ្ញាបត្រ",
                "មានទោសទណ្ឌតាមច្បាប់ស្តីពីការគ្រប់គ្រងអ្នកប្រកបវិជ្ជាជីវៈវិស័យសុខាភិបាល",
                "គ្រាន់តែត្រូវបង់ប្រាក់ពិន័យតិចតួចនៅមណ្ឌលសុខភាព",
                "អនុញ្ញាតបានសម្រាប់តែតំបន់ជនបទ"
            ),
            correctIndex = 1,
            explanation = "មាត្រា ១៩ និងទោសប្បញ្ញត្តិនៃច្បាប់ឆ្នាំ២០១៦ ហាមឃាត់ដាច់ខាតការប្រកបវិជ្ជាជីវៈសុខាភិបាលដោយគ្មានអាជ្ញាប័ណ្ណមានសុពលភាព។",
            reference = "ច្បាប់គ្រប់គ្រងអ្នកប្រកបវិជ្ជាជីវៈសុខាភិបាល ២០១៦",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        ),
        ExamQuestion(
            id = "q_moh_eth_15",
            category = ExamCategory.ADMINISTRATION,
            question = "នៅពេលអ្នកជំងឺផ្ទុកមេរោគអេដស៍ (HIV+) ឬជំងឺរបេងមកទទួលសេវានៅមណ្ឌលសុខភាព តើឥរិយាបថក្រមសីលធម៌ត្រឹមត្រូវគឺជាអ្វី?",
            options = listOf(
                "បដិសេធមិនព្យាបាលដោយខ្លាចឆ្លង",
                "ផ្តល់សេវាដោយគោរពសេចក្តីថ្លៃថ្នូរ គ្មានការមាក់ងាយរើសអើង រក្សាការសម្ងាត់ និងអនុវត្តវិធានការការពារស្តង់ដារ (IPC)",
                "ប្រាប់ឈ្មោះអ្នកជំងឺឱ្យអ្នកជំងឺផ្សេងៗបានដឹងដើម្បីប្រយ័ត្ន",
                "ដាក់អ្នកជំងឺឱ្យរង់ចាំចុងក្រោយគេបង្អស់"
            ),
            correctIndex = 1,
            explanation = "អ្នកប្រកបវិជ្ជាជីវៈត្រូវប្រើវិធានការការពារស្តង់ដារ (Standard Precautions) ចំពោះគ្រប់អ្នកជំងឺ ដោយមិនរើសអើង និងរក្សាការសម្ងាត់ជំងឺដាច់ខាត។",
            reference = "ច្បាប់បង្ការ និងប្រយុទ្ធនឹងមេរោគអេដស៍/ជំងឺអេដស៍ និងក្រមសីលធម៌ MoH",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        ),
        ExamQuestion(
            id = "q_moh_eth_16",
            category = ExamCategory.ADMINISTRATION,
            question = "តើអ្វីជាកាតព្វកិច្ចសីលធម៌របស់បុគ្គលិកសុខាភិបាល នៅពេលដឹងថាខ្លួនបានធ្វើកំហុសបច្ចេកទេស (ឧ. ផ្តល់កម្រិតថ្នាំខុស)?",
            options = listOf(
                "លាក់បាំងកំហុស និងកែលុបកំណត់ត្រាវេជ្ជសាស្ត្រ",
                "រាយការណ៍ភ្លាមៗទៅប្រធានផ្នែក/គ្រូពេទ្យព្យាបាល តាមដានសុវត្ថិភាពអ្នកជំងឺ និងជូនដំណឹងដោយស្មោះត្រង់",
                "ទម្លាក់កំហុសទៅលើបុគ្គលិកវេនមុន",
                "ចាកចេញពីវេនយាមមុនម៉ោង"
            ),
            correctIndex = 1,
            explanation = "ភាពស្មោះត្រង់ (Veracity) និងសុវត្ថិភាពអ្នកជំងឺតម្រូវឱ្យរាយការណ៍កំហុសភ្លាមៗដើម្បីជួយសង្គ្រោះទាន់ពេល និងកែលម្អប្រព័ន្ធការពារកុំឱ្យកើតឡើងម្តងទៀត។",
            reference = "គោលការណ៍សុវត្ថិភាពអ្នកជំងឺ (Patient Safety) ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        ),
        ExamQuestion(
            id = "q_moh_eth_17",
            category = ExamCategory.CIVIL_SERVICE_LAW,
            question = "តើគណៈវិជ្ជាជីវៈសុខាភិបាលមានសមត្ថកិច្ចដាក់ទណ្ឌកម្មវិន័យអ្វីខ្លះចំពោះសមាជិកដែលល្មើសក្រមសីលធម៌?",
            options = listOf(
                "មានតែការណែនាំដោយផ្ទាល់មាត់ប៉ុណ្ណោះ",
                "ស្តីបន្ទោស ព្រមាន ព្យួរអាជ្ញាប័ណ្ណជាបណ្តោះអាសន្ន ឬលុបឈ្មោះ/ដកហូតអាជ្ញាប័ណ្ណ",
                "ដាក់ពន្ធនាគារដោយផ្ទាល់ដោយមិនបាច់ឆ្លងកាត់តុលាការ",
                "គ្មានសមត្ថកិច្ចដាក់វិន័យឡើយ"
            ),
            correctIndex = 1,
            explanation = "គណៈវិជ្ជាជីវៈមានអំណាចដាក់ទណ្ឌកម្មវិន័យវិជ្ជាជីវៈចាប់ពីការស្តីបន្ទោស ព្រមាន ព្យួរអាជ្ញាប័ណ្ណ រហូតដល់ដកហូតអាជ្ញាប័ណ្ណ ចំណែកទោសព្រហ្មទណ្ឌជាសមត្ថកិច្ចតុលាការ។",
            reference = "ច្បាប់គ្រប់គ្រងអ្នកប្រកបវិជ្ជាជីវៈសុខាភិបាល ២០១៦",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        ),
        ExamQuestion(
            id = "q_moh_eth_18",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «វិសាលភាពនៃការប្រកបវិជ្ជាជីវៈ» (Scope of Practice) មានសារៈសំខាន់យ៉ាងណាក្នុងក្រមសីលធម៌សុខាភិបាល?",
            options = listOf(
                "អនុញ្ញាតឱ្យបុគ្គលិកគ្រប់ផ្នែកអាចធ្វើការវះកាត់ធំៗបានដូចគ្នា",
                "កំណត់ព្រំដែនភារកិច្ចតាមជំនាញ និងអាជ្ញាប័ណ្ណ ដើម្បីធានាសុវត្ថិភាពអ្នកជំងឺ និងការបញ្ជូនបន្តសមស្រប",
                "ជាលេសសម្រាប់បដិសេធមិនជួយសង្គ្រោះបឋម",
                "ប្រើតែសម្រាប់មន្ទីរពេទ្យឯកជនប៉ុណ្ណោះ"
            ),
            correctIndex = 1,
            explanation = "ការប្រកបវិជ្ជាជីវៈក្នុងព្រំដែនជំនាញដែលខ្លួនបានបណ្តុះបណ្តាល និងមានអាជ្ញាប័ណ្ណ ការពារអ្នកជំងឺពីគ្រោះថ្នាក់ដោយសារខ្វះជំនាញឯកទេស។",
            reference = "ក្រមសីលធម៌វិជ្ជាជីវៈ និងស្តង់ដារគណៈវិជ្ជាជីវៈទាំង ៥",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        ),
        ExamQuestion(
            id = "q_moh_eth_19",
            category = ExamCategory.ADMINISTRATION,
            question = "តើមន្ត្រីសុខាភិបាលមានសិទ្ធិទារប្រាក់ក្រៅផ្លូវការពីអ្នកជំងឺកាន់ប័ណ្ណមូលនិធិសមធម៌ (IDPoor) ឬ ប.ស.ស. ដែរឬទេ?",
            options = listOf(
                "អាចទារបានបន្តិចបន្តួចជាប្រាក់ទឹកតែ",
                "ហាមដាច់ខាត ព្រោះជាការរំលោភក្រមសីលធម៌ គោលនយោបាយគាំពារសង្គម និងវិន័យមន្ត្រីរាជការ",
                "អាចទារបានតែពេលយប់ប៉ុណ្ណោះ",
                "អាចទារបានប្រសិនបើអ្នកជំងឺជាសះស្បើយ"
            ),
            correctIndex = 1,
            explanation = "អ្នកកាន់ប័ណ្ណមូលនិធិសមធម៌ និង ប.ស.ស. ទទួលបានសេវាដោយឥតបង់ប្រាក់តាមកញ្ចប់គោលនយោបាយរដ្ឋ ការទារប្រាក់ក្រៅផ្លូវការគឺខុសច្បាប់ និងក្រមសីលធម៌។",
            reference = "គោលនយោបាយគាំពារសុខភាពសង្គម និងក្រមសីលធម៌មន្ត្រីសុខាភិបាល",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        ),
        ExamQuestion(
            id = "q_moh_eth_20",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «ការថែទាំដោយគោរពសេចក្តីថ្លៃថ្នូរ» (Respectful Care) ក្នុងមន្ទីរពេទ្យ រួមបញ្ចូលអ្វីខ្លះ?",
            options = listOf(
                "ការនិយាយស្តីទន់ភ្លន់ ការពារភាពឯកជនរាងកាយ (ដាក់វាំងនន) មិនស្តីបន្ទោស និងស្តាប់កង្វល់អ្នកជំងឺ",
                "ការស្រែកស្តីឱ្យអ្នកជំងឺឱ្យស្តាប់បង្គាប់",
                "ការពិនិត្យរាងកាយអ្នកជំងឺដោយបើកទ្វារចំហ",
                "ការមិនឆ្លើយតបនឹងសំណួររបស់គ្រួសារអ្នកជំងឺ"
            ),
            correctIndex = 0,
            explanation = "ការប្រាស្រ័យទាក់ទងប្រកបដោយវិជ្ជាជីវៈ ការរក្សាភាពឯកជនរាងកាយ និងការមិនប្រើពាក្យសម្តីគ្រោតគ្រាត គឺជាស្នូលនៃក្រមសីលធម៌វិជ្ជាជីវៈសុខាភិបាល។",
            reference = "គោលការណ៍ណែនាំសេវាថែទាំប្រកបដោយការគោរព ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        ),
        ExamQuestion(
            id = "q_moh_eth_21",
            category = ExamCategory.ADMINISTRATION,
            question = "ហេតុអ្វីបានជាការកត់ត្រាសំណុំឯកសារវេជ្ជសាស្ត្រ (Medical Record) ឱ្យត្រឹមត្រូវ ពេញលេញ និងស្មោះត្រង់ ជាកាតព្វកិច្ចក្រមសីលធម៌?",
            options = listOf(
                "គ្រាន់តែដើម្បីបំពេញក្រដាសឱ្យច្រើន",
                "ដើម្បីធានាភាពបន្តនៃការព្យាបាល សុវត្ថិភាពអ្នកជំងឺ និងជាភស្តុតាងផ្លូវច្បាប់ការពារទាំងអ្នកជំងឺ និងបុគ្គលិក",
                "ដើម្បីផ្សព្វផ្សាយជាសាធារណៈ",
                "មិនចាំបាច់កត់ត្រាទេ បើចាំក្នុងចិត្ត"
            ),
            correctIndex = 1,
            explanation = "កំណត់ត្រាវេជ្ជសាស្ត្រត្រឹមត្រូវជួយក្រុមគ្រូពេទ្យវេនបន្ទាប់ព្យាបាលបន្តបានត្រឹមត្រូវ និងជាភស្តុតាងវិជ្ជាជីវៈដ៏សំខាន់បំផុតតាមផ្លូវច្បាប់។",
            reference = "ស្តង់ដារគ្រប់គ្រងសំណុំឯកសារវេជ្ជសាស្ត្រ ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        ),
        ExamQuestion(
            id = "q_moh_eth_22",
            category = ExamCategory.ADMINISTRATION,
            question = "តើអ្វីជាក្រមសីលធម៌នៃទំនាក់ទំនងរវាងសហសេវិក (អ្នកប្រកបវិជ្ជាជីវៈសុខាភិបាលដូចគ្នា)?",
            options = listOf(
                "និយាយបង្អាប់សមត្ថភាពមិត្តរួមការងារនៅចំពោះមុខអ្នកជំងឺ",
                "គោរពគ្នាទៅវិញទៅមក សហការជាក្រុមពហុជំនាញ និងដោះស្រាយភាពខុសគ្នាផ្នែកបច្ចេកទេសដោយស្ថាបនាក្រៅវត្តមានអ្នកជំងឺ",
                "ប្រកួតប្រជែងដណ្តើមអ្នកជំងឺគ្នា",
                "មិនចែករំលែកព័ត៌មានព្យាបាលដល់វេនបន្ទាប់"
            ),
            correctIndex = 1,
            explanation = "កិច្ចសហការជាក្រុមពហុជំនាញ និងការគោរពសហសេវិកជួយបង្កើនទំនុកចិត្តអ្នកជំងឺ និងលើកកម្ពស់គុណភាពសេវាសុខាភិបាល។",
            reference = "ក្រមសីលធម៌គ្រូពេទ្យ និងគិលានុបដ្ឋាកកម្ពុជា",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        ),
        ExamQuestion(
            id = "q_moh_eth_23",
            category = ExamCategory.CIVIL_SERVICE_LAW,
            question = "តើ «ការអភិវឌ្ឍវិជ្ជាជីវៈបន្ត» (CPD - Continuing Professional Development) មានគោលបំណងអ្វីក្នុងក្រមសីលធម៌សុខាភិបាល?",
            options = listOf(
                "គ្រាន់តែដើម្បីប្រមូលវិញ្ញាបនបត្រតាំងលម្អ",
                "ធ្វើបច្ចុប្បន្នភាពចំណេះដឹង ជំនាញ និងក្រមសីលធម៌ជាប្រចាំ ដើម្បីផ្តល់សេវាប្រកបដោយគុណភាព និងសុវត្ថិភាព",
                "ជំនួសការសិក្សាសញ្ញាបត្រដំបូង",
                "សម្រាប់តែប្រធានមន្ទីរពេទ្យប៉ុណ្ណោះ"
            ),
            correctIndex = 1,
            explanation = "វេជ្ជសាស្ត្រវិវឌ្ឍន៍ជានិច្ច ដូច្នេះ CPD គឺជាកាតព្វកិច្ចទាំងផ្នែកក្រមសីលធម៌ និងច្បាប់ដើម្បីរក្សាសមត្ថភាពព្យាបាល និងបន្តអាជ្ញាប័ណ្ណរៀងរាល់ ៣ ឆ្នាំ។",
            reference = "គោលនយោបាយជាតិស្តីពីការអភិវឌ្ឍវិជ្ជាជីវៈបន្ត (CPD) ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        ),
        ExamQuestion(
            id = "q_moh_eth_24",
            category = ExamCategory.ADMINISTRATION,
            question = "តើសិទ្ធិទទួលបាន «មតិយោបល់ទីពីរ» (Second Opinion) របស់អ្នកជំងឺមានន័យដូចម្តេច?",
            options = listOf(
                "អ្នកជំងឺមិនអាចសួរគ្រូពេទ្យផ្សេងបានទេ បើបានពិនិត្យជាមួយគ្រូពេទ្យទីមួយហើយ",
                "អ្នកជំងឺមានសិទ្ធិសុំការពិគ្រោះយោបល់ពីគ្រូពេទ្យជំនាញផ្សេងទៀតដោយសេរី ហើយគ្រូពេទ្យត្រូវគោរព និងផ្តល់ឯកសារសង្ខេបសមស្រប",
                "អ្នកជំងឺត្រូវបង់ពិន័យពេលប្តូរគ្រូពេទ្យ",
                "គ្រូពេទ្យអាចបដិសេធមិនផ្តល់លទ្ធផលពិនិត្យឈាមរបស់អ្នកជំងឺ"
            ),
            correctIndex = 1,
            explanation = "អ្នកជំងឺមានសិទ្ធិពេញលេញក្នុងការស្វែងរកមតិយោបល់វេជ្ជសាស្ត្របន្ថែម ដើម្បីមានទំនុកចិត្តខ្ពស់លើផែនការព្យាបាលរបស់ខ្លួន។",
            reference = "ធម្មនុញ្ញសិទ្ធិអ្នកជំងឺ ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        ),
        ExamQuestion(
            id = "q_moh_eth_25",
            category = ExamCategory.ADMINISTRATION,
            question = "ក្នុងសម្បថវេជ្ជសាស្ត្រទំនើប (Declaration of Geneva / Hippocratic Oath) តើអ្វីត្រូវបានចាត់ទុកជា «ក្តីកង្វល់ដំបូងបង្អស់» របស់គ្រូពេទ្យ?",
            options = listOf(
                "កេរ្តិ៍ឈ្មោះ និងផលចំណេញហិរញ្ញវត្ថុ",
                "សុខភាព និងសុខុមាលភាពរបស់អ្នកជំងឺ",
                "ការផ្សព្វផ្សាយពាណិជ្ជកម្មគ្លីនិក",
                "ការការពារផលប្រយោជន៍ក្រុមហ៊ុនឱសថ"
            ),
            correctIndex = 1,
            explanation = "សម្បថវេជ្ជសាស្ត្រសកលចែងយ៉ាងច្បាស់ថា «សុខភាព និងសុខុមាលភាពរបស់អ្នកជំងឺ គឺជាក្តីកង្វល់ដំបូងបង្អស់របស់ខ្ញុំ»។",
            reference = "សេចក្តីប្រកាសទីក្រុងហ្សឺណែវ (WMA Declaration of Geneva)",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PROFESSIONAL_ETHICS
        )
    )
}
