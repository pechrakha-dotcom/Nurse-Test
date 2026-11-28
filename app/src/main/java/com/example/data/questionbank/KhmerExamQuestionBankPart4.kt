package com.example.data.questionbank

import com.example.data.model.ExamCategory
import com.example.data.model.ExamQuestion
import com.example.data.model.QuestionDifficulty

internal object KhmerExamQuestionBankPart4 {

    val administrationExtra: List<ExamQuestion> = listOf(
        ExamQuestion(
            id = "q_adm_11",
            category = ExamCategory.ADMINISTRATION,
            question = "តើលិខិតរដ្ឋបាលប្រភេទណាដែលប្រើសម្រាប់រាយការណ៍លទ្ធផលការងារ និងសុំគោលការណ៍សម្រេចពីថ្នាក់ដឹកនាំនៅផ្ទៃក្នុងស្ថាប័ន?",
            options = listOf("កំណត់បង្ហាញ (Note / Memo)", "ព្រះរាជក្រម", "វិញ្ញាបនបត្រអត្រានុកូលដ្ឋាន", "ប័ណ្ណបើកបរ"),
            correctIndex = 0,
            explanation = "កំណត់បង្ហាញជាលិខិតផ្ទៃក្នុងដ៏សំខាន់សម្រាប់មន្ត្រី/ប្រធានអង្គភាពជម្រាបជូនព័ត៌មានសង្ខេប វិភាគជម្រើស និងសុំចំណារសម្រេចពីថ្នាក់ដឹកនាំ។",
            reference = "បច្ចេកទេសតាក់តែងលិខិតរដ្ឋបាល",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_adm_12",
            category = ExamCategory.ADMINISTRATION,
            question = "នៅក្នុងលិខិតរដ្ឋបាលផ្លូវការ តើផ្នែក «កម្មវត្ថុ» មានតួនាទីអ្វី?",
            options = listOf(
                "សង្ខេបខ្លឹមសារគោលបំណងសំខាន់នៃលិខិតឱ្យខ្លី ច្បាស់ និងងាយយល់ភ្លាមៗ",
                "រាយឈ្មោះមន្ត្រីទាំងអស់ក្នុងក្រសួង",
                "ដាក់អាសយដ្ឋានផ្ទះរបស់អ្នកសរសេរ",
                "ជំនួសហត្ថលេខារបស់ប្រធានស្ថាប័ន"
            ),
            correctIndex = 0,
            explanation = "កម្មវត្ថុ (Subject) ជួយឱ្យអ្នកអាន និងថ្នាក់ដឹកនាំយល់ភ្លាមៗអំពីប្រធានបទ និងគោលបំណងនៃលិខិត មុននឹងអានសេចក្តីលម្អិត។",
            reference = "សៀវភៅណែនាំលិខិតរដ្ឋបាល",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_adm_13",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «វិសហមជ្ឈការ» (Deconcentration) ខុសពី «វិមជ្ឈការ» (Decentralization) ត្រង់ចំណុចណា?",
            options = listOf(
                "វិសហមជ្ឈការជាការផ្ទេរមុខងារពីក្រសួងកណ្តាលទៅអង្គភាពក្រោមឱវាទរបស់ខ្លួននៅមូលដ្ឋាន ដោយនៅស្ថិតក្រោមអំណាចឋានានុក្រមក្រសួង",
                "វិសហមជ្ឈការជាការលុបចោលក្រសួងកណ្តាលទាំងអស់",
                "វិសហមជ្ឈការអនុវត្តតែក្នុងវិស័យឯកជន",
                "គ្មានភាពខុសគ្នាទាល់តែសោះ"
            ),
            correctIndex = 0,
            explanation = "វិសហមជ្ឈការជាការប្រគល់សិទ្ធិអំណាចក្នុងប្រព័ន្ធឋានានុក្រមដូចគ្នា (ឧ. ក្រសួង -> មន្ទីរខេត្ត) ចំណែកវិមជ្ឈការជាការផ្ទេរអំណាចទៅក្រុមប្រឹក្សាជាប់ឆ្នោតថ្នាក់ក្រោមជាតិ។",
            reference = "នីតិរដ្ឋបាល និងកំណែទម្រង់ D&D",
            difficulty = QuestionDifficulty.HARD
        ),
        ExamQuestion(
            id = "q_adm_14",
            category = ExamCategory.ADMINISTRATION,
            question = "តើរដ្ឋបាលថ្នាក់ក្រោមជាតិនៅកម្ពុជា បែងចែកជាប៉ុន្មានថ្នាក់?",
            options = listOf(
                "២ ថ្នាក់ (រាជធានី-ខេត្ត និងឃុំ-សង្កាត់)",
                "៣ ថ្នាក់ (រាជធានី-ខេត្ត, ក្រុង-ស្រុក-ខណ្ឌ, និងឃុំ-សង្កាត់)",
                "៤ ថ្នាក់ (រាប់បញ្ចូលទាំងភូមិជាថ្នាក់រដ្ឋបាលស្វ័យ័ត)",
                "១ ថ្នាក់តែប៉ុណ្ណោះ"
            ),
            correctIndex = 1,
            explanation = "រដ្ឋបាលថ្នាក់ក្រោមជាតិមាន ៣ ថ្នាក់ គឺ (១) រាជធានី-ខេត្ត (២) ក្រុង-ស្រុក-ខណ្ឌ និង (៣) ឃុំ-សង្កាត់ (ចំណែកភូមិជាចំណុះឃុំ-សង្កាត់)។",
            reference = "ច្បាប់គ្រប់គ្រងរដ្ឋបាលថ្នាក់ក្រោមជាតិ",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_adm_15",
            category = ExamCategory.ADMINISTRATION,
            question = "តើគោលការណ៍ «SMART» ក្នុងការកំណត់គោលដៅផែនការប្រតិបត្តិប្រចាំឆ្នាំ (AOP) តំណាងឱ្យពាក្យអ្វីខ្លះ?",
            options = listOf(
                "Specific, Measurable, Achievable, Relevant, Time-bound",
                "Simple, Modern, Active, Rapid, Technical",
                "Safe, Managed, Audited, Reported, Tested",
                "Strong, Major, Accurate, Ready, Transparent"
            ),
            correctIndex = 0,
            explanation = "គោលដៅ SMART ត្រូវមានលក្ខណៈ ជាក់លាក់ (Specific), អាចវាស់វែងបាន (Measurable), អាចសម្រេចបាន (Achievable), ពាក់ព័ន្ធ (Relevant) និងមានពេលវេលាកំណត់ (Time-bound)។",
            reference = "ការគ្រប់គ្រងគម្រោង និងផែនការរដ្ឋបាល",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_adm_16",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «សេចក្តីសម្រេច» (Decision) ក្នុងរដ្ឋបាលសាធារណៈ ច្រើនត្រូវបានប្រើសម្រាប់គោលបំណងអ្វី?",
            options = listOf(
                "បង្កើតគណៈកម្មការ ក្រុមការងារ ចាត់តាំងភារកិច្ច ឬសម្រេចលើកិច្ចការរដ្ឋបាលជាក់លាក់",
                "ប្រកាសឱ្យប្រើច្បាប់របស់រដ្ឋសភា",
                "កែប្រែមាត្រារដ្ឋធម្មនុញ្ញ",
                "សរសេរសំណើសុំច្បាប់ឈប់សម្រាកផ្ទាល់ខ្លួន"
            ),
            correctIndex = 0,
            explanation = "សេចក្តីសម្រេចជាលិខិតរដ្ឋបាលដែលចេញដោយរាជរដ្ឋាភិបាល រដ្ឋមន្ត្រី ឬអភិបាលរាជធានី-ខេត្ត ដើម្បីចាត់តាំងក្រុមការងារ ឬសម្រេចលើករណីជាក់លាក់។",
            reference = "នីតិរដ្ឋបាលកម្ពុជា",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_adm_17",
            category = ExamCategory.ADMINISTRATION,
            question = "ក្នុងការគ្រប់គ្រងពេលវេលាតាមតារាង Eisenhower Matrix តើកិច្ចការដែល «សំខាន់ និងបន្ទាន់» (Urgent & Important) ត្រូវចាត់ចែងដូចម្តេច?",
            options = listOf(
                "អនុវត្តភ្លាមៗជាអាទិភាពទី១",
                "ពន្យារពេលទៅខែក្រោយ",
                "បោះបង់ចោលមិនបាច់ធ្វើ",
                "ទុកចោលរង់ចាំការប្រជុំបន្ទាប់"
            ),
            correctIndex = 0,
            explanation = "តាម Eisenhower Matrix៖ សំខាន់+បន្ទាន់ -> ធ្វើភ្លាម, សំខាន់+មិនទាន់បន្ទាន់ -> រៀបកាលវិភាគ, មិនសំខាន់+បន្ទាន់ -> ផ្ទេរភារកិច្ច, មិនសំខាន់+មិនបន្ទាន់ -> កាត់បន្ថយ/លុបចោល។",
            reference = "ជំនាញគ្រប់គ្រងការិយាល័យ និងពេលវេលា",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_adm_18",
            category = ExamCategory.ADMINISTRATION,
            question = "តើអ្វីជាតួនាទីរបស់ផ្នែក «យោង» (Reference) នៅក្នុងលិខិតរដ្ឋបាលផ្លូវការ?",
            options = listOf(
                "បង្ហាញមូលដ្ឋានច្បាប់ បទដ្ឋានគតិយុត្ត ឬលិខិតមុនៗដែលជាសំអាងក្នុងការចេញលិខិតថ្មី",
                "បញ្ជាក់តម្លៃបោះពុម្ពលិខិត",
                "បង្ហាញឈ្មោះអ្នកវាយអត្ថបទ",
                "ដាក់សេចក្តីថ្លែងអំណរគុណ"
            ),
            correctIndex = 0,
            explanation = "ផ្នែក «យោង» បញ្ជាក់ពីភាពស្របច្បាប់ និងប្រភពទំនាក់ទំនងនៃលិខិត ដោយរៀបតាមលំដាប់ឋានានុក្រមច្បាប់ ឬលំដាប់កាលបរិច្ឆេទ។",
            reference = "ក្បួនតាក់តែងលិខិតរដ្ឋបាល",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_adm_19",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «កន្លែងទទួល» (Distribution / CC) នៅខាងក្រោមឆ្វេងនៃលិខិតរដ្ឋបាល មានប្រយោជន៍អ្វី?",
            options = listOf(
                "បញ្ជាក់ស្ថាប័ន ឬបុគ្គលពាក់ព័ន្ធដែលត្រូវទទួលច្បាប់ចម្លងសម្រាប់ជ្រាប សហការអនុវត្ត និងតម្កល់ឯកសារ",
                "បង្ហាញលេខទូរស័ព្ទផ្ទាល់ខ្លួនរបស់អ្នកសរសេរ",
                "កំណត់ម៉ោងធ្វើការរបស់ស្ថាប័ន",
                "រាយឈ្មោះប្រជាពលរដ្ឋក្នុងឃុំ"
            ),
            correctIndex = 0,
            explanation = "ផ្នែក «កន្លែងទទួល» រាយបញ្ជីអង្គភាពដែលត្រូវចម្លងជូនដំណឹង ដូចជា «ដើម្បីជ្រាប», «ដើម្បីមុខការ», និង «ឯកសារ-កាលប្បវត្តិ»។",
            reference = "ស្តង់ដារលិខិតរដ្ឋបាលកម្ពុជា",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_adm_20",
            category = ExamCategory.ADMINISTRATION,
            question = "តើគោលការណ៍ «ការទទួលខុសត្រូវលើលទ្ធផល» (Results-Based Management - RBM) ផ្តោតលើអ្វីជាសំខាន់?",
            options = listOf(
                "ផ្តោតលើលទ្ធផល និងផលជះជាក់ស្តែងដែលប្រជាពលរដ្ឋទទួលបាន ជាជាងគ្រាន់តែរាប់ចំនួនសកម្មភាព",
                "ផ្តោតតែលើការចំណាយថវិកាឱ្យអស់ត្រឹមចុងឆ្នាំ",
                "ផ្តោតតែលើចំនួនការប្រជុំប្រចាំខែ",
                "មិនចាំបាច់មានការតាមដាន និងវាយតម្លៃទេ"
            ),
            correctIndex = 0,
            explanation = "ការគ្រប់គ្រងផ្អែកលើលទ្ធផល (RBM) ភ្ជាប់ធនធាន និងសកម្មភាពទៅនឹងលទ្ធផលរំពឹងទុក (Outputs & Outcomes) ដើម្បីធានាប្រសិទ្ធភាពសេវាសាធារណៈ។",
            reference = "ការគ្រប់គ្រងរដ្ឋបាលសាធារណៈទំនើប",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_adm_21",
            category = ExamCategory.ADMINISTRATION,
            question = "តើការដាក់ «សញ្ញាហត្ថលេខាត្រួតពិនិត្យ» (Paraphe / Initials) របស់មន្ត្រីជំនាញលើលិខិតមុនដាក់ជូនថ្នាក់ដឹកនាំចុះហត្ថលេខា បង្ហាញពីអ្វី?",
            options = listOf(
                "ការទទួលខុសត្រូវថាបានត្រួតពិនិត្យខ្លឹមសារ ទម្រង់ និងភាពត្រឹមត្រូវតាមច្បាប់រួចរាល់",
                "ការជំទាស់មិនយល់ព្រមលើលិខិត",
                "ការលុបចោលលិខិតនោះ",
                "ការផ្ទេរសិទ្ធិចុះហត្ថលេខាជំនួសរដ្ឋមន្ត្រី"
            ),
            correctIndex = 0,
            explanation = "Paraphe ជាហត្ថលេខាសង្ខេបតាមឋានានុក្រម (អ្នករៀបចំ ប្រធានការិយាល័យ ប្រធាននាយកដ្ឋាន...) ដើម្បីបញ្ជាក់ការត្រួតពិនិត្យ និងគណនេយ្យភាពមុនថ្នាក់ដឹកនាំចុះហត្ថលេខាផ្លូវការ។",
            reference = "នីតិវិធីរដ្ឋបាលការិយាល័យ",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_adm_22",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «សេវាសាធារណៈ» (Public Service) មានលក្ខណៈសំខាន់ ៣ យ៉ាងអ្វីខ្លះ តាមទ្រឹស្តីនីតិរដ្ឋបាល?",
            options = listOf(
                "និរន្តរភាព (Continuity), សមភាព (Equality), និងការសម្របខ្លួន (Adaptability)",
                "ប្រាក់ចំណេញខ្ពស់ ភាពសម្ងាត់ និងការផ្តាច់មុខឯកជន",
                "ការប្រកួតប្រជែងតម្លៃ ការផ្សព្វផ្សាយពាណិជ្ជកម្ម និងភាគហ៊ុន",
                "ភាពយឺតយ៉ាវ ការរើសអើង និងការផ្លាស់ប្តូរតាមអំពើចិត្ត"
            ),
            correctIndex = 0,
            explanation = "ច្បាប់គ្រឹះទាំង ៣ នៃសេវាសាធារណៈ (Lois de Rolland) គឺ និរន្តរភាព (មិនត្រូវផ្អាកដោយគ្មានហេតុផល), សមភាព (ប្រជាពលរដ្ឋទទួលបានស្មើគ្នា) និងការសម្របខ្លួនតាមការវិវត្តសង្គម។",
            reference = "ទ្រឹស្តីនីតិរដ្ឋបាលសាធារណៈ",
            difficulty = QuestionDifficulty.HARD
        ),
        ExamQuestion(
            id = "q_adm_23",
            category = ExamCategory.ADMINISTRATION,
            question = "នៅពេលប្រជាពលរដ្ឋមកទទួលសេវារដ្ឋបាល ហើយមានការមិនពេញចិត្ត ឬសួរនាំដោយកំហឹង តើមន្ត្រីសាធារណៈគួរប្រកាន់ឥរិយាបថយ៉ាងណា?",
            options = listOf(
                "រក្សាភាពស្ងប់ស្ងាត់ ស្តាប់ដោយយកចិត្តទុកដាក់ និយាយសុភាពរាបសារ និងពន្យល់នីតិវិធីដោយច្បាស់លាស់",
                "តបតដោយសំឡេងខ្លាំងៗវិញភ្លាម",
                "បដិសេធមិនព្រមនិយាយជាមួយប្រជាពលរដ្ឋ",
                "ដើរចេញពីតុការងារដោយមិនផ្តល់ដំណោះស្រាយ"
            ),
            correctIndex = 0,
            explanation = "ក្រមសីលធម៌វិជ្ជាជីវៈ និងគុណភាពសេវាសាធារណៈតម្រូវឱ្យមន្ត្រីប្រកាន់ភាពអត់ធ្មត់ ទន់ភ្លន់ តែម៉ឺងម៉ាត់តាមច្បាប់ និងជួយដោះស្រាយបញ្ហាជូនពលរដ្ឋ។",
            reference = "ជំនាញទំនាក់ទំនង និងការផ្តល់សេវាសាធារណៈ",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_adm_24",
            category = ExamCategory.ADMINISTRATION,
            question = "តើការតម្កល់ឯកសារក្នុង «បណ្ណសារ» (Archiving) ត្រូវរៀបចំតាមលក្ខណៈវិនិច្ឆ័យសំខាន់អ្វីខ្លះ?",
            options = listOf(
                "តាមប្រភេទឯកសារ លេខកូដ កាលបរិច្ឆេទ និងកម្រិតសម្ងាត់ ដើម្បីងាយស្រួលស្វែងរក និងការពារការខូចខាត",
                "គរទុកចម្រុះគ្នានៅកន្លែងតែមួយដោយគ្មានផ្លាកសម្គាល់",
                "ដុតបំផ្លាញចោលរៀងរាល់ចុងខែ",
                "រក្សាទុកតែឯកសារដែលមានពណ៌ស្អាត"
            ),
            correctIndex = 0,
            explanation = "ការគ្រប់គ្រងបណ្ណសារប្រកបដោយស្តង់ដារជួយរក្សាភស្តុតាងប្រវត្តិសាស្ត្រ និងផ្លូវច្បាប់ ព្រមទាំងចំណេញពេលវេលាក្នុងការស្វែងរកឯកសារឡើងវិញ។",
            reference = "ច្បាប់ស្តីពីបណ្ណសារជាតិ",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_adm_25",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «បទបញ្ជាផ្ទៃក្នុង» របស់អង្គភាពរដ្ឋបាលមួយ មានតួនាទីសំខាន់អ្វី?",
            options = listOf(
                "កំណត់របៀបរបបការងារ ម៉ោងរដ្ឋបាល វិន័យ ការទំនាក់ទំនងផ្ទៃក្នុង និងសណ្តាប់ធ្នាប់ការិយាល័យ",
                "ជំនួសរដ្ឋធម្មនុញ្ញជាតិ",
                "កំណត់អត្រាពន្ធគយទូទាំងប្រទេស",
                "ចេញប័ណ្ណកម្មសិទ្ធិដីធ្លី"
            ),
            correctIndex = 0,
            explanation = "បទបញ្ជាផ្ទៃក្នុងធានាឱ្យមន្ត្រីទាំងអស់អនុវត្តការងារប្រកបដោយសណ្តាប់ធ្នាប់ វិន័យ ឯកភាព និងគោរពម៉ោងរដ្ឋបាលត្រឹមត្រូវ។",
            reference = "ការគ្រប់គ្រងអង្គភាពរដ្ឋបាល",
            difficulty = QuestionDifficulty.EASY
        )
    )

    val logicIqExtra: List<ExamQuestion> = listOf(
        ExamQuestion(
            id = "q_iq_11",
            category = ExamCategory.LOGIC_IQ,
            question = "រកលេខបន្ទាប់ក្នុងលំដាប់ខាងក្រោម៖ ១, ១, ២, ៣, ៥, ៨, ១៣, ២១, ...?",
            options = listOf("២៩", "៣២", "៣៤", "៣៦"),
            correctIndex = 2,
            explanation = "នេះជាលំដាប់ Fibonacci ដែលតួនីមួយៗស្មើនឹងផលបូកនៃ ២ តួមុន៖ ១៣ + ២១ = ៣៤។",
            reference = "តក្កវិទ្យាលំដាប់ Fibonacci",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_iq_12",
            category = ExamCategory.LOGIC_IQ,
            question = "រថយន្តបំពេញបេសកកម្មមួយបើកបរក្នុងល្បឿនមធ្យម ៦០ គ.ម/ម៉ោង។ តើត្រូវការរយៈពេលប៉ុន្មានដើម្បីធ្វើដំណើរចម្ងាយ ២១០ គីឡូម៉ែត្រ?",
            options = listOf("៣ ម៉ោង", "៣ ម៉ោង ៣០ នាទី", "៤ ម៉ោង", "៤ ម៉ោង ៣០ នាទី"),
            correctIndex = 1,
            explanation = "រយៈពេល = ចម្ងាយ ÷ ល្បឿន = ២១០ ÷ ៦០ = ៣.៥ ម៉ោង ស្មើនឹង ៣ ម៉ោង ៣០ នាទី។",
            reference = "គណិតវិទ្យាចម្ងាយ-ល្បឿន-ពេល",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_iq_13",
            category = ExamCategory.LOGIC_IQ,
            question = "ប្រសិនបើ A អាចបញ្ចប់របាយការណ៍មួយក្នុងរយៈពេល ៦ ម៉ោង ហើយ B អាចបញ្ចប់របាយការណ៍ដូចគ្នាក្នុងរយៈពេល ៣ ម៉ោង តើបើ A និង B ធ្វើរួមគ្នា ត្រូវការរយៈពេលប៉ុន្មានម៉ោង?",
            options = listOf("១.៥ ម៉ោង", "២ ម៉ោង", "២.៥ ម៉ោង", "៤.៥ ម៉ោង"),
            correctIndex = 1,
            explanation = "ក្នុង ១ ម៉ោង A ធ្វើបាន 1/6 និង B ធ្វើបាន 1/3។ រួមគ្នាក្នុង ១ ម៉ោង = 1/6 + 1/3 = 3/6 = 1/2 នៃការងារ។ ដូច្នេះធ្វើចប់ក្នុង ២ ម៉ោង។",
            reference = "គណិតវិទ្យាអត្រាការងាររួម",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_iq_14",
            category = ExamCategory.LOGIC_IQ,
            question = "រកលេខបន្ទាប់ក្នុងលំដាប់៖ ១, ៤, ៩, ១៦, ២៥, ៣៦, ...?",
            options = listOf("៤២", "៤៧", "៤៩", "៥២"),
            correctIndex = 2,
            explanation = "លំដាប់នេះជាការ៉េនៃចំនួនគត់៖ 1², 2², 3², 4², 5², 6², ដូច្នេះតួបន្ទាប់គឺ 7² = ៤៩។",
            reference = "លំដាប់ការ៉េ",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_iq_15",
            category = ExamCategory.LOGIC_IQ,
            question = "តម្លៃសម្ភារៈការិយាល័យមួយឡើងថ្លៃ ២០% ពី ៥០,០០០ រៀល ហើយបន្ទាប់មកត្រូវបានបញ្ចុះតម្លៃ ១០% ពីតម្លៃថ្មី។ តើតម្លៃចុងក្រោយស្មើនឹងប៉ុន្មានរៀល?",
            options = listOf("៥០,០០០ រៀល", "៥៤,០០០ រៀល", "៥៥,០០០ រៀល", "៥៦,០០០ រៀល"),
            correctIndex = 1,
            explanation = "ឡើង ២០%៖ ៥០,០០០ × ១.២០ = ៦០,០០០ រៀល។ បញ្ចុះ ១០% ពី ៦០,០០០៖ ៦០,០០០ × ០.៩០ = ៥៤,០០០ រៀល។",
            reference = "ភាគរយបន្តបន្ទាប់",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_iq_16",
            category = ExamCategory.LOGIC_IQ,
            question = "ក្នុងចំណោមបេក្ខជន ៥០ នាក់៖ ៣០ នាក់ចេះភាសាអង់គ្លេស ២៥ នាក់ចេះកុំព្យូទ័រ និង ១០ នាក់ចេះទាំងពីរ។ តើមានបេក្ខជនប៉ុន្មាននាក់ដែលមិនចេះទាំងអង់គ្លេស និងកុំព្យូទ័រ?",
            options = listOf("៥ នាក់", "១០ នាក់", "១៥ នាក់", "០ នាក់"),
            correctIndex = 0,
            explanation = "អ្នកចេះយ៉ាងតិចមួយ = ៣០ + ២៥ - ១០ = ៤៥ នាក់។ ដូច្នេះអ្នកមិនចេះទាំងពីរ = ៥០ - ៤៥ = ៥ នាក់។",
            reference = "សំណុំ និងដ្យាក្រាម Venn",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_iq_17",
            category = ExamCategory.LOGIC_IQ,
            question = "សេចក្តីថ្លែងការណ៍៖ «បើឯកសារមានត្រា និងហត្ថលេខាត្រឹមត្រូវ នោះឯកសារមានសុពលភាព»។ ប្រសិនបើឯកសារមួយ «មិនមានសុពលភាព» តើសេចក្តីសន្និដ្ឋានណាត្រឹមត្រូវ?",
            options = listOf(
                "ឯកសារនោះខ្វះត្រា ឬខ្វះហត្ថលេខាត្រឹមត្រូវ ឬខ្វះទាំងពីរ",
                "ឯកសារនោះប្រាកដជាមានត្រា និងហត្ថលេខាត្រឹមត្រូវ",
                "ឯកសារនោះត្រូវតែជាឯកសារឌីជីថល",
                "មិនអាចសន្និដ្ឋានអ្វីបានឡើយ"
            ),
            correctIndex = 0,
            explanation = "តាមច្បាប់ Contrapositive (P -> Q ស្មើនឹង ¬Q -> ¬P)៖ បើមិនមានសុពលភាព នោះលក្ខខណ្ឌ «មានត្រា និងហត្ថលេខាត្រឹមត្រូវ» មិនត្រូវបានបំពេញទេ។",
            reference = "តក្កវិទ្យាសំណើ (Propositional Logic)",
            difficulty = QuestionDifficulty.HARD
        ),
        ExamQuestion(
            id = "q_iq_18",
            category = ExamCategory.LOGIC_IQ,
            question = "រកលេខដែលបាត់ក្នុងលំដាប់ឆ្លាស់៖ ៥, ១០, ៨, ១៦, ១៤, ២៨, [ ? ]",
            options = listOf("២៤", "២៦", "៣០", "៥៦"),
            correctIndex = 1,
            explanation = "លំនាំឆ្លាស់គ្នាគឺ ×២ រួច -២៖ ៥×២=១០, ១០-២=៨, ៨×២=១៦, ១៦-២=១៤, ១៤×២=២៨ ដូច្នេះ ២៨-២ = ២៦។",
            reference = "លំដាប់លេខឆ្លាស់",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_iq_19",
            category = ExamCategory.LOGIC_IQ,
            question = "អង្គប្រជុំមួយចាប់ផ្តើមនៅម៉ោង ៨:៤៥ ព្រឹក និងបញ្ចប់នៅម៉ោង ១១:២០ ព្រឹក។ តើអង្គប្រជុំមានរយៈពេលប៉ុន្មាន?",
            options = listOf("២ ម៉ោង ២៥ នាទី", "២ ម៉ោង ៣៥ នាទី", "២ ម៉ោង ៤៥ នាទី", "៣ ម៉ោង ៣៥ នាទី"),
            correctIndex = 1,
            explanation = "ពី ៨:៤៥ ដល់ ១០:៤៥ = ២ ម៉ោង។ ពី ១០:៤៥ ដល់ ១១:២០ = ១៥ + ២០ = ៣៥ នាទី។ សរុប = ២ ម៉ោង ៣៥ នាទី។",
            reference = "ការគណនាពេលវេលា",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_iq_20",
            category = ExamCategory.LOGIC_IQ,
            question = "ដីសាធារណៈមួយកន្លែងមានផ្ទៃក្រឡា ២.៥ ហិកតា។ តើវាស្មើនឹងប៉ុន្មានម៉ែត្រការ៉េ?",
            options = listOf("២,៥០០ ម៉ែត្រការ៉េ", "២៥,០០០ ម៉ែត្រការ៉េ", "២៥០,០០០ ម៉ែត្រការ៉េ", "២៥០ ម៉ែត្រការ៉េ"),
            correctIndex = 1,
            explanation = "១ ហិកតា = ១០,០០០ ម៉ែត្រការ៉េ។ ដូច្នេះ ២.៥ ហិកតា = ២.៥ × ១០,០០០ = ២៥,០០០ ម៉ែត្រការ៉េ។",
            reference = "ការបំប្លែងខ្នាតផ្ទៃក្រឡា",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_iq_21",
            category = ExamCategory.LOGIC_IQ,
            question = "បច្ចុប្បន្នអាយុរបស់ ដារ៉ា ធំជាងអាយុរបស់ បុប្ផា ៦ ឆ្នាំ។ ផលបូកអាយុអ្នកទាំងពីរស្មើនឹង ៥៤ ឆ្នាំ។ តើ ដារ៉ា មានអាយុប៉ុន្មានឆ្នាំ?",
            options = listOf("២៤ ឆ្នាំ", "២៧ ឆ្នាំ", "៣០ ឆ្នាំ", "៣២ ឆ្នាំ"),
            correctIndex = 2,
            explanation = "តាងអាយុ បុប្ផា = x, អាយុ ដារ៉ា = x + 6។ 2x + 6 = 54 => 2x = 48 => x = 24។ ដូច្នេះអាយុ ដារ៉ា = 24 + 6 = ៣០ ឆ្នាំ។",
            reference = "សមីការដឺក្រេទី១",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_iq_22",
            category = ExamCategory.LOGIC_IQ,
            question = "រកលេខបន្ទាប់ក្នុងលំដាប់៖ ២, ៣, ៥, ៧, ១១, ១៣, ១៧, ...?",
            options = listOf("១៨", "១៩", "២១", "២៣"),
            correctIndex = 1,
            explanation = "នេះជាលំដាប់ចំនួនបឋម (Prime Numbers) ដែលចែកដាច់តែនឹង ១ និងខ្លួនឯង។ ចំនួនបឋមបន្ទាប់ពី ១៧ គឺ ១៩។",
            reference = "លំដាប់ចំនួនបឋម",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_iq_23",
            category = ExamCategory.LOGIC_IQ,
            question = "ប្រសិនបើវិញ្ញាសាប្រឡងមាន ៥០ សំណួរ ហើយបេក្ខជនម្នាក់ឆ្លើយត្រូវ ៣៨ សំណួរ តើគាត់ទទួលបានពិន្ទុប៉ុន្មានភាគរយ?",
            options = listOf("៧២%", "៧៤%", "៧៦%", "៧៨%"),
            correctIndex = 2,
            explanation = "ភាគរយ = (៣៨ ÷ ៥០) × ១០០% = ៣៨ × ២ = ៧៦%។",
            reference = "ការគណនាពិន្ទុភាគរយ",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_iq_24",
            category = ExamCategory.LOGIC_IQ,
            question = "ថវិកា ១២០ លានរៀល ត្រូវបែងចែកដល់ការិយាល័យ A, B, និង C តាមសមាមាត្រ ២ : ៣ : ៥។ តើការិយាល័យ C ទទួលបានប៉ុន្មានលានរៀល?",
            options = listOf("២៤ លានរៀល", "៣៦ លានរៀល", "៥០ លានរៀល", "៦០ លានរៀល"),
            correctIndex = 3,
            explanation = "ចំណែកសរុប = ២ + ៣ + ៥ = ១០ ចំណែក។ ការិយាល័យ C ទទួលបាន (៥ ÷ ១០) × ១២០ = ៦០ លានរៀល។",
            reference = "សមាមាត្របែងចែកថវិកា",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_iq_25",
            category = ExamCategory.LOGIC_IQ,
            question = "តើពាក្យណាដែលបំពេញទំនាក់ទំនងប្រៀបធៀបបានត្រឹមត្រូវ? «រដ្ឋសភា : ច្បាប់ :: នាយករដ្ឋមន្ត្រី : [ ? ]»",
            options = listOf("អនុក្រឹត្យ", "ព្រះរាជក្រឹត្យ", "សាលក្រម", "ដីកាឃុំខ្លួន"),
            correctIndex = 0,
            explanation = "រដ្ឋសភាជាអ្នកអនុម័ត «ច្បាប់» ដូចគ្នានឹងនាយករដ្ឋមន្ត្រីជាអ្នកចុះហត្ថលេខាចេញ «អនុក្រឹត្យ»។",
            reference = "តក្កវិទ្យាប្រៀបធៀប (Analogy)",
            difficulty = QuestionDifficulty.MEDIUM
        )
    )
}
