package com.example.data.questionbank

import com.example.data.model.ExamCategory
import com.example.data.model.ExamQuestion
import com.example.data.model.QuestionDifficulty

internal object KhmerExamQuestionBankPart5 {

    val digitalGovExtra: List<ExamQuestion> = listOf(
        ExamQuestion(
            id = "q_dig_11",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើប្រព័ន្ធ «CamDigiKey» ដែលអភិវឌ្ឍដោយរាជរដ្ឋាភិបាលកម្ពុជា មានមុខងារចម្បងអ្វី?",
            options = listOf(
                "ផ្ទៀងផ្ទាត់អត្តសញ្ញាណឌីជីថល (eKYC) ដើម្បីចូលប្រើសេវាសាធារណៈអនឡាញដោយសុវត្ថិភាព",
                "កម្មវិធីគូរប្លង់សំណង់",
                "បណ្តាញទូរទស្សន៍រដ្ឋ",
                "កម្មវិធីលេងហ្គេមកម្សាន្ត"
            ),
            correctIndex = 0,
            explanation = "CamDigiKey ជាប្រព័ន្ធអត្តសញ្ញាណឌីជីថល និងផ្ទៀងផ្ទាត់អតិថិជនអេឡិចត្រូនិក (eKYC) ដែលប្រើសម្រាប់ចូលប្រើប្រាស់ថ្នាលចុះបញ្ជីអាជីវកម្ម និងសេវាសាធារណៈអនឡាញ។",
            reference = "រដ្ឋាភិបាលឌីជីថលកម្ពុជា",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_dig_12",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើប្រព័ន្ធទូទាត់ «បាគង» (Bakong) និង «KHQR» ត្រូវបានបង្កើត និងគ្រប់គ្រងដោយស្ថាប័នណា?",
            options = listOf(
                "ធនាគារជាតិនៃកម្ពុជា (NBC)",
                "ក្រសួងពាណិជ្ជកម្ម",
                "ក្រសួងអប់រំ យុវជន និងកីឡា",
                "ក្រសួងមហាផ្ទៃ"
            ),
            correctIndex = 0,
            explanation = "ធនាគារជាតិនៃកម្ពុជាបានអភិវឌ្ឍប្រព័ន្ធទូទាត់បាគង (ផ្អែកលើបច្ចេកវិទ្យា Blockchain) និងស្តង់ដារ KHQR ដើម្បីជំរុញការទូទាត់ឌីជីថល និងបរិយាបន្នហិរញ្ញវត្ថុ។",
            reference = "សេដ្ឋកិច្ចឌីជីថល និងប្រព័ន្ធទូទាត់ជាតិ",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_dig_13",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើឈ្មោះដែន (Domain) ផ្លូវការណាដែលបញ្ជាក់ថាគេហទំព័រ ឬអ៊ីមែលនោះជារបស់ក្រសួង-ស្ថាប័នរាជរដ្ឋាភិបាលកម្ពុជា?",
            options = listOf(".gov.kh", ".com.kh", ".org.kh", ".net.kh"),
            correctIndex = 0,
            explanation = "ដែន «.gov.kh» ត្រូវបានកំណត់ជាផ្លូវការសម្រាប់តែក្រសួង-ស្ថាប័នរដ្ឋាភិបាលនៃព្រះរាជាណាចក្រកម្ពុជា ក្រោមការគ្រប់គ្រងរបស់ក្រសួងប្រៃសណីយ៍ និងទូរគមនាគមន៍។",
            reference = "ការគ្រប់គ្រងឈ្មោះដែនជាតិ .kh",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_dig_14",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើមេរោគកុំព្យូទ័រប្រភេទ «Ransomware» បង្កគ្រោះថ្នាក់ដូចម្តេចដល់ទិន្នន័យការិយាល័យ?",
            options = listOf(
                "ចាក់សោ (Encrypt) ឯកសារក្នុងកុំព្យូទ័រ ហើយទារប្រាក់លោះដើម្បីដោះសោ",
                "ជួយបង្កើនល្បឿនកុំព្យូទ័រ",
                "បកប្រែឯកសារពីភាសាខ្មែរទៅអង់គ្លេស",
                "រក្សាទុកឯកសារដោយឥតគិតថ្លៃ"
            ),
            correctIndex = 0,
            explanation = "Ransomware ជាកម្មវិធីព្យាបាទដែលចាក់សោទិន្នន័យស្ថាប័ន និងទារប្រាក់លោះ។ វិធីការពារល្អបំផុតគឺ ធ្វើបច្ចុប្បន្នភាពប្រព័ន្ធ កុំចុចតំណសង្ស័យ និងមានការបម្រុងទុកទិន្នន័យ (Backup) ទៀងទាត់។",
            reference = "សន្តិសុខសាយប័រការិយាល័យ",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_dig_15",
            category = ExamCategory.DIGITAL_GOV,
            question = "ក្នុងកម្មវិធី Excel / Google Sheets តើរូបមន្តណាដែលប្រើសម្រាប់ស្វែងរក និងទាញទិន្នន័យពីជួរឈរមួយទៀតក្នុងតារាងដោយផ្អែកលើលេខសម្គាល់ (ID)?",
            options = listOf("=VLOOKUP(...)", "=UPPER(...)", "=TODAY()", "=LEN(...)"),
            correctIndex = 0,
            explanation = "អនុគមន៍ =VLOOKUP (ឬ XLOOKUP) ត្រូវបានប្រើញឹកញាប់ក្នុងការងាររដ្ឋបាល ដើម្បីផ្ទៀងផ្ទាត់ និងទាញព័ត៌មានមន្ត្រី ឬបេក្ខជនពីតារាងមេតាមលេខសម្គាល់។",
            reference = "ជំនាញ Excel រដ្ឋបាល",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_dig_16",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើអ្វីទៅជា «ហត្ថលេខាឌីជីថល» (Digital Signature) ផ្អែកលើបច្ចេកវិទ្យា PKI?",
            options = listOf(
                "ការចុះហត្ថលេខាអេឡិចត្រូនិកដោយប្រើកូនសោគ្រីបតូក្រាហ្វី ដើម្បីបញ្ជាក់អត្តសញ្ញាណអ្នកចុះហត្ថលេខា និងភាពមិនកែប្រែនៃឯកសារ",
                "ការថតរូបហត្ថលេខាលើក្រដាសហើយបិទភ្ជាប់ក្នុង Word តែប៉ុណ្ណោះ",
                "ការវាយឈ្មោះដោយប្រើពុម្ពអក្សរទ្រេត",
                "ការផ្ញើសារខ្លីតាម SMS"
            ),
            correctIndex = 0,
            explanation = "ហត្ថលេខាឌីជីថលតាមស្តង់ដារ PKI ធានាភាពត្រឹមត្រូវនៃអត្តសញ្ញាណអ្នកចុះហត្ថលេខា ការមិនអាចបដិសេធបាន និងបញ្ជាក់ថាឯកសារមិនត្រូវបានកែប្រែបន្លំឡើយ។",
            reference = "អនុក្រឹត្យស្តីពីហត្ថលេខាឌីជីថល",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_dig_17",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើការប្រើប្រាស់បណ្តាញឯកជននិម្មិត «VPN» (Virtual Private Network) មានប្រយោជន៍អ្វីពេលមន្ត្រីធ្វើការពីចម្ងាយ?",
            options = listOf(
                "បម្លែងកូដសម្ងាត់ (Encrypt) ការភ្ជាប់អ៊ីនធឺណិត ដើម្បីការពារទិន្នន័យរដ្ឋបាលនៅពេលប្រើ Wi-Fi សាធារណៈ",
                "បង្កើនទំហំអង្គចងចាំកុំព្យូទ័រ",
                "ជំនួសម៉ាស៊ីនព្រីនធ័រ",
                "បង្កើនអាយុកាលថ្មកុំព្យូទ័រ"
            ),
            correctIndex = 0,
            explanation = "VPN បង្កើតបំពង់បញ្ជូនទិន្នន័យដែលមានការអ៊ិនគ្រីប ការពារការលួចស្ដាប់ទិន្នន័យនៅពេលភ្ជាប់ប្រព័ន្ធការងារពីខាងក្រៅការិយាល័យ។",
            reference = "សុវត្ថិភាពបណ្តាញរដ្ឋបាល",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_dig_18",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើទម្រង់ឯកសារប្រភេទណាដែលសមស្របបំផុតសម្រាប់ចែកចាយលិខិតរដ្ឋបាលផ្លូវការ ដើម្បីកុំឱ្យរត់ទម្រង់ពុម្ពអក្សរខ្មែរពេលបើកលើឧបករណ៍ផ្សេង?",
            options = listOf("PDF (.pdf)", "Plain Text (.txt)", "HTML (.html)", "CSV (.csv)"),
            correctIndex = 0,
            explanation = "ឯកសារ PDF (ជាពិសេសស្តង់ដារ PDF/A) រក្សាទម្រង់ទំព័រ ពុម្ពអក្សរខ្មែរ និងត្រាឱ្យនៅដូចដើមគ្រប់ឧបករណ៍ និងល្អសម្រាប់ការតម្កល់រយៈពេលវែង។",
            reference = "ស្តង់ដារឯកសារឌីជីថល",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_dig_19",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើពាក្យសម្ងាត់ (Password) ដ៏រឹងមាំសម្រាប់គណនីការងាររដ្ឋបាល គួរមានលក្ខណៈយ៉ាងដូចម្តេច?",
            options = listOf(
                "មានប្រវែងយ៉ាងតិច ១២ តួអក្សរ ផ្សំដោយអក្សរធំ អក្សរតូច លេខ និងនិមិត្តសញ្ញា ហើយមិនប្រើជាន់គ្នានឹងគណនីផ្សេង",
                "ប្រើថ្ងៃខែឆ្នាំកំណើតខ្លួនឯងដើម្បីងាយចាំ",
                "ប្រើលេខ 12345678",
                "សរសេរបិទលើអេក្រង់កុំព្យូទ័រ"
            ),
            correctIndex = 0,
            explanation = "ពាក្យសម្ងាត់វែង ចម្រុះតួអក្សរ និងប្លែកគ្នាតាមគណនីនីមួយៗ រួមជាមួយ 2FA ជួយកាត់បន្ថយហានិភ័យនៃការលួចចូលប្រព័ន្ធបានយ៉ាងច្រើន។",
            reference = "គោលការណ៍ណែនាំសន្តិសុខសាយប័រ",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_dig_20",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើផ្លូវកាត់ក្តារចុច (Keyboard Shortcut) ណាដែលប្រើសម្រាប់ «លុបចោលសកម្មភាពចុងក្រោយ» (Undo) ក្នុងកម្មវិធី Word ឬ Excel?",
            options = listOf("Ctrl + Z", "Ctrl + C", "Ctrl + P", "Ctrl + S"),
            correctIndex = 0,
            explanation = "Ctrl + Z ប្រើសម្រាប់ Undo (ត្រឡប់ក្រោយមួយជំហាន), Ctrl + C សម្រាប់ចម្លង, Ctrl + S សម្រាប់រក្សាទុក, និង Ctrl + P សម្រាប់បោះពុម្ព។",
            reference = "ជំនាញកុំព្យូទ័រការិយាល័យ",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_dig_21",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើ «Cloud Computing» (ដូចជា SaaS) ផ្តល់គុណសម្បត្តិអ្វីខ្លះដល់ស្ថាប័នរដ្ឋបាលសាធារណៈ?",
            options = listOf(
                "ងាយស្រួលសហការការងារតាមអនឡាញ ពង្រីកទំហំប្រព័ន្ធបានឆាប់រហ័ស និងកាត់បន្ថយការចំណាយថែទាំម៉ាស៊ីនមេរាយប៉ាយ",
                "អាចដំណើរការបានដោយមិនចាំបាច់មានភ្លើងអគ្គិសនី",
                "លុបបំបាត់តម្រូវការសន្តិសុខសាយប័រទាំងស្រុង",
                "ប្រើបានតែនៅលើទូរស័ព្ទចាស់ៗ"
            ),
            correctIndex = 0,
            explanation = "បច្ចេកវិទ្យា Cloud ជួយឱ្យស្ថាប័នរដ្ឋបាលអាចផ្តល់សេវាអនឡាញបាន ២៤/៧ សហការឯកសាររួមគ្នា និងគ្រប់គ្រងធនធានព័ត៌មានវិទ្យាប្រកបដោយប្រសិទ្ធភាព។",
            reference = "ទំនើបកម្មបច្ចេកវិទ្យារដ្ឋាភិបាល",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_dig_22",
            category = ExamCategory.DIGITAL_GOV,
            question = "ក្នុងកម្មវិធី Excel តើរូបមន្ត «=IF(C2>=50, \"ជាប់\", \"ធ្លាក់\")» នឹងបង្ហាញលទ្ធផលអ្វី ប្រសិនបើតម្លៃក្នុងក្រឡា C2 ស្មើនឹង ៥០?",
            options = listOf("ជាប់", "ធ្លាក់", "៥០", "Error"),
            correctIndex = 0,
            explanation = "សញ្ញា >= មានន័យថា «ធំជាង ឬស្មើ»។ ដោយសារ 50 >= 50 ជាការពិត (TRUE) ដូច្នេះរូបមន្តបង្ហាញពាក្យ «ជាប់»។",
            reference = "រូបមន្តលក្ខខណ្ឌក្នុង Excel",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_dig_23",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើ «ប្រព័ន្ធចុះបញ្ជីអាជីវកម្មតាមថ្នាលបច្ចេកវិទ្យាព័ត៌មាន» (Single Portal / OBD) នៅកម្ពុជាជួយសម្រួលអ្វីដល់ធុរជន?",
            options = listOf(
                "ចុះបញ្ជីក្រុមហ៊ុន ចុះបញ្ជីពន្ធដារ និងសេចក្តីជូនដំណឹងបើកសហគ្រាសតាមអនឡាញក្នុងពេលតែមួយ",
                "ជំនួសការបង់ពន្ធទាំងអស់",
                "ប្រើសម្រាប់តែនាំចូលរថយន្ត",
                "តម្រូវឱ្យទៅក្រសួងទាំង ៦ ដោយផ្ទាល់ដូចមុន"
            ),
            correctIndex = 0,
            explanation = "ថ្នាលចុះបញ្ជីអាជីវកម្មតែមួយ (registrationservices.gov.kh) ភ្ជាប់តាម CamDX ជួយកាត់បន្ថយពេលវេលា និងចំណាយក្នុងការបើកអាជីវកម្មស្របច្បាប់នៅកម្ពុជា។",
            reference = "សេវាសាធារណៈឌីជីថលកម្ពុជា",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_dig_24",
            category = ExamCategory.DIGITAL_GOV,
            question = "តើអ្វីទៅជា «អន្តរប្រតិបត្តិការទិន្នន័យ» (Data Interoperability) ក្នុងរដ្ឋាភិបាលឌីជីថល?",
            options = listOf(
                "សមត្ថភាពដែលប្រព័ន្ធព័ត៌មានរបស់ក្រសួង-ស្ថាប័នផ្សេងៗអាចភ្ជាប់ និងផ្លាស់ប្តូរទិន្នន័យគ្នាដោយស្វ័យប្រវត្តិ និងស្តង់ដារតែមួយ",
                "ការបោះពុម្ពឯកសារហើយដឹកជញ្ជូនតាមម៉ូតូ",
                "ការប្រើកុំព្យូទ័រតែមួយគ្រឿងសម្រាប់មន្ត្រីទាំងអស់",
                "ការបិទអ៊ីនធឺណិតក្នុងការិយាល័យ"
            ),
            correctIndex = 0,
            explanation = "អន្តរប្រតិបត្តិការជួយឱ្យប្រជាពលរដ្ឋមិនចាំបាច់ផ្តល់ឯកសារដដែលៗច្រើនដងទៅស្ថាប័នរដ្ឋផ្សេងគ្នា (គោលការណ៍ Once-Only)។",
            reference = "គោលនយោបាយរដ្ឋាភិបាលឌីជីថល ២០២២–២០៣៥",
            difficulty = QuestionDifficulty.HARD
        ),
        ExamQuestion(
            id = "q_dig_25",
            category = ExamCategory.DIGITAL_GOV,
            question = "នៅពេលចង់ពិនិត្យថាគេហទំព័រផ្តល់សេវាអនឡាញមួយមានការការពារការបញ្ជូនទិន្នន័យឬអត់ តើគួរសង្កេតមើលនិមិត្តសញ្ញាអ្វីនៅដើមអាសយដ្ឋាន URL?",
            options = listOf("https://", "http://", "ftp://", "file://"),
            correctIndex = 0,
            explanation = "«https://» បញ្ជាក់ថាគេហទំព័រប្រើពិធីការ TLS/SSL ដើម្បីអ៊ិនគ្រីបទិន្នន័យរវាងកម្មវិធីរុករក និងម៉ាស៊ីនមេ ការពារការលួចស្ដាប់ព័ត៌មាន។",
            reference = "សុវត្ថិភាពការប្រើប្រាស់អ៊ីនធឺណិត",
            difficulty = QuestionDifficulty.EASY
        )
    )

    val englishExtra: List<ExamQuestion> = listOf(
        ExamQuestion(
            id = "q_en_11",
            category = ExamCategory.ENGLISH,
            question = "Complete the official email closing: We look forward to ____ from your department soon.",
            options = listOf("hear", "hearing", "heard", "be heard"),
            correctIndex = 1,
            explanation = "កន្សោម «look forward to» ត្រូវតាមពីក្រោយដោយ Gerund (V-ing) ឬ Noun។ ដូច្នេះត្រូវប្រើ «hearing»។",
            reference = "Formal Email Expressions",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_en_12",
            category = ExamCategory.ENGLISH,
            question = "Which passive voice sentence is grammatically correct for an official report?",
            options = listOf(
                "The new policy was approved by the committee yesterday.",
                "The new policy approved by the committee yesterday.",
                "The new policy is approve by the committee yesterday.",
                "The new policy were approved by the committee yesterday."
            ),
            correctIndex = 0,
            explanation = "Passive Voice ក្នុង Past Simple សម្រាប់ប្រធានឯកវចនៈ (The new policy) មានទម្រង់៖ was + V3 (was approved)។",
            reference = "English Grammar — Passive Voice",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_en_13",
            category = ExamCategory.ENGLISH,
            question = "What is the best Khmer translation of 'Compliance' in a regulatory context?",
            options = listOf(
                "អនុលោមភាព ឬការគោរពអនុវត្តតាមច្បាប់ និងបទប្បញ្ញត្តិ",
                "ការតវ៉ាជំទាស់នឹងបទបញ្ជា",
                "ការបោះបង់ភារកិច្ច",
                "ការស្នើសុំពន្យារពេល"
            ),
            correctIndex = 0,
            explanation = "ពាក្យ «Compliance» មានន័យថា អនុលោមភាព ឬការអនុវត្តត្រឹមត្រូវតាមច្បាប់ គោលការណ៍ និងស្តង់ដារកំណត់។",
            reference = "Administrative & Legal Vocabulary",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_en_14",
            category = ExamCategory.ENGLISH,
            question = "Choose the correct closing for a formal letter addressed to 'Dear Mr. Chan,':",
            options = listOf("Yours sincerely,", "Yours faithfully,", "Love,", "Take care,"),
            correctIndex = 0,
            explanation = "នៅពេលស្គាល់ឈ្មោះអ្នកទទួល (Dear Mr. Chan / Dear Ms. Dara) ត្រូវបញ្ចប់លិខិតផ្លូវការដោយ «Yours sincerely,»។",
            reference = "Official Letter Writing",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_en_15",
            category = ExamCategory.ENGLISH,
            question = "Choose the correct relative pronoun: The officer ____ submitted the quarterly budget report received a commendation.",
            options = listOf("which", "who", "whose", "where"),
            correctIndex = 1,
            explanation = "«The officer» ជាមនុស្ស និងដើរតួជាប្រធាននៃឃ្លារង ដូច្នេះត្រូវប្រើ «who»។",
            reference = "Relative Clauses",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_en_16",
            category = ExamCategory.ENGLISH,
            question = "What does the word 'Stakeholder' mean in public policy and project management?",
            options = listOf(
                "ភាគីពាក់ព័ន្ធដែលមានផលប្រយោជន៍ ឬទទួលឥទ្ធិពលពីគម្រោង ឬគោលនយោបាយ",
                "ម្ចាស់បំណុលធនាគារតែម្នាក់គត់",
                "ឧបករណ៍ការិយាល័យ",
                "អគារទីស្តីការក្រសួង"
            ),
            correctIndex = 0,
            explanation = "«Stakeholder» មានន័យថា ភាគីពាក់ព័ន្ធ រួមមានប្រជាពលរដ្ឋ ក្រសួង វិស័យឯកជន និងដៃគូអភិវឌ្ឍន៍។",
            reference = "Policy & Governance Vocabulary",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_en_17",
            category = ExamCategory.ENGLISH,
            question = "Complete the sentence: Since 2022, the ministry ____ over 40 public services onto digital platforms.",
            options = listOf("migrated", "has migrated", "migrates", "is migrating"),
            correctIndex = 1,
            explanation = "មានពាក្យ «Since 2022» បង្ហាញសកម្មភាពចាប់ពីអតីតកាលរហូតដល់បច្ចុប្បន្ន ដូច្នេះត្រូវប្រើ Present Perfect (has migrated)។",
            reference = "Present Perfect Tense",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_en_18",
            category = ExamCategory.ENGLISH,
            question = "What does 'Amendment' refer to in legal documents?",
            options = listOf(
                "វិសោធនកម្ម ឬការកែប្រែបន្ថែម-បន្ថយលើមាត្រាច្បាប់",
                "ការបកប្រែភាសា",
                "ការបោះពុម្ពចែកចាយ",
                "ការប្រកាសឈប់សម្រាក"
            ),
            correctIndex = 0,
            explanation = "«Amendment» មានន័យថា វិសោធនកម្ម ពោលគឺការធ្វើវិសោធនកម្ម ឬកែសម្រួលមាត្រាណាមួយនៃច្បាប់ ឬរដ្ឋធម្មនុញ្ញ។",
            reference = "Legal English Terminology",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_en_19",
            category = ExamCategory.ENGLISH,
            question = "Choose the correct word: The committee is responsible ____ reviewing all candidate applications.",
            options = listOf("with", "for", "to", "at"),
            correctIndex = 1,
            explanation = "គុណនាម «responsible» ប្រើជាមួយ «for» + V-ing/Noun (responsible for reviewing = ទទួលខុសត្រូវលើការពិនិត្យ)។",
            reference = "Adjective + Preposition Collocations",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_en_20",
            category = ExamCategory.ENGLISH,
            question = "In legal and official regulations, which modal verb expresses a mandatory legal obligation?",
            options = listOf("might", "could", "shall", "would"),
            correctIndex = 2,
            explanation = "ក្នុងភាសាច្បាប់ និងបទប្បញ្ញត្តិជាភាសាអង់គ្លេស «shall» (ឬ must) បញ្ជាក់ពីកាតព្វកិច្ចចាំបាច់តាមច្បាប់។",
            reference = "Legal Drafting English",
            difficulty = QuestionDifficulty.HARD
        ),
        ExamQuestion(
            id = "q_en_21",
            category = ExamCategory.ENGLISH,
            question = "Choose the best synonym for 'Disseminate' in the sentence: 'The office will disseminate the new guidelines to all provinces.'",
            options = listOf("Hide", "Distribute", "Cancel", "Postpone"),
            correctIndex = 1,
            explanation = "«Disseminate» មានន័យថា ផ្សព្វផ្សាយ ឬចែកចាយព័ត៌មានឱ្យទូលំទូលាយ ដែលមានន័យប្រហាក់ប្រហែលនឹង «Distribute»។",
            reference = "Official Verbs & Synonyms",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_en_22",
            category = ExamCategory.ENGLISH,
            question = "Complete the reported speech: The Director said that the training workshop ____ the following Monday.",
            options = listOf("will start", "would start", "starts", "is starting"),
            correctIndex = 1,
            explanation = "ក្នុង Reported Speech ពេលកិរិយាស័ព្ទរាយការណ៍ជាអតីតកាល (said) ពាក្យ «will» ត្រូវប្តូរជា «would» (would start)។",
            reference = "Reported Speech for Minutes",
            difficulty = QuestionDifficulty.MEDIUM
        ),
        ExamQuestion(
            id = "q_en_23",
            category = ExamCategory.ENGLISH,
            question = "What does the acronym 'MoU' stand for in inter-agency cooperation?",
            options = listOf(
                "Memorandum of Understanding",
                "Ministry of Urbanization",
                "Manual of Operations Unit",
                "Management of Utilities"
            ),
            correctIndex = 0,
            explanation = "MoU = Memorandum of Understanding មានន័យថា «អនុស្សរណៈនៃការយោគយល់គ្នា» ដែលចុះហត្ថលេខារវាងស្ថាប័ន ឬដៃគូសហការ។",
            reference = "Diplomatic & Official Acronyms",
            difficulty = QuestionDifficulty.EASY
        ),
        ExamQuestion(
            id = "q_en_24",
            category = ExamCategory.ENGLISH,
            question = "Choose the grammatically correct sentence:",
            options = listOf(
                "Each of the applicants have submitted their documents.",
                "Each of the applicants has submitted the required documents.",
                "Each of the applicant has submitted the required documents.",
                "Each of the applicants are submitting the required documents."
            ),
            correctIndex = 1,
            explanation = "រចនាសម្ព័ន្ធ «Each of the + Plural Noun» ត្រូវប្រើជាមួយកិរិយាស័ព្ទឯកវចនៈ (has)។",
            reference = "Subject-Verb Agreement",
            difficulty = QuestionDifficulty.HARD
        ),
        ExamQuestion(
            id = "q_en_25",
            category = ExamCategory.ENGLISH,
            question = "What does 'Jurisdiction' mean in public administration and law?",
            options = listOf(
                "ដែនសមត្ថកិច្ច ឬសិទ្ធិអំណាចផ្លូវច្បាប់ក្នុងការសម្រេចលើដែនដី ឬវិស័យណាមួយ",
                "ប្រាក់ឧបត្ថម្ភប្រចាំខែ",
                "ការប្រជុំបូកសរុបប្រចាំឆ្នាំ",
                "ឯកសណ្ឋានមន្ត្រីរាជការ"
            ),
            correctIndex = 0,
            explanation = "«Jurisdiction» មានន័យថា ដែនសមត្ថកិច្ច ឬដែនយុត្តាធិការ ដែលកំណត់ព្រំដែនអំណាចរបស់ស្ថាប័ន ឬតុលាការ។",
            reference = "Legal & Governance Terms",
            difficulty = QuestionDifficulty.MEDIUM
        )
    )
}
