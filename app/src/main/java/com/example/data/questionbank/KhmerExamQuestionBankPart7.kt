package com.example.data.questionbank

import com.example.data.model.ExamCategory
import com.example.data.model.ExamQuestion
import com.example.data.model.QuestionDifficulty

internal object KhmerExamQuestionBankPart7 {

    val logicIqExtra2: List<ExamQuestion> = listOf(
        ExamQuestion(
            id = "q_iq_26",
            category = ExamCategory.LOGIC_IQ,
            question = "រកលេខបន្ទាប់ក្នុងលំដាប់៖ 3, 7, 15, 31, 63, ?",
            options = listOf("95", "115", "127", "129"),
            correctIndex = 2,
            explanation = "គំរូលំដាប់គឺ គុណ ២ បូក ១ (3×2+1=7, 7×2+1=15, 15×2+1=31, 31×2+1=63, 63×2+1=127)។",
            reference = "តក្កវិទ្យាលំដាប់លេខ",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_iq_27",
            category = ExamCategory.LOGIC_IQ,
            question = "បើមន្ត្រី ៤ នាក់អាចពិនិត្យសំណុំឯកសារ ៨០ ឈុតចប់ក្នុងរយៈពេល ២ ម៉ោង តើមន្ត្រី ៦ នាក់ត្រូវការរយៈពេលប៉ុន្មានម៉ោងដើម្បីពិនិត្យ ១២០ ឈុត (ក្នុងល្បឿនដូចគ្នា)?",
            options = listOf("១ ម៉ោង", "២ ម៉ោង", "៣ ម៉ោង", "៤ ម៉ោង"),
            correctIndex = 1,
            explanation = "មន្ត្រី ១ នាក់ពិនិត្យបាន ៨០ ÷ (៤×២) = ១០ ឈុត/ម៉ោង។ ដូច្នេះ ៦ នាក់ពិនិត្យបាន ៦០ ឈុត/ម៉ោង → ១២០ ÷ ៦០ = ២ ម៉ោង។",
            reference = "គណិតវិទ្យាអត្រាការងារ",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_iq_28",
            category = ExamCategory.LOGIC_IQ,
            question = "ទំនិញមួយមានតម្លៃដើម ២០០.០០០ រៀល ត្រូវបានបញ្ចុះតម្លៃ ១៥%។ តើតម្លៃលក់ក្រោយបញ្ចុះគឺប៉ុន្មានរៀល?",
            options = listOf("១៦០.០០០ រៀល", "១៧០.០០០ រៀល", "១៧៥.០០០ រៀល", "១៨៥.០០០ រៀល"),
            correctIndex = 1,
            explanation = "១៥% នៃ ២០០.០០០ = ៣០.០០០ រៀល។ តម្លៃក្រោយបញ្ចុះ = ២០០.០០០ - ៣០.០០០ = ១៧០.០០០ រៀល។",
            reference = "គណិតវិទ្យាភាគរយ",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_iq_29",
            category = ExamCategory.LOGIC_IQ,
            question = "សន្និដ្ឋានតក្កវិទ្យា៖ «គ្រប់មន្ត្រីទាំងអស់នៅការិយាល័យ ក សុទ្ធតែចេះប្រើ Excel។ សុខាជាមន្ត្រីនៅការិយាល័យ ក។» តើសេចក្តីសន្និដ្ឋានណាមួយត្រឹមត្រូវប្រាកដ?",
            options = listOf(
                "សុខាចេះប្រើ Excel",
                "អ្នកចេះប្រើ Excel ទាំងអស់សុទ្ធតែធ្វើការនៅការិយាល័យ ក",
                "សុខាជាប្រធានការិយាល័យ ក",
                "សុខាមិនចេះប្រើ Word ទេ"
            ),
            correctIndex = 0,
            explanation = "តាមតក្កវិទ្យាអនុមានរួម (Syllogism) បើសមាជិកទាំងអស់នៃសំណុំ ក មានលក្ខណៈ ខ ហើយសុខាជាសមាជិកនៃ ក នោះសុខាប្រាកដជាមានលក្ខណៈ ខ។",
            reference = "តក្កវិទ្យាអនុមាន (Deductive Reasoning)",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_iq_30",
            category = ExamCategory.LOGIC_IQ,
            question = "រកលេខបន្ទាប់ក្នុងលំដាប់៖ 2, 6, 12, 20, 30, ?",
            options = listOf("38", "40", "42", "44"),
            correctIndex = 2,
            explanation = "គម្លាតកើនឡើង +4, +6, +8, +10, +12 ដូច្នេះ 30 + 12 = 42 (ឬ 1×2, 2×3, 3×4, 4×5, 5×6, 6×7 = 42)។",
            reference = "តក្កវិទ្យាលំដាប់លេខ",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_iq_31",
            category = ExamCategory.LOGIC_IQ,
            question = "បើថ្ងៃនេះជាថ្ងៃ «ពុធ» តើ ១០០ ថ្ងៃក្រោយនឹងត្រូវនឹងថ្ងៃអ្វី?",
            options = listOf("ថ្ងៃព្រហស្បតិ៍", "ថ្ងៃសុក្រ", "ថ្ងៃសៅរ៍", "ថ្ងៃអាទិត្យ"),
            correctIndex = 1,
            explanation = "១០០ ÷ ៧ = ១៤ សប្តាហ៍ សល់ ២ ថ្ងៃ។ រាប់បន្តពីថ្ងៃពុធ ២ ថ្ងៃ (ព្រហស្បតិ៍, សុក្រ) → ថ្ងៃសុក្រ។",
            reference = "គណិតវិទ្យាប្រតិទិន (Modulo 7)",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_iq_32",
            category = ExamCategory.LOGIC_IQ,
            question = "ផលបូកអាយុរបស់ឪពុក និងកូនគឺ ៥៦ ឆ្នាំ។ ឪពុកមានអាយុច្រើនជាងកូន ២៨ ឆ្នាំ។ តើកូនមានអាយុប៉ុន្មានឆ្នាំ?",
            options = listOf("១២ ឆ្នាំ", "១៤ ឆ្នាំ", "១៦ ឆ្នាំ", "១៨ ឆ្នាំ"),
            correctIndex = 1,
            explanation = "តាងអាយុកូន = x នោះអាយុឪពុក = x + 28 → 2x + 28 = 56 → 2x = 28 → x = 14 ឆ្នាំ។",
            reference = "សមីការអាយុមូលដ្ឋាន",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_iq_33",
            category = ExamCategory.LOGIC_IQ,
            question = "តើពាក្យមួយណាមិនចូលក្រុមជាមួយគេ? (គណិតវិទ្យា, រូបវិទ្យា, គីមីវិទ្យា, កុំព្យូទ័រយួរដៃ)",
            options = listOf("គណិតវិទ្យា", "រូបវិទ្យា", "គីមីវិទ្យា", "កុំព្យូទ័រយួរដៃ"),
            correctIndex = 3,
            explanation = "គណិតវិទ្យា រូបវិទ្យា និងគីមីវិទ្យា ជាមុខវិជ្ជាវិទ្យាសាស្ត្រ ចំណែកកុំព្យូទ័រយួរដៃជាឧបករណ៍អេឡិចត្រូនិក។",
            reference = "ការចាត់ថ្នាក់ពាក្យ (Odd One Out)",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_iq_34",
            category = ExamCategory.LOGIC_IQ,
            question = "រថយន្តមួយបើកបរចម្ងាយ ២១០ គីឡូម៉ែត្រ ក្នុងរយៈពេល ៣ ម៉ោង ៣០ នាទី។ តើល្បឿនមធ្យមរបស់រថយន្តគឺប៉ុន្មាន គ.ម/ម៉ោង?",
            options = listOf("៥៥ គ.ម/ម៉ោង", "៦០ គ.ម/ម៉ោង", "៦៥ គ.ម/ម៉ោង", "៧០ គ.ម/ម៉ោង"),
            correctIndex = 1,
            explanation = "៣ ម៉ោង ៣០ នាទី = ៣,៥ ម៉ោង។ ល្បឿនមធ្យម = ២១០ ÷ ៣,៥ = ៦០ គ.ម/ម៉ោង។",
            reference = "គណិតវិទ្យាល្បឿន និងចម្ងាយ",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_iq_35",
            category = ExamCategory.LOGIC_IQ,
            question = "ក្នុងបន្ទប់ប្រជុំមានមនុស្ស ៦ នាក់ ហើយម្នាក់ៗចាប់ដៃសួរសុខទុក្ខគ្នាទៅវិញទៅមកម្នាក់ម្តងគត់។ តើមានការចាប់ដៃសរុបប៉ុន្មានដង?",
            options = listOf("១២ ដង", "១៥ ដង", "១៨ ដង", "៣០ ដង"),
            correctIndex = 1,
            explanation = "ប្រើរូបមន្តបន្សំ n(n-1)/2 = 6 × 5 ÷ 2 = 15 ដង។",
            reference = "បន្សំ និងតក្កវិទ្យា",
            difficulty = QuestionDifficulty.HARD
        )
    )

    val digitalGovExtra2: List<ExamQuestion> = listOf(
        ExamQuestion(
            id = "q_dig_26",
            category = ExamCategory.DIGITAL_GOV,
            question = "នៅក្នុង Microsoft Excel តើរូបមន្តណាមួយប្រើដើម្បីរាប់ចំនួនក្រឡាដែលបំពេញលក្ខខណ្ឌជាក់លាក់ (ឧ. រាប់ចំនួនបេក្ខជនដែល «ជាប់»)?",
            options = listOf("=SUM()", "=COUNTIF()", "=AVERAGE()", "=MIN()"),
            correctIndex = 1,
            explanation = "រូបមន្ត =COUNTIF(range, criteria) ប្រើសម្រាប់រាប់ចំនួនទិន្នន័យដែលត្រូវតាមលក្ខខណ្ឌកំណត់ មានប្រយោជន៍ខ្លាំងក្នុងការធ្វើរបាយការណ៍ស្ថិតិ។",
            reference = "ជំនាញកុំព្យូទ័រការិយាល័យ (Excel)",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_dig_27",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើផ្លូវកាត់ក្តារចុច (Keyboard Shortcut) ណាដែលប្រើដើម្បីស្វែងរកពាក្យ (Find) ក្នុងឯកសារ Word, Excel ឬ Browser?",
            options = listOf("Ctrl + P", "Ctrl + F", "Ctrl + Z", "Ctrl + N"),
            correctIndex = 1,
            explanation = "Ctrl + F (Find) ជួយស្វែងរកពាក្យ ឬលេខក្នុងឯកសារវែងៗបានរហ័ស។ (Ctrl+P បោះពុម្ព, Ctrl+Z ត្រឡប់ក្រោយ, Ctrl+N បង្កើតឯកសារថ្មី)។",
            reference = "ជំនាញកុំព្យូទ័រការិយាល័យ",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_dig_28",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើប្រភេទឯកសារ «PDF» មានអត្ថប្រយោជន៍សំខាន់អ្វីពេលផ្ញើលិខិតរដ្ឋបាលផ្លូវការតាមអនឡាញ?",
            options = listOf(
                "រក្សាទម្រង់ទំព័រ ពុម្ពអក្សរខ្មែរ (Font) និងប្លង់ឯកសារឱ្យនៅដដែលមិនខូចទ្រង់ទ្រាយពេលបើកលើឧបករណ៍ផ្សេងៗ",
                "អនុញ្ញាតឱ្យអ្នកណាក៏អាចលុបហត្ថលេខាដោយចៃដន្យបាន",
                "បើកបានតែលើម៉ាស៊ីនព្រីនធ័រ",
                "ទំហំធំជាងវីដេអូ"
            ),
            correctIndex = 0,
            explanation = "ការបម្លែងឯកសាររដ្ឋបាលជា PDF មុនពេលផ្ញើការពារបញ្ហាធ្លាក់បន្ទាត់ ឬខូចពុម្ពអក្សរខ្មែរ Unicode។",
            reference = "ការគ្រប់គ្រងឯកសារឌីជីថល",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_dig_29",
            category = ExamCategory.DIGITAL_GOV,
            question = "ក្នុង Microsoft Excel តើរូបមន្ត «VLOOKUP» ឬ «XLOOKUP» ប្រើសម្រាប់កិច្ចការសំខាន់អ្វី?",
            options = listOf(
                "ស្វែងរក និងទាញទិន្នន័យពីតារាងមួយទៀតដោយផ្អែកលើលេខសម្គាល់រួម (ដូចជាលេខអត្តសញ្ញាណប័ណ្ណ ឬលេខកូដបុគ្គលិក)",
                "ប្តូរពណ៌អក្សរដោយស្វ័យប្រវត្តិ",
                "បោះពុម្ពឯកសារជាក្រដាស",
                "លុបសន្លឹកកិច្ចការទាំងអស់"
            ),
            correctIndex = 0,
            explanation = "VLOOKUP/XLOOKUP ជួយមន្ត្រីផ្ទៀងផ្ទាត់ និងផ្គូផ្គងទិន្នន័យរវាងតារាងធំៗបានរហ័ស និងកាត់បន្ថយកំហុសវាយបញ្ចូលដៃ។",
            reference = "ជំនាញ Excel កម្រិតមធ្យម",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_dig_30",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើពុម្ពអក្សរខ្មែរស្តង់ដាផ្លូវការណាមួយដែលត្រូវបានណែនាំឱ្យប្រើក្នុងលិខិតរដ្ឋបាលរាជរដ្ឋាភិបាលកម្ពុជា?",
            options = listOf(
                "Khmer OS Siemreap (ខ្លឹមសារ) និង Khmer OS Muol Light (ចំណងជើង/បាវចនា)",
                "Comic Sans MS",
                "Limon S1 (មិនមែន Unicode)",
                "Arial Black តែម៉្យាង"
            ),
            correctIndex = 0,
            explanation = "ការប្រើពុម្ពអក្សរ Khmer Unicode ស្តង់ដា (Khmer OS Siemreap និង Khmer OS Muol Light) ធានាការអាន-ស្វែងរក និងផ្លាស់ប្តូរឯកសាររដ្ឋបាលបានឯកភាពទូទាំងប្រទេស។",
            reference = "សារាចរណែនាំប្រើប្រាស់ពុម្ពអក្សរខ្មែរ Unicode",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_dig_31",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើការផ្ញើអ៊ីមែលដោយដាក់អាសយដ្ឋានអ្នកទទួលក្នុងប្រអប់ «BCC» (Blind Carbon Copy) មានប្រយោជន៍អ្វី?",
            options = listOf(
                "លាក់បញ្ជីអាសយដ្ឋានអ៊ីមែលអ្នកទទួលផ្សេងទៀតដើម្បីរក្សាភាពឯកជន ពេលផ្ញើសេចក្តីជូនដំណឹងទៅមនុស្សច្រើននាក់",
                "ផ្ញើឯកសារដោយមិនបាច់ភ្ជាប់អ៊ីនធឺណិត",
                "បង្ហាញអ៊ីមែលគ្រប់គ្នាជាសាធារណៈ",
                "លុបអ៊ីមែលដោយស្វ័យប្រវត្តិក្រោយ ១ នាទី"
            ),
            correctIndex = 0,
            explanation = "ប្រើ CC នៅពេលចង់ឱ្យគ្រប់គ្នាឃើញថាអ្នកណាខ្លះទទួលបានអ៊ីមែល និងប្រើ BCC ដើម្បីការពារភាពឯកជនអ៊ីមែលអ្នកទទួល។",
            reference = "ក្រមសីលធម៌ទំនាក់ទំនងអ៊ីមែលការងារ",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_dig_32",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើសញ្ញា «https://» និងរូបមេសោនៅលើអាសយដ្ឋានគេហទំព័រ (URL) បញ្ជាក់អំពីអ្វី?",
            options = listOf(
                "ការតភ្ជាប់រវាងឧបករណ៍អ្នកប្រើ និងគេហទំព័រនោះត្រូវបានអ៊ិនគ្រីប (Encrypted) ដើម្បីការពារការលួចចាប់ទិន្នន័យតាមផ្លូវ",
                "គេហទំព័រនោះមិនចាំបាច់ប្រើអ៊ីនធឺណិត",
                "កុំព្យូទ័រត្រូវបានចាក់សោមិនឱ្យបើក",
                "គេហទំព័រនោះគ្មានមេរោគ ១០០% ជានិច្ច"
            ),
            correctIndex = 0,
            explanation = "HTTPS (HTTP Secure) ប្រើ TLS/SSL ដើម្បីអ៊ិនគ្រីបទិន្នន័យដូចជាពាក្យសម្ងាត់ និងទម្រង់បែបបទ ប៉ុន្តែអ្នកប្រើនៅតែត្រូវពិនិត្យឈ្មោះ Domain ឱ្យត្រឹមត្រូវ។",
            reference = "សុវត្ថិភាពអ៊ីនធឺណិតមូលដ្ឋាន",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_dig_33",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើ «ប្រព័ន្ធទូទាត់បាគង» (Bakong / KHQR) របស់ធនាគារជាតិនៃកម្ពុជា ប្រើបច្ចេកវិទ្យាអ្វី ហើយជួយសេដ្ឋកិច្ចឌីជីថលដូចម្តេច?",
            options = listOf(
                "តភ្ជាប់ធនាគារ និងគ្រឹះស្ថានហិរញ្ញវត្ថុទាំងអស់ឱ្យផ្ទេរប្រាក់-ទូទាត់ឆ្លងធនាគារភ្លាមៗតាម KHQR ដោយមិនគិតថ្លៃ ឬថ្លៃទាប និងជំរុញប្រាក់រៀល",
                "ប្រើបានតែនៅធនាគារតែមួយគត់",
                "តម្រូវឱ្យប្រើតែសែកក្រដាស",
                "ប្រើសម្រាប់តែទិញសំបុត្រកុន"
            ),
            correctIndex = 0,
            explanation = "ប្រព័ន្ធបាគង និងស្តង់ដា KHQR ធ្វើឱ្យកម្ពុជាឈានមុខក្នុងការទូទាត់ឌីជីថលប្រកបដោយបរិយាបន្នហិរញ្ញវត្ថុ និងអាចស្កេនទូទាត់ឆ្លងប្រទេសក្នុងតំបន់។",
            reference = "ធនាគារជាតិនៃកម្ពុជា (NBC)",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_dig_34",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើការប្រើប្រាស់ «បញ្ញាសិប្បនិម្មិត» (AI) ប្រកបដោយទំនួលខុសត្រូវក្នុងការងាររដ្ឋបាល គួរគោរពគោលការណ៍សំខាន់អ្វី?",
            options = listOf(
                "មិនបញ្ចូលឯកសារសម្ងាត់រដ្ឋ ឬទិន្នន័យឯកជនពលរដ្ឋទៅប្រព័ន្ធសាធារណៈ និងត្រូវផ្ទៀងផ្ទាត់ភាពត្រឹមត្រូវនៃលទ្ធផលដោយមនុស្សជានិច្ច",
                "ចម្លងចម្លើយទាំងស្រុងដោយមិនបាច់អានពិនិត្យ",
                "បញ្ចូលបញ្ជីអត្តសញ្ញាណប័ណ្ណពលរដ្ឋទាំងអស់ទៅកម្មវិធីមិនស្គាល់ប្រភព",
                "ទុកឱ្យ AI ចុះហត្ថលេខាជំនួសថ្នាក់ដឹកនាំ"
            ),
            correctIndex = 0,
            explanation = "AI ជាឧបករណ៍ជំនួយបង្កើនផលិតភាពការងារដ៏ល្អ ប៉ុន្តែមន្ត្រីត្រូវការពារការសម្ងាត់ទិន្នន័យ និងផ្ទៀងផ្ទាត់ការពិត-ច្បាប់ជាប្រចាំ។",
            reference = "ក្រមសីលធម៌ប្រើប្រាស់បច្ចេកវិទ្យាឌីជីថល និង AI",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_dig_35",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើឧបករណ៍ «Google Drive / OneDrive» មានអត្ថប្រយោជន៍ចម្បងអ្វីសម្រាប់ក្រុមការងាររដ្ឋបាល?",
            options = listOf(
                "រក្សាទុកឯកសារលើ Cloud ងាយចែករំលែកកំណត់សិទ្ធិមើល/កែ និងសហការគ្នាធ្វើរបាយការណ៍ក្នុងពេលតែមួយ",
                "ជំនួសអ៊ីនធឺណិត Wi-Fi",
                "ធ្វើឱ្យកុំព្យូទ័រមិនបាច់ប្រើអគ្គិសនី",
                "បោះពុម្ពក្រដាសដោយមិនបាច់មានទឹកថ្នាំ"
            ),
            correctIndex = 0,
            explanation = "ការសហការលើឯកសារ Cloud ជួយកាត់បន្ថយការផ្ញើឯកសារជាន់គ្នាច្រើនជំនាន់ (v1, v2, final_final) និងបង្កើនល្បឿនការងារក្រុម។",
            reference = "ជំនាញការងារឌីជីថលសម័យទំនើប",
            difficulty = QuestionDifficulty.EASY
        )
    )

    val englishExtra2: List<ExamQuestion> = listOf(
        ExamQuestion(
            id = "q_en_26",
            category = ExamCategory.ENGLISH,
            question = "Choose the correct verb form: \"The ministry _____ a new digital service platform last month.\"",
            options = listOf("launches", "launched", "will launch", "launching"),
            correctIndex = 1,
            explanation = "ពាក្យ «last month» បង្ហាញពីអតីតកាលធម្មតា (Past Simple) ដូច្នេះត្រូវប្រើកិរិយាស័ព្ទ «launched»។",
            reference = "English Grammar — Past Simple Tense",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_en_27",
            category = ExamCategory.ENGLISH,
            question = "What does the term \"Public Accountability\" mean in civil service administration?",
            options = listOf(
                "The duty of officials to explain and take responsibility for their decisions and use of public funds",
                "Closing government offices to the public",
                "Ignoring citizens' complaints",
                "Keeping all public budgets secret"
            ),
            correctIndex = 0,
            explanation = "«Public Accountability» មានន័យថា គណនេយ្យភាពសាធារណៈ — ការទទួលខុសត្រូវរបស់មន្ត្រីចំពោះប្រជាពលរដ្ឋលើការសម្រេចចិត្ត និងការប្រើប្រាស់ថវិកាជាតិ។",
            reference = "Public Administration English Vocabulary",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_en_28",
            category = ExamCategory.ENGLISH,
            question = "Choose the correct preposition: \"All contract officers must comply _____ the code of conduct.\"",
            options = listOf("to", "with", "at", "from"),
            correctIndex = 1,
            explanation = "កិរិយាស័ព្ទ «comply» តែងប្រើជាមួយ «with» (comply with = អនុលោមតាម/គោរពតាម)។",
            reference = "English Prepositions in Official Writing",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_en_29",
            category = ExamCategory.ENGLISH,
            question = "Which sentence is grammatically correct for a formal office email?",
            options = listOf(
                "Please find attached the quarterly progress report for your review.",
                "Hey bro, check this report fast.",
                "I sending you report now please look.",
                "Attached is report you must read yesterday."
            ),
            correctIndex = 0,
            explanation = "«Please find attached... for your review.» ជាទម្រង់ភាសាអង់គ្លេសផ្លូវការ និងសមរម្យបំផុតសម្រាប់អ៊ីមែលការងាររដ្ឋបាល។",
            reference = "Formal Business & Government Email Writing",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_en_30",
            category = ExamCategory.ENGLISH,
            question = "Select the best synonym for \"transparent\" in the phrase \"a transparent recruitment process\":",
            options = listOf("secret", "open and fair", "complicated", "delayed"),
            correctIndex = 1,
            explanation = "«Transparent» (មានតម្លាភាព) មានន័យស្រដៀងនឹង «open and fair» (បើកចំហ និងយុត្តិធម៌)។",
            reference = "Governance English Vocabulary",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_en_31",
            category = ExamCategory.ENGLISH,
            question = "Choose the correct conditional: \"If the applicant _____ all required documents, the office will process the request within three days.\"",
            options = listOf("submits", "submitted", "will submit", "submitting"),
            correctIndex = 0,
            explanation = "ប្រយោគលក្ខខណ្ឌប្រភេទទី១ (First Conditional)៖ If + Present Simple (submits), ... will + base verb (will process)។",
            reference = "English Grammar — Conditionals",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_en_32",
            category = ExamCategory.ENGLISH,
            question = "What does the abbreviation \"MoU\" stand for in government and international cooperation?",
            options = listOf(
                "Memorandum of Understanding",
                "Ministry of Utilities",
                "Method of Uploading",
                "Manual of Users"
            ),
            correctIndex = 0,
            explanation = "MoU = Memorandum of Understanding (អនុស្សរណៈនៃការយោគយល់គ្នា) ប្រើសម្រាប់កិច្ចសហប្រតិបត្តិការរវាងស្ថាប័ន ឬប្រទេស។",
            reference = "Official Diplomatic & Administrative Terms",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_en_33",
            category = ExamCategory.ENGLISH,
            question = "Choose the correct passive voice: \"The annual budget _____ by the National Assembly every year.\"",
            options = listOf("approves", "is approved", "approving", "was approve"),
            correctIndex = 1,
            explanation = "ប្រធាន «The annual budget» ជាអ្នករងអំពើ (Passive Voice) ក្នុងបច្ចុប្បន្នកាលធម្មតា (every year) → «is approved»។",
            reference = "English Grammar — Passive Voice",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_en_34",
            category = ExamCategory.ENGLISH,
            question = "In a project report, what does \"Stakeholder\" refer to?",
            options = listOf(
                "Any individual, group, or institution affected by or interested in the project's outcomes",
                "Only the building contractor",
                "A person who never uses public services",
                "A computer hardware component"
            ),
            correctIndex = 0,
            explanation = "«Stakeholder» (ភាគីពាក់ព័ន្ធ) សំដៅលើពលរដ្ឋ ក្រសួង ដៃគូអភិវឌ្ឍន៍ និងវិស័យឯកជនដែលពាក់ព័ន្ធនឹងគម្រោង ឬគោលនយោបាយ។",
            reference = "Project Management English Vocabulary",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_en_35",
            category = ExamCategory.ENGLISH,
            question = "Choose the correct word to complete the sentence: \"We need to _____ our data regularly to prevent accidental loss.\"",
            options = listOf("back up", "give up", "turn down", "break into"),
            correctIndex = 0,
            explanation = "«Back up» មានន័យថា ថតចម្លងបម្រុងទុកទិន្នន័យ (Give up = បោះបង់, Turn down = បដិសេធ, Break into = លួចចូល)។",
            reference = "Workplace Phrasal Verbs",
            difficulty = QuestionDifficulty.EASY
        )
    )
}
