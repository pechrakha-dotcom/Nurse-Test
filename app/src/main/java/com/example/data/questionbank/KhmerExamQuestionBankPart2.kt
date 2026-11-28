package com.example.data.questionbank

import com.example.data.model.ExamCategory
import com.example.data.model.ExamQuestion
import com.example.data.model.QuestionDifficulty

internal object KhmerExamQuestionBankPart2 {

    val logicIqQuestions: List<ExamQuestion> = listOf(
        ExamQuestion(
            id = "q_iq_01",
            category = ExamCategory.LOGIC_IQ,
            question = "រកលេខបន្ទាប់ក្នុងលំដាប់ខាងក្រោម៖ ៣, ៧, ១៥, ៣១, ៦៣, ...?",
            options = listOf("៩៥", "១២៥", "១២៧", "១២៩"),
            correctIndex = 2,
            explanation = "លំនាំនៃលំដាប់គឺ (លេខមុន × ២) + ១៖ ៣×២+១=៧, ៧×២+១=១៥, ១៥×២+១=៣១, ៣១×២+១=៦៣ ដូច្នេះ ៦៣×២+១ = ១២៧។",
            reference = "តក្កវិទ្យាលំដាប់លេខ",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_iq_02",
            category = ExamCategory.LOGIC_IQ,
            question = "ប្រសិនបើមន្ត្រី ៥ នាក់ អាចត្រួតពិនិត្យសំណុំឯកសារ ១០០ ច្បាប់ ក្នុងរយៈពេល ៤ ម៉ោង តើមន្ត្រី ១០ នាក់ ត្រូវការរយៈពេលប៉ុន្មានម៉ោង ដើម្បីត្រួតពិនិត្យឯកសារ ១៥០ ច្បាប់ (ក្នុងល្បឿនដូចគ្នា)?",
            options = listOf("២ ម៉ោង", "៣ ម៉ោង", "៤ ម៉ោង", "៦ ម៉ោង"),
            correctIndex = 1,
            explanation = "មន្ត្រី ១ នាក់ ធ្វើបាន ១០០ ÷ (៥×៤) = ៥ ច្បាប់/ម៉ោង។ ដូច្នេះមន្ត្រី ១០ នាក់ ធ្វើបាន ៥០ ច្បាប់/ម៉ោង។ សម្រាប់ ១៥០ ច្បាប់ ត្រូវការ ១៥០ ÷ ៥០ = ៣ ម៉ោង។",
            reference = "គណិតវិទ្យាផលិតភាពការងារ",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_iq_03",
            category = ExamCategory.LOGIC_IQ,
            question = "អង្គភាពមួយមានថវិកាប្រចាំឆ្នាំ ៨០,០០០,០០០ រៀល។ នៅត្រីមាសទី១ អង្គភាពបានចំណាយអស់ ៣៥%។ តើថវិកាដែលនៅសល់មានចំនួនប៉ុន្មានរៀល?",
            options = listOf(
                "២៨,០០០,០០០ រៀល",
                "៤៨,០០០,០០០ រៀល",
                "៥២,០០០,០០០ រៀល",
                "៥៦,០០០,០០០ រៀល"
            ),
            correctIndex = 2,
            explanation = "ថវិកានៅសល់ស្មើនឹង ១០០% - ៣៥% = ៦៥%។ គណនា៖ ៨០,០០០,០០០ × ០.៦៥ = ៥២,០០០,០០០ រៀល។",
            reference = "ការគណនាភាគរយថវិកា",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_iq_04",
            category = ExamCategory.LOGIC_IQ,
            question = "សេចក្តីថ្លែងការណ៍៖ «មន្ត្រីទាំងអស់នៅការិយាល័យ A ចេះប្រើប្រព័ន្ធឌីជីថល។ សុខា ជាមន្ត្រីនៅការិយាល័យ A»។ តើសេចក្តីសន្និដ្ឋានណាត្រឹមត្រូវបំផុត?",
            options = listOf(
                "សុខា ប្រាកដជាចេះប្រើប្រព័ន្ធឌីជីថល",
                "មានតែ សុខា ម្នាក់គត់ដែលចេះប្រើប្រព័ន្ធឌីជីថល",
                "អ្នកដែលចេះប្រើប្រព័ន្ធឌីជីថលទាំងអស់ សុទ្ធតែនៅការិយាល័យ A",
                "សុខា ជាប្រធានការិយាល័យ A"
            ),
            correctIndex = 0,
            explanation = "តាមតក្កវិទ្យាដកស្រង់ (Deductive Reasoning)៖ ប្រសិនបើ A ទាំងអស់មានលក្ខណៈ B ហើយ សុខា ស្ថិតក្នុង A នោះ សុខា ប្រាកដជាមានលក្ខណៈ B (ចេះប្រើប្រព័ន្ធឌីជីថល)។",
            reference = "តក្កវិទ្យាដកស្រង់ (Syllogism)",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_iq_05",
            category = ExamCategory.LOGIC_IQ,
            question = "រកលេខដែលបាត់ក្នុងលំដាប់៖ ២, ៦, ១២, ២០, ៣០, [ ? ], ៥៦",
            options = listOf("៣៨", "៤០", "៤២", "៤៤"),
            correctIndex = 2,
            explanation = "ភាពខុសគ្នារវាងតួជាប់គ្នាកើនឡើងម្តង ២៖ +៤, +៦, +៨, +១០, +១២, +១៤។ ដូច្នេះ ៣០ + ១២ = ៤២ (ហើយ ៤២ + ១៤ = ៥៦)។",
            reference = "លំដាប់លេខវិភាគ",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_iq_06",
            category = ExamCategory.LOGIC_IQ,
            question = "នៅក្នុងការប្រឡងមួយ បេក្ខជន ១២០ នាក់ បានចូលរួម ហើយអត្រាជាប់មាន ១៥%។ តើមានបេក្ខជនប្រឡងជាប់ចំនួនប៉ុន្មាននាក់?",
            options = listOf("១៥ នាក់", "១៨ នាក់", "២០ នាក់", "២៤ នាក់"),
            correctIndex = 1,
            explanation = "១៥% នៃ ១២០ = (១៥ × ១២០) ÷ ១០០ = ១,៨០០ ÷ ១០០ = ១៨ នាក់។",
            reference = "ស្ថិតិ និងភាគរយមូលដ្ឋាន",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_iq_07",
            category = ExamCategory.LOGIC_IQ,
            question = "សមាមាត្រនៃមន្ត្រីប្រុស និងមន្ត្រីស្រីក្នុងនាយកដ្ឋានមួយគឺ ៣ : ៥។ ប្រសិនបើមានមន្ត្រីសរុប ៦៤ នាក់ តើមានមន្ត្រីស្រីប៉ុន្មាននាក់?",
            options = listOf("២៤ នាក់", "៣២ នាក់", "៤០ នាក់", "៤៨ នាក់"),
            correctIndex = 2,
            explanation = "ចំណែកសរុប = ៣ + ៥ = ៨ ចំណែក។ ១ ចំណែក = ៦៤ ÷ ៨ = ៨ នាក់។ មន្ត្រីស្រីមាន ៥ ចំណែក = ៥ × ៨ = ៤០ នាក់។",
            reference = "សមាមាត្រ និងបំណែងចែក",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_iq_08",
            category = ExamCategory.LOGIC_IQ,
            question = "ថ្ងៃនេះជាថ្ងៃពុធ។ តើ ១០០ ថ្ងៃក្រោយ នឹងត្រូវនឹងថ្ងៃអ្វីក្នុងសប្តាហ៍?",
            options = listOf("ថ្ងៃព្រហស្បតិ៍", "ថ្ងៃសុក្រ", "ថ្ងៃសៅរ៍", "ថ្ងៃអាទិត្យ"),
            correctIndex = 1,
            explanation = "១ សប្តាហ៍មាន ៧ ថ្ងៃ។ ១០០ ÷ ៧ = ១៤ សំណល់ ២។ រាប់បន្តពីថ្ងៃពុធ ២ ថ្ងៃ (ព្រហស្បតិ៍, សុក្រ) ដូច្នេះត្រូវនឹងថ្ងៃសុក្រ។",
            reference = "តក្កវិទ្យាប្រតិទិន",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_iq_09",
            category = ExamCategory.LOGIC_IQ,
            question = "ពិន្ទុមធ្យមភាគរបស់បេក្ខជនម្នាក់លើ ៤ មុខវិជ្ជាគឺ ៧៨ ពិន្ទុ។ ប្រសិនបើគាត់ចង់បានមធ្យមភាគ ៨០ ពិន្ទុលើ ៥ មុខវិជ្ជា តើមុខវិជ្ជាទី៥ គាត់ត្រូវបានប៉ុន្មានពិន្ទុ?",
            options = listOf("៨២ ពិន្ទុ", "៨៦ ពិន្ទុ", "៨៨ ពិន្ទុ", "៩០ ពិន្ទុ"),
            correctIndex = 2,
            explanation = "ពិន្ទុសរុប ៤ មុខវិជ្ជា = ៧៨ × ៤ = ៣១២។ ពិន្ទុសរុបចង់បានលើ ៥ មុខវិជ្ជា = ៨០ × ៥ = ៤០០។ ដូច្នេះមុខវិជ្ជាទី៥ ត្រូវបាន ៤០០ - ៣១២ = ៨៨ ពិន្ទុ។",
            reference = "មធ្យមភាគនព្វន្ត",
            difficulty = QuestionDifficulty.HARD
        ),
        ExamQuestion(
            id = "q_iq_10",
            category = ExamCategory.LOGIC_IQ,
            question = "ក្នុងចំណោមពាក្យទាំង ៤ ខាងក្រោម តើពាក្យណាមួយខុសក្រុមពីគេ?",
            options = listOf("អនុក្រឹត្យ", "ប្រកាស", "ព្រះរាជក្រឹត្យ", "វិក្កយបត្រ"),
            correctIndex = 3,
            explanation = "អនុក្រឹត្យ ប្រកាស និងព្រះរាជក្រឹត្យ សុទ្ធតែជាលិខិតបទដ្ឋានគតិយុត្តសាធារណៈ ចំណែក «វិក្កយបត្រ» ជាឯកសារទូទាត់ពាណិជ្ជកម្ម/ហិរញ្ញវត្ថុ។",
            reference = "តក្កវិទ្យាចំណាត់ថ្នាក់ពាក្យ",
            difficulty = QuestionDifficulty.EASY
        )
    )

    val digitalGovQuestions: List<ExamQuestion> = listOf(
        ExamQuestion(
            id = "q_dig_01",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើថ្នាលផ្ទៀងផ្ទាត់ឯកសារផ្លូវការរបស់រាជរដ្ឋាភិបាលកម្ពុជាតាមរយៈ QR Code មានឈ្មោះអ្វី?",
            options = listOf(
                "Verify.gov.kh",
                "CheckDoc.com.kh",
                "KhmerID.net",
                "GovScan.org"
            ),
            correctIndex = 0,
            explanation = "ថ្នាល Verify.gov.kh អភិវឌ្ឍដោយក្រសួងប្រៃសណីយ៍ និងទូរគមនាគមន៍ ដើម្បីផ្ទៀងផ្ទាត់ភាពត្រឹមត្រូវនៃឯកសារផ្លូវការតាមរយៈ Standard QR Code និងលុបបំបាត់ការក្លែងបន្លំឯកសារ។",
            reference = "រដ្ឋាភិបាលឌីជីថលកម្ពុជា",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_dig_02",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើ «គោលនយោបាយរដ្ឋាភិបាលឌីជីថលកម្ពុជា» គ្របដណ្តប់លើរយៈពេលឆ្នាំណាដល់ឆ្នាំណា?",
            options = listOf(
                "២០២០ – ២០២៥",
                "២០២២ – ២០៣៥",
                "២០២៣ – ២០៣០",
                "២០២៥ – ២០៥០"
            ),
            correctIndex = 1,
            explanation = "គោលនយោបាយរដ្ឋាភិបាលឌីជីថលកម្ពុជា ២០២២–២០៣៥ ជាផែនទីបង្ហាញផ្លូវក្នុងការកសាងរដ្ឋាភិបាលឌីជីថល ដើម្បីលើកកម្ពស់គុណភាពជីវិត និងទំនុកចិត្តប្រជាពលរដ្ឋ។",
            reference = "គោលនយោបាយរដ្ឋាភិបាលឌីជីថល ២០២២–២០៣៥",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_dig_03",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើការផ្ទៀងផ្ទាត់ពីរជាន់ (Two-Factor Authentication - 2FA) មានប្រយោជន៍អ្វីក្នុងសន្តិសុខសាយប័រ?",
            options = listOf(
                "បង្កើនល្បឿនអ៊ីនធឺណិតទ្វេដង",
                "បន្ថែមស្រទាប់សុវត្ថិភាពលើសពីពាក្យសម្ងាត់ ដើម្បីការពារការលួចចូលគណនី",
                "លុបឯកសារចាស់ៗដោយស្វ័យប្រវត្តិ",
                "អនុញ្ញាតឱ្យប្រើគណនីដោយមិនបាច់មានពាក្យសម្ងាត់"
            ),
            correctIndex = 1,
            explanation = "2FA តម្រូវឱ្យមានភស្តុតាងផ្ទៀងផ្ទាត់ ២ ប្រភេទ (ឧ. ពាក្យសម្ងាត់ + លេខកូដ OTP) ជួយការពារគណនីការងារ និងទិន្នន័យរដ្ឋបាលពីការជ្រៀតចូលខុសច្បាប់។",
            reference = "សន្តិសុខសាយប័រមូលដ្ឋាន",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_dig_04",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើអ្វីទៅជាការវាយប្រហារ «Phishing» តាមអ៊ីមែល ឬសារអេឡិចត្រូនិក?",
            options = listOf(
                "ការបន្លំខ្លួនជាស្ថាប័នគួរឱ្យទុកចិត្ត ដើម្បីបោកបញ្ឆោតយកពាក្យសម្ងាត់ ឬព័ត៌មានសម្ងាត់",
                "ការបង្កើតឯកសារ PDF",
                "ការធ្វើបច្ចុប្បន្នភាពប្រព័ន្ធប្រតិបត្តិការ",
                "ការរក្សាទុកទិន្នន័យបម្រុងលើ Cloud"
            ),
            correctIndex = 0,
            explanation = "Phishing ជាវិធីបោកបញ្ឆោតតាមអ៊ីមែល ឬតំណភ្ជាប់ក្លែងក្លាយ ដើម្បីលួចព័ត៌មានផ្ទាល់ខ្លួន និងគណនីការងារ។ មន្ត្រីត្រូវពិនិត្យអាសយដ្ឋានអ្នកផ្ញើ និងតំណភ្ជាប់ជានិច្ច។",
            reference = "សុវត្ថិភាពព័ត៌មានវិទ្យាការិយាល័យ",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_dig_05",
            category = ExamCategory.DIGITAL_GOV,
            question = "ក្នុងកម្មវិធីសៀវភៅបញ្ជី (Excel / Google Sheets) តើរូបមន្តណាដែលប្រើសម្រាប់គណនាមធ្យមភាគនៃក្រឡាពី B2 ដល់ B20?",
            options = listOf(
                "=SUM(B2:B20)",
                "=AVERAGE(B2:B20)",
                "=COUNT(B2:B20)",
                "=MAX(B2:B20)"
            ),
            correctIndex = 1,
            explanation = "អនុគមន៍ =AVERAGE(B2:B20) គណនាមធ្យមភាគនព្វន្តនៃតម្លៃក្នុងចន្លោះ B2 ដល់ B20។ ចំណែក SUM សម្រាប់ផលបូក និង COUNT សម្រាប់រាប់ចំនួន។",
            reference = "ជំនាញកុំព្យូទ័រការិយាល័យ",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_dig_06",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើ «CamDX» (Cambodia Data Exchange) ជាថ្នាលបច្ចេកវិទ្យាសម្រាប់ធ្វើអ្វី?",
            options = listOf(
                "ផ្លាស់ប្តូរទិន្នន័យដោយសុវត្ថិភាព និងរហ័សរវាងក្រសួង-ស្ថាប័ន និងប្រព័ន្ធឌីជីថលនានា",
                "កម្មវិធីកាត់តវីដេអូ",
                "បណ្តាញសង្គមសម្រាប់ការកម្សាន្ត",
                "ប្រព័ន្ធគ្រប់គ្រងអាកាសធាតុ"
            ),
            correctIndex = 0,
            explanation = "ថ្នាលផ្លាស់ប្តូរទិន្នន័យកម្ពុជា (CamDX) ជាហេដ្ឋារចនាសម្ព័ន្ធស្នូលសម្រាប់តភ្ជាប់ និងផ្លាស់ប្តូរទិន្នន័យរវាងស្ថាប័នរដ្ឋ ដូចជាការចុះបញ្ជីអាជីវកម្មតាមប្រព័ន្ធបច្ចេកវិទ្យាព័ត៌មាន។",
            reference = "ហេដ្ឋារចនាសម្ព័ន្ធឌីជីថលកម្ពុជា",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_dig_07",
            category = ExamCategory.DIGITAL_GOV,
            question = "ក្នុងការផ្ញើអ៊ីមែលផ្លូវការទៅមនុស្សច្រើននាក់ដោយមិនចង់ឱ្យអ្នកទទួលមើលឃើញអាសយដ្ឋានអ៊ីមែលរបស់គ្នាទៅវិញទៅមក តើគួរដាក់អាសយដ្ឋានក្នុងប្រអប់ណា?",
            options = listOf("To", "CC", "BCC", "Subject"),
            correctIndex = 2,
            explanation = "BCC (Blind Carbon Copy) លាក់អាសយដ្ឋានអ៊ីមែលរបស់អ្នកទទួលពីគ្នាទៅវិញទៅមក ជួយរក្សាភាពឯកជននៃទិន្នន័យ។",
            reference = "ការទំនាក់ទំនងអេឡិចត្រូនិករដ្ឋបាល",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_dig_08",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើ «ការបម្រុងទុកទិន្នន័យ» (Data Backup) តាមគោលការណ៍ 3-2-1 មានសារៈសំខាន់ដូចម្តេច?",
            options = listOf(
                "ធានាថាឯកសាររដ្ឋបាលមិនបាត់បង់នៅពេលកុំព្យូទ័រខូច ឬរងការវាយប្រហារ Ransomware",
                "បង្កើនទំហំអេក្រង់កុំព្យូទ័រ",
                "កាត់បន្ថយការប្រើប្រាស់អគ្គិសនី",
                "ជំនួសការប្រើប្រាស់ពាក្យសម្ងាត់"
            ),
            correctIndex = 0,
            explanation = "ការរក្សាទុកច្បាប់ចម្លងបម្រុងលើឧបករណ៍ផ្សេងគ្នា និងលើ Cloud ជួយឱ្យស្ថាប័នអាចស្តារទិន្នន័យឡើងវិញបានភ្លាមៗនៅពេលមានឧបទ្ទវហេតុបច្ចេកទេស។",
            reference = "ការគ្រប់គ្រងទិន្នន័យសាធារណៈ",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_dig_09",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើសរសរស្តម្ភទាំង ៣ នៃក្របខ័ណ្ឌគោលនយោបាយសេដ្ឋកិច្ច និងសង្គមឌីជីថលកម្ពុជា ២០២១–២០៣៥ រួមមានអ្វីខ្លះ?",
            options = listOf(
                "ពលរដ្ឋឌីជីថល រដ្ឋាភិបាលឌីជីថល និងធុរកិច្ចឌីជីថល",
                "ទូរស័ព្ទ កុំព្យូទ័រ និងអ៊ីនធឺណិត",
                "ធនាគារ ផ្សារទំនើប និងរោងចក្រ",
                "សាលារៀន មន្ទីរពេទ្យ និងផ្លូវថ្នល់"
            ),
            correctIndex = 0,
            explanation = "ក្របខ័ណ្ឌគោលនយោបាយសេដ្ឋកិច្ច និងសង្គមឌីជីថលកម្ពុជា ឈរលើសសរស្តម្ភ ៣ គឺ ពលរដ្ឋឌីជីថល រដ្ឋាភិបាលឌីជីថល និងធុរកិច្ចឌីជីថល។",
            reference = "គោលនយោបាយសេដ្ឋកិច្ច និងសង្គមឌីជីថល ២០២១–២០៣៥",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_dig_10",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើពុម្ពអក្សរខ្មែរផ្លូវការប្រភេទណាដែលតែងប្រើជាស្តង់ដារក្នុងលិខិតរដ្ឋបាល និងឯកសារឌីជីថលនៅកម្ពុជា?",
            options = listOf(
                "Khmer OS Siemreap និង Khmer OS Muol Light (Unicode)",
                "ពុម្ពអក្សរ Limon ចាស់តែមួយគត់",
                "ពុម្ពអក្សរ Wingdings",
                "ពុម្ពអក្សរណាក៏បានដែលមិនមែនជា Unicode"
            ),
            correctIndex = 0,
            explanation = "លិខិតរដ្ឋបាលផ្លូវការនៅកម្ពុជាប្រើពុម្ពអក្សរខ្មែរ Unicode ដូចជា Khmer OS Muol Light (សម្រាប់ចំណងជើង/បាវចនា) និង Khmer OS Siemreap ឬ Battambang (សម្រាប់អត្ថបទខ្លឹមសារ) ដើម្បីងាយស្រួលផ្លាស់ប្តូរ និងស្វែងរកទិន្នន័យ។",
            reference = "ស្តង់ដារឯកសារឌីជីថលរដ្ឋបាល",
            difficulty = QuestionDifficulty.EASY
        )
    )

    val englishQuestions: List<ExamQuestion> = listOf(
        ExamQuestion(
            id = "q_en_01",
            category = ExamCategory.ENGLISH,
            question = "Choose the correct sentence: All civil servants must adhere ____ the code of ethics.",
            options = listOf("with", "to", "at", "for"),
            correctIndex = 1,
            explanation = "កិរិយាស័ព្ទ «adhere» ត្រូវប្រើជាមួយអាយតនិបាត «to» (adhere to = គោរពតាម ឬប្រកាន់ខ្ជាប់តាម)។",
            reference = "Administrative English Prepositions",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_en_02",
            category = ExamCategory.ENGLISH,
            question = "What does the term 'Accountability' mean in public administration?",
            options = listOf(
                "គណនេយ្យភាព ឬការទទួលខុសត្រូវលើការសម្រេចចិត្ត និងលទ្ធផលការងារ",
                "ការចុះបញ្ជីគណនីធនាគារតែប៉ុណ្ណោះ",
                "ការស្នើសុំឈប់សម្រាកប្រចាំឆ្នាំ",
                "ការបដិសេធមិនផ្តល់ព័ត៌មានសាធារណៈ"
            ),
            correctIndex = 0,
            explanation = "ក្នុងរដ្ឋបាលសាធារណៈ «Accountability» មានន័យថា គណនេយ្យភាព ពោលគឺការទទួលខុសត្រូវ និងអាចបកស្រាយបានចំពោះភារកិច្ច និងការប្រើប្រាស់ធនធានសាធារណៈ។",
            reference = "Public Administration Vocabulary",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_en_03",
            category = ExamCategory.ENGLISH,
            question = "Complete the sentence: The ministry ____ a new digital portal for public services last month.",
            options = listOf("launch", "launches", "launched", "launching"),
            correctIndex = 2,
            explanation = "ដោយសារមានពាក្យបញ្ជាក់អតីតកាល «last month» ដូច្នេះត្រូវប្រើ Past Simple Tense គឺ «launched»។",
            reference = "English Grammar — Past Simple",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_en_04",
            category = ExamCategory.ENGLISH,
            question = "Which closing salutation is most appropriate for a formal letter when you do NOT know the recipient's name (Dear Sir/Madam)?",
            options = listOf("Best buddy,", "Yours faithfully,", "See you soon,", "Cheers,"),
            correctIndex = 1,
            explanation = "ក្នុងលិខិតផ្លូវការជាភាសាអង់គ្លេស បើផ្តើមដោយ «Dear Sir/Madam» ត្រូវបញ្ចប់ដោយ «Yours faithfully,» (ចំណែកបើស្គាល់ឈ្មោះ ដូចជា Dear Mr. Sok ត្រូវប្រើ «Yours sincerely,»)។",
            reference = "Formal Correspondence",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_en_05",
            category = ExamCategory.ENGLISH,
            question = "Choose the best word to fill the blank: The recruitment exam was conducted with full ____ to ensure fairness for all candidates.",
            options = listOf("transparency", "transparent", "transparently", "transparencies"),
            correctIndex = 0,
            explanation = "នៅខាងក្រោយគុណនាម «full» ត្រូវការនាម (Noun) គឺ «transparency» (តម្លាភាព)។",
            reference = "Word Forms in Official Writing",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_en_06",
            category = ExamCategory.ENGLISH,
            question = "What is the closest meaning of 'Sub-decree' in Cambodian legal terminology?",
            options = listOf("រដ្ឋធម្មនុញ្ញ", "ព្រះរាជក្រម", "អនុក្រឹត្យ", "សារាចរ"),
            correctIndex = 2,
            explanation = "Sub-decree = អនុក្រឹត្យ, Royal Decree = ព្រះរាជក្រឹត្យ, Royal Kram = ព្រះរាជក្រម, Prakas = ប្រកាស, Circular = សារាចរ។",
            reference = "Cambodian Legal English",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_en_07",
            category = ExamCategory.ENGLISH,
            question = "Choose the grammatically correct sentence:",
            options = listOf(
                "Neither the director nor the officers was present.",
                "Neither the director nor the officers were present.",
                "Neither the director or the officers were present.",
                "Neither the director nor the officers is present."
            ),
            correctIndex = 1,
            explanation = "ក្នុងរចនាសម្ព័ន្ធ «Neither ... nor ...» កិរិយាស័ព្ទត្រូវផ្សំតាមប្រធានដែលនៅជិតវាជាងគេ («the officers» ជាពហុវចនៈ ដូច្នេះប្រើ «were»)។",
            reference = "Subject-Verb Agreement",
            difficulty = QuestionDifficulty.HARD
        ),
        ExamQuestion(
            id = "q_en_08",
            category = ExamCategory.ENGLISH,
            question = "Complete the sentence: If the committee ____ the proposal tomorrow, implementation will begin next week.",
            options = listOf("approves", "approved", "will approve", "had approved"),
            correctIndex = 0,
            explanation = "នេះជា First Conditional (លក្ខខណ្ឌប្រភេទទី១)៖ If + Present Simple (approves), ... will + V1 (will begin)។",
            reference = "English Conditionals",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_en_09",
            category = ExamCategory.ENGLISH,
            question = "What does the phrase 'in accordance with the law' mean?",
            options = listOf(
                "ផ្ទុយនឹងច្បាប់",
                "អនុលោមតាមច្បាប់ ឬស្របតាមច្បាប់",
                "ដោយគ្មានច្បាប់",
                "លើកលែងពីច្បាប់"
            ),
            correctIndex = 1,
            explanation = "ឃ្លា «in accordance with» ជាឃ្លាផ្លូវការដែលប្រើញឹកញាប់ក្នុងលិខិតរដ្ឋបាល និងច្បាប់ មានន័យថា «អនុលោមតាម ឬស្របតាម»។",
            reference = "Legal & Policy Phrases",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_en_10",
            category = ExamCategory.ENGLISH,
            question = "Choose the best connector: ____ the tight deadline, the team submitted the annual report on time.",
            options = listOf("Although", "Because", "Despite", "However"),
            correctIndex = 2,
            explanation = "«the tight deadline» ជាកន្សោមនាម (Noun Phrase) មិនមែនប្រយោគទេ ដូច្នេះត្រូវប្រើ «Despite» (ទោះបីជា) មិនអាចប្រើ «Although» បានទេ។",
            reference = "Connectors & Transitions",
            difficulty = QuestionDifficulty.MEDIUM
        )
    )
}
