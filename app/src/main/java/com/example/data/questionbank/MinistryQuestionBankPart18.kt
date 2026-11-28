package com.example.data.questionbank

import com.example.data.model.CambodiaMinistry
import com.example.data.model.ExamCategory
import com.example.data.model.ExamQuestion
import com.example.data.model.HealthSpecialty
import com.example.data.model.QuestionDifficulty

/**
 * Pre-bundled Ministry of Health (MoH) Specialty Question Bank (Part 18):
 * - Pharmacy (ឱសថសាស្ត្រ): 20 questions
 * - Laboratory (មន្ទីរពិសោធន៍វេជ្ជសាស្ត្រ): 20 questions
 * - Public Health (សុខភាពសាធារណៈ): 20 questions
 */
internal object MinistryQuestionBankPart18 {

    val mohPharmacyQuestions: List<ExamQuestion> = listOf(
        ExamQuestion(
            id = "q_moh_pha_01",
            category = ExamCategory.ADMINISTRATION,
            question = "តើគោលការណ៍ «FEFO» ក្នុងការគ្រប់គ្រងឃ្លាំងឱសថ មានន័យដូចម្តេច?",
            options = listOf(
                "First Expired, First Out — បញ្ចេញឱសថដែលជិតផុតកំណត់ប្រើប្រាស់មុនគេ",
                "First Entered, Final Out — ទុកឱសថចាស់នៅខាងក្រោយ",
                "Fast Export, Fast Order",
                "បញ្ចេញឱសថដែលមានតម្លៃថ្លៃជាងគេមុន"
            ),
            correctIndex = 0,
            explanation = "គោលការណ៍ FEFO ជួយការពារការខូចខាត និងការផុតកំណត់ឱសថក្នុងឃ្លាំង ធានាថាអ្នកជំងឺទទួលបានឱសថដែលមានគុណភាព និងប្រសិទ្ធភាពពេញលេញ។",
            reference = "សៀវភៅណែនាំគ្រប់គ្រងស្តុកឱសថ CMS / MoH",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PHARMACY
        ),
        ExamQuestion(
            id = "q_moh_pha_02",
            category = ExamCategory.ADMINISTRATION,
            question = "តើសីតុណ្ហភាពស្តង់ដារនៃប្រព័ន្ធត្រជាក់ (Cold Chain) សម្រាប់រក្សាទុកវ៉ាក់សាំងភាគច្រើននៅមណ្ឌលសុខភាព និងមន្ទីរពេទ្យគឺប៉ុន្មានអង្សាសេ?",
            options = listOf(
                "+២°C ទៅ +៨°C",
                "-២០°C ទៅ -១០°C",
                "+១៥°C ទៅ +២៥°C",
                "+៣០°C ទៅ +៣៧°C"
            ),
            correctIndex = 0,
            explanation = "ប្រព័ន្ធត្រជាក់វ៉ាក់សាំងស្តង់ដារត្រូវរក្សានៅចន្លោះ +២°C ដល់ +៨°C ហើយត្រូវកត់ត្រាសីតុណ្ហភាពទូរទឹកកក ២ ដងក្នុងមួយថ្ងៃ (ព្រឹក និងល្ងាច)។",
            reference = "គោលការណ៍ប្រព័ន្ធត្រជាក់វ៉ាក់សាំង NIP / MoH",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PHARMACY
        ),
        ExamQuestion(
            id = "q_moh_pha_03",
            category = ExamCategory.ADMINISTRATION,
            question = "តើកម្រិតអតិបរមាប្រចាំថ្ងៃរបស់ថ្នាំ Paracetamol (Acetaminophen) សម្រាប់មនុស្សពេញវ័យដែលមានសុខភាពថ្លើមធម្មតា គឺប៉ុន្មានក្រាម?",
            options = listOf(
                "៤ ក្រាម/ថ្ងៃ (៤,០០០ mg)",
                "១០ ក្រាម/ថ្ងៃ",
                "១ ក្រាម/ថ្ងៃ",
                "៨ ក្រាម/ថ្ងៃ"
            ),
            correctIndex = 0,
            explanation = "ការប្រើប្រាស់ Paracetamol លើស ៤ ក្រាមក្នុងមួយថ្ងៃ អាចបង្កការពុលថ្លើមធ្ងន់ធ្ងរ (Hepatotoxicity)។ ថ្នាំបន្សាបពិស Paracetamol គឺ N-acetylcysteine (NAC)។",
            reference = "បញ្ជីឱសថសារវន្តជាតិ និងឱសថវិទ្យា",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PHARMACY
        ),
        ExamQuestion(
            id = "q_moh_pha_04",
            category = ExamCategory.ADMINISTRATION,
            question = "តើអ្វីជាមូលហេតុចម្បងដែលបង្កឱ្យមាន «ភាពស៊ាំថ្នាំផ្សះ» (Antimicrobial Resistance - AMR)?",
            options = listOf(
                "ការប្រើប្រាស់ថ្នាំផ្សះមិនសមហេតុផល មិនគ្រប់ថ្ងៃ មិនត្រឹមត្រូវតាមវេជ្ជបញ្ជា ឬប្រើថ្នាំផ្សះព្យាបាលជំងឺបង្កដោយវីរុស",
                "ការលេបថ្នាំផ្សះគ្រប់ចំនួនថ្ងៃតាមវេជ្ជបញ្ជា",
                "ការលាងដៃជាមួយសាប៊ូ",
                "ការចាក់វ៉ាក់សាំងបង្ការជំងឺ"
            ),
            correctIndex = 0,
            explanation = "ការប្រើថ្នាំផ្សះខុសក្បួនខ្នាតធ្វើឱ្យបាក់តេរីបំប្លែងខ្លួនស៊ាំនឹងថ្នាំ។ ឱសថការីមានតួនាទីសំខាន់ក្នុងការអប់រំអ្នកជំងឺឱ្យលេបថ្នាំផ្សះឱ្យគ្រប់កម្រិត និងមានវេជ្ជបញ្ជា។",
            reference = "ផែនការសកម្មភាពជាតិប្រយុទ្ធនឹងភាពស៊ាំថ្នាំផ្សះ (AMR Cambodia)",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PHARMACY
        ),
        ExamQuestion(
            id = "q_moh_pha_05",
            category = ExamCategory.ADMINISTRATION,
            question = "តើឱសថបន្សាបពិស (Antidote) សម្រាប់ការពុលថ្នាំ Paracetamol លើសកម្រិត គឺជាអ្វី?",
            options = listOf(
                "N-acetylcysteine (NAC)",
                "Naloxone",
                "Atropine",
                "Vitamin K"
            ),
            correctIndex = 0,
            explanation = "N-acetylcysteine (NAC) ជួយបង្កើត Glutathione ក្នុងថ្លើមដើម្បីបន្សាបសារធាតុពុល NAPQI នៃ Paracetamol។ ឯ Naloxone បន្សាប Opioid, Atropine បន្សាប Organophosphate។",
            reference = "ឱសថវិទ្យាគ្លីនិក",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PHARMACY
        ),
        ExamQuestion(
            id = "q_moh_pha_06",
            category = ExamCategory.ADMINISTRATION,
            question = "តើនាយកដ្ឋានណានៃក្រសួងសុខាភិបាល ទទួលបន្ទុកចុះបញ្ជីការ ត្រួតពិនិត្យគុណភាពឱសថ និងបង្ក្រាបឱសថក្លែងក្លាយនៅកម្ពុជា?",
            options = listOf(
                "នាយកដ្ឋានឱសថ ចំណីអាហារ បរិក្ខារពេទ្យ និងគ្រឿងសំអាង (DDF)",
                "នាយកដ្ឋានផ្លូវថ្នល់",
                "នាយកដ្ឋានសុរិយោដី",
                "នាយកដ្ឋានអាកាសចរណ៍"
            ),
            correctIndex = 0,
            explanation = "DDF (Department of Drugs and Food) គ្រប់គ្រងការចុះបញ្ជីឱសថ អាជ្ញាប័ណ្ណឱសថស្ថាន ការត្រួតពិនិត្យគុណភាព និងសុវត្ថិភាពឱសថនៅកម្ពុជា។",
            reference = "ច្បាប់ស្តីពីការគ្រប់គ្រងឱសថកម្ពុជា",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PHARMACY
        ),
        ExamQuestion(
            id = "q_moh_pha_07",
            category = ExamCategory.ADMINISTRATION,
            question = "តើឱសថប្រភេទណាដែលមិនគួរលេបរួមគ្នាជាមួយគ្រឿងស្រវឹង ព្រោះអាចបង្កប្រតិកម្ម Disulfiram-like Reaction (ក្អួត ឈឺក្បាល ក្រហមមុខ ញ័រទ្រូង)?",
            options = listOf(
                "Metronidazole",
                "Vitamin C",
                "ORS (ទឹកអូរ៉ាល់លីត)",
                "Calcium Carbonate"
            ),
            correctIndex = 0,
            explanation = "Metronidazole រារាំងអង់ស៊ីម Aldehyde Dehydrogenase ដូច្នេះត្រូវណែនាំអ្នកជំងឺឱ្យចៀសវាងគ្រឿងស្រវឹងអំឡុងពេលប្រើ និង ៤៨–៧២ ម៉ោងក្រោយឈប់ប្រើថ្នាំ។",
            reference = "ឱសថវិទ្យាគ្លីនិក និងការប្រឹក្សាឱសថ",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PHARMACY
        ),
        ExamQuestion(
            id = "q_moh_pha_08",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «Pharmacovigilance» (ឱសថសុវត្ថិភាព) មានន័យដូចម្តេច?",
            options = listOf(
                "វិទ្យាសាស្ត្រ និងសកម្មភាពតាមដាន រកឃើញ វាយតម្លៃ និងបង្ការផលរំខានមិនចង់បាននៃឱសថ (ADRs)",
                "ការផ្សាយពាណិជ្ជកម្មលក់ឱសថ",
                "ការដឹកជញ្ជូនគ្រឿងសំណង់",
                "ការគណនាប្រាក់ចំណេញហាងថ្នាំ"
            ),
            correctIndex = 0,
            explanation = "Pharmacovigilance ធានាសុវត្ថិភាពអ្នកជំងឺក្រោយពេលឱសថចរាចរលើទីផ្សារ តាមរយៈការរាយការណ៍ប្រតិកម្មមិនចង់បាន (ADR) ទៅមជ្ឈមណ្ឌលជាតិឱសថសុវត្ថិភាព។",
            reference = "មជ្ឈមណ្ឌលជាតិឱសថសុវត្ថិភាព (DDF / MoH)",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PHARMACY
        ),
        ExamQuestion(
            id = "q_moh_pha_09",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «បញ្ជីឱសថសារវន្តជាតិ» (National Essential Medicines List - EML) ត្រូវបានបង្កើតឡើងក្នុងគោលបំណងអ្វី?",
            options = listOf(
                "ជ្រើសរើសឱសថដែលមានប្រសិទ្ធភាព សុវត្ថិភាព និងតម្លៃសមរម្យ ដើម្បីឆ្លើយតបតម្រូវការសុខភាពអាទិភាពរបស់ប្រជាជនភាគច្រើន",
                "ដាក់បញ្ចូលតែឱសថថ្លៃៗបំផុតលើពិភពលោក",
                "ហាមឃាត់ការផលិតឱសថក្នុងស្រុក",
                "សម្រាប់តែមន្ទីរពេទ្យឯកជន"
            ),
            correctIndex = 0,
            explanation = "EML ជួយណែនាំការធ្វើលទ្ធកម្ម ការចែកចាយ និងការចេញវេជ្ជបញ្ជាឱសថសមហេតុផលនៅតាមមូលដ្ឋានសុខាភិបាលសាធារណៈទាំងអស់។",
            reference = "បញ្ជីឱសថសារវន្តជាតិ ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PHARMACY
        ),
        ExamQuestion(
            id = "q_moh_pha_10",
            category = ExamCategory.ADMINISTRATION,
            question = "តើថ្នាំព្យាបាលជំងឺរបេងប្រភេទណាដែលធ្វើឱ្យទឹកនោម ទឹកភ្នែក ឬញើសរបស់អ្នកជំងឺប្តូរទៅជាពណ៌ក្រហម-ទឹកក្រូច (គ្មានគ្រោះថ្នាក់)?",
            options = listOf(
                "Rifampicin",
                "Ethambutol",
                "Isoniazid",
                "Pyrazinamide"
            ),
            correctIndex = 0,
            explanation = "Rifampicin ធ្វើឱ្យទឹកនោមពណ៌ទឹកក្រូច-ក្រហម ដែលឱសថការីត្រូវពន្យល់អ្នកជំងឺទុកមុន ដើម្បីកុំឱ្យអ្នកជំងឺភ័យខ្លាចហើយឈប់លេបថ្នាំរបេង។",
            reference = "ឱសថវិទ្យា និងកម្មវិធីជាតិរបេង (CENAT)",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PHARMACY
        ),
        ExamQuestion(
            id = "q_moh_pha_11",
            category = ExamCategory.ADMINISTRATION,
            question = "តើសញ្ញា «VVM» (Vaccine Vial Monitor) លើដបវ៉ាក់សាំង ប្រើសម្រាប់ពិនិត្យអ្វី?",
            options = listOf(
                "ពិនិត្យមើលថាវ៉ាក់សាំងធ្លាប់ត្រូវកម្តៅលើសកំណត់រហូតខូចគុណភាពឬអត់ (តាមការប្តូរពណ៌ការ៉េខាងក្នុង)",
                "ពិនិត្យតម្លៃវ៉ាក់សាំង",
                "ពិនិត្យទម្ងន់ដបកែវ",
                "ពិនិត្យប្រទេសអ្នកទិញ"
            ),
            correctIndex = 0,
            explanation = "VVM មានដំណាក់កាល ១, ២ (ប្រើបាន) និង ៣, ៤ (ការ៉េខាងក្នុងមានពណ៌ដូច ឬចាស់ជាងរង្វង់ខាងក្រៅ — ហាមប្រើដាច់ខាត)។",
            reference = "គោលការណ៍ប្រព័ន្ធត្រជាក់វ៉ាក់សាំង NIP / MoH",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PHARMACY
        ),
        ExamQuestion(
            id = "q_moh_pha_12",
            category = ExamCategory.ADMINISTRATION,
            question = "តើឱសថបញ្ចុះអាស៊ីតក្រពះក្រុម PPI (ដូចជា Omeprazole) គួរលេបនៅពេលណាទើបមានប្រសិទ្ធភាពខ្ពស់បំផុត?",
            options = listOf(
                "៣០ ទៅ ៦០ នាទីមុនពេលទទួលទានអាហារពេលព្រឹក",
                "ភ្លាមៗក្រោយពេលញ៉ាំអាហាររួច",
                "កណ្តាលអធ្រាត្រ",
                "លេបជាមួយទឹកក្រូចឆ្មារជូរ"
            ),
            correctIndex = 0,
            explanation = "Omeprazole ត្រូវការពេលស្រូបចូលឈាមដើម្បីទប់ស្កាត់ Proton Pump នៅពេលក្រពះចាប់ផ្តើមបញ្ចេញអាស៊ីតពេលញ៉ាំអាហារ ដូច្នេះល្អបំផុតគឺលេប ៣០–៦០ នាទីមុនអាហារ។",
            reference = "ការប្រឹក្សាប្រើប្រាស់ឱសថគ្លីនិក",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PHARMACY
        ),
        ExamQuestion(
            id = "q_moh_pha_13",
            category = ExamCategory.ADMINISTRATION,
            question = "តើឱសថក្រុម Tetracycline (ដូចជា Doxycycline) ហាមប្រើចំពោះក្រុមអ្នកជំងឺណា ព្រោះអាចធ្វើឱ្យធ្មេញលឿងអចិន្ត្រៃយ៍ និងប៉ះពាល់ការលូតលាស់ឆ្អឹង?",
            options = listOf(
                "ស្ត្រីមានផ្ទៃពោះ និងកុមារអាយុក្រោម ៨ ឆ្នាំ",
                "មនុស្សពេញវ័យអាយុ ៣០ ឆ្នាំ",
                "បុរសមានសុខភាពល្អ",
                "អ្នកជំងឺអាយុ ៥០ ឆ្នាំ"
            ),
            correctIndex = 0,
            explanation = "Tetracyclines ភ្ជាប់ជាមួយកាល់ស្យូមក្នុងធ្មេញ និងឆ្អឹងដែលកំពុងលូតលាស់ ដូច្នេះត្រូវហាមប្រើចំពោះស្ត្រីមានផ្ទៃពោះ និងកុមារក្រោម ៨ ឆ្នាំ។",
            reference = "ឱសថវិទ្យាគ្លីនិក",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PHARMACY
        ),
        ExamQuestion(
            id = "q_moh_pha_14",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «ឱសថជេនេរិក» (Generic Medicine) មានលក្ខណៈដូចម្តេចធៀបនឹងឱសថដើម (Originator Brand)?",
            options = listOf(
                "មានសារធាតុសកម្ម កម្រិត ប្រសិទ្ធភាព និងសុវត្ថិភាពស្មើគ្នា (Bioequivalent) ប៉ុន្តែមានតម្លៃសមរម្យជាង",
                "ជាឱសថក្លែងក្លាយគ្មានសារធាតុសកម្ម",
                "មានប្រសិទ្ធភាពតែពាក់កណ្តាល",
                "ហាមប្រើក្នុងមន្ទីរពេទ្យរដ្ឋ"
            ),
            correctIndex = 0,
            explanation = "ឱសថជេនេរិកដែលចុះបញ្ជីត្រឹមត្រូវមានសារធាតុសកម្មដូចគ្នាបេះបិទនឹងឱសថដើម និងជួយកាត់បន្ថយបន្ទុកចំណាយថវិកាសុខាភិបាលបានច្រើន។",
            reference = "គោលនយោបាយឱសថជាតិ MoH",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PHARMACY
        ),
        ExamQuestion(
            id = "q_moh_pha_15",
            category = ExamCategory.ADMINISTRATION,
            question = "តើផលរំខានញឹកញាប់មួយនៃថ្នាំបញ្ចុះសម្ពាធឈាមក្រុម ACE Inhibitors (ដូចជា Enalapril) គឺអ្វី?",
            options = listOf(
                "ក្អកស្ងួតរ៉ាំរ៉ៃ និងអាចកើនកម្រិតប៉ូតាស្យូមក្នុងឈាម",
                "ឡើងជាតិស្ករខ្លាំង",
                "ជ្រុះសក់ទាំងអស់",
                "ងងឹតភ្នែកភ្លាមៗ"
            ),
            correctIndex = 0,
            explanation = "Enalapril បង្កើនកម្រិត Bradykinin ដែលធ្វើឱ្យអ្នកជំងឺខ្លះក្អកស្ងួត។ ក្នុងករណីនោះ វេជ្ជបណ្ឌិតអាចប្តូរទៅក្រុម ARB (ដូចជា Losartan) ជំនួស។",
            reference = "ឱសថវិទ្យាគ្លីនិក — ជំងឺបេះដូងសរសៃឈាម",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PHARMACY
        ),
        ExamQuestion(
            id = "q_moh_pha_16",
            category = ExamCategory.ADMINISTRATION,
            question = "តើទឹកអូរ៉ាល់លីត (ORS) ១ កញ្ចប់ស្តង់ដារ (សម្រាប់លាយទឹក ១ លីត្រ) ក្រោយលាយរួចអាចរក្សាទុកផឹកបានយូរបំផុតប៉ុន្មានម៉ោង?",
            options = listOf(
                "២៤ ម៉ោង (ក្រោយ ២៤ ម៉ោងត្រូវចាក់ចោល និងលាយថ្មី)",
                "៧ ថ្ងៃ",
                "១ ខែ",
                "១ ម៉ោង"
            ),
            correctIndex = 0,
            explanation = "ORS ត្រូវលាយជាមួយទឹកស្អាតដាំពុះទុកឱ្យត្រជាក់តាមបរិមាណកំណត់លើកញ្ចប់ ហើយប្រើក្នុងរយៈពេល ២៤ ម៉ោងដើម្បីបង្ការការដុះមេរោគ។",
            reference = "ការប្រឹក្សាឱសថសាធារណៈ MoH",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PHARMACY
        ),
        ExamQuestion(
            id = "q_moh_pha_17",
            category = ExamCategory.ADMINISTRATION,
            question = "តើថ្នាំបន្សាបពិស (Antidote) សម្រាប់ការពុលថ្នាំសម្លាប់សត្វល្អិតក្រុម Organophosphate គឺជាអ្វី?",
            options = listOf(
                "Atropine (និង Pralidoxime)",
                "Insulin",
                "Iron Sulfate",
                "Aspirin"
            ),
            correctIndex = 0,
            explanation = "Atropine ទប់ស្កាត់ប្រតិកម្ម Muscarinic ធ្ងន់ធ្ងរ (ស្លេស្មច្រើន រួមប្រស្រីភ្នែក បេះដូងយឺត) ក្នុងករណីពុលថ្នាំសម្លាប់សត្វល្អិត Organophosphate។",
            reference = "ឱសថវិទ្យាសង្គ្រោះបន្ទាន់",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PHARMACY
        ),
        ExamQuestion(
            id = "q_moh_pha_18",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «សន្លឹកកាតស្តុកឱសថ» (Stock Card / Bin Card) នៅឃ្លាំងឱសថប្រើសម្រាប់ធ្វើអ្វី?",
            options = listOf(
                "កត់ត្រាច្បាស់លាស់នូវបរិមាណឱសថចូល ចេញ សមតុល្យសល់ លេខឡូតិ៍ និងថ្ងៃផុតកំណត់នៃឱសថនីមួយៗ",
                "សរសេរឈ្មោះអ្នកជំងឺទាំងអស់",
                "កត់ត្រាវត្តមានបុគ្គលិក",
                "ប្រើសម្រាប់វេចខ្ចប់អាហារ"
            ),
            correctIndex = 0,
            explanation = "សន្លឹកកាតស្តុកជួយឱ្យឱសថការីដឹងសមតុល្យជាក់ស្តែង ជៀសវាងការដាច់ស្តុក (Stock-out) ឬស្តុកលើសផុតកំណត់ និងធានាគណនេយ្យភាពឃ្លាំងឱសថ។",
            reference = "សៀវភៅណែនាំគ្រប់គ្រងស្តុកឱសថ MoH",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PHARMACY
        ),
        ExamQuestion(
            id = "q_moh_pha_19",
            category = ExamCategory.ADMINISTRATION,
            question = "តើឱសថប្រភេទណាដែលត្រូវរក្សាទុកក្នុងទូមានសោរចាក់ជិតល្អ និងមានបញ្ជីតាមដានការប្រើប្រាស់តឹងរ៉ឹងបំផុត?",
            options = listOf(
                "ឱសថញៀន និងសារធាតុចិត្តសកម្ម (Narcotics & Psychotropics ដូចជា Morphine, Pethidine, Diazepam)",
                "វីតាមីន C",
                "ទឹកអូរ៉ាល់លីត (ORS)",
                "សំឡីអាល់កុល"
            ),
            correctIndex = 0,
            explanation = "ច្បាប់គ្រប់គ្រងឱសថតម្រូវឱ្យរក្សាទុកឱសថញៀន/ចិត្តសកម្មក្នុងទូចាក់សោរពិសេស មានសៀវភៅបញ្ជីកត់ត្រាការបើក-ចាយច្បាស់លាស់ ដើម្បីការពារការប្រើប្រាស់ខុសច្បាប់។",
            reference = "ច្បាប់ស្តីពីការគ្រប់គ្រងឱសថ និងសារធាតុញៀន",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PHARMACY
        ),
        ExamQuestion(
            id = "q_moh_pha_20",
            category = ExamCategory.ADMINISTRATION,
            question = "តើព័ត៌មានចាំបាច់អ្វីខ្លះដែលត្រូវសរសេរលើស្លាកថង់ឱសថ (Dispensing Label) មុនប្រគល់ជូនអ្នកជំងឺ?",
            options = listOf(
                "ឈ្មោះអ្នកជំងឺ ឈ្មោះឱសថ កម្រិត វិធីប្រើប្រាស់ ពេលវេលាលេប និងកាលបរិច្ឆេទបើកថ្នាំ",
                "គ្រាន់តែសរសេរថា «លេប» មួយម៉ាត់",
                "មិនចាំបាច់សរសេរអ្វីលើស្លាកទេ",
                "សរសេរតែតម្លៃថ្នាំប៉ុណ្ណោះ"
            ),
            correctIndex = 0,
            explanation = "ការដាក់ស្លាកឱសថច្បាស់លាស់ និងការប្រឹក្សាផ្ទាល់មាត់ពីឱសថការី ជួយឱ្យអ្នកជំងឺប្រើថ្នាំត្រឹមត្រូវ មានប្រសិទ្ធភាព និងបង្ការការលេបថ្នាំខុសកម្រិត។",
            reference = "ការអនុវត្តល្អផ្នែកឱសថស្ថាន (GPP Cambodia)",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PHARMACY
        )
    )

    val mohLaboratoryQuestions: List<ExamQuestion> = listOf(
        ExamQuestion(
            id = "q_moh_lab_01",
            category = ExamCategory.ADMINISTRATION,
            question = "តើបំពង់ឈាមគម្របពណ៌ស្វាយ (Lavender/Purple Top — មានសារធាតុ EDTA) ប្រើជាចម្បងសម្រាប់តេស្តមន្ទីរពិសោធន៍អ្វី?",
            options = listOf(
                "តេស្តលោហិតវិទ្យា (CBC - Complete Blood Count) និង HbA1c",
                "តេស្តកំណកឈាម PT/aPTT",
                "តេស្តវាស់កម្រិតជាតិស្ករឈាមដោយ NaF",
                "តេស្តបណ្តុះមេរោគឈាម (Hemoculture)"
            ),
            correctIndex = 0,
            explanation = "បំពង់ EDTA (ពណ៌ស្វាយ) ការពារឈាមកុំឱ្យកកដោយរក្សារូបរាងកោសិកាឈាមបានល្អ សម្រាប់តេស្ត CBC។ ចំណែក Sodium Citrate (ខៀវស្រាល) សម្រាប់ PT/aPTT។",
            reference = "សៀវភៅណែនាំបច្ចេកទេសមន្ទីរពិសោធន៍ BMLS / MoH",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.LABORATORY
        ),
        ExamQuestion(
            id = "q_moh_lab_02",
            category = ExamCategory.ADMINISTRATION,
            question = "តើវិធីជ្រលក់ពណ៌ «Ziehl-Neelsen (AFB Stain)» ប្រើសម្រាប់រកមេរោគបង្កជំងឺអ្វីក្នុងសំណាកកំហាក?",
            options = listOf(
                "មេរោគរបេង (Mycobacterium tuberculosis)",
                "មេរោគគ្រុនឈាម (Dengue Virus)",
                "មេរោគរលាកថ្លើម B",
                "មេរោគផ្តាសាយ"
            ),
            correctIndex = 0,
            explanation = "Ziehl-Neelsen (Acid-Fast Bacilli - AFB) ជ្រលក់មេរោគរបេងឱ្យឃើញជាដំបងពណ៌ក្រហម-ផ្កាឈូកលើផ្ទៃខៀវក្រោមមីក្រូទស្សន៍ ជាវិធីស្នូលរួមជាមួយ GeneXpert។",
            reference = "មជ្ឈមណ្ឌលជាតិរបេង (CENAT) និង BMLS",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.LABORATORY
        ),
        ExamQuestion(
            id = "q_moh_lab_03",
            category = ExamCategory.ADMINISTRATION,
            question = "តើដំណាក់កាលទាំង ៣ នៃដំណើរការពិនិត្យមន្ទីរពិសោធន៍ ដែលដំណាក់កាលណាមួយមានអត្រាកំហុសកើតឡើងច្រើនជាងគេ?",
            options = listOf(
                "Pre-analytical (មុនវិភាគ៖ ការស្នើសុំ ការយកសំណាក ការដាក់ស្លាក និងដឹកជញ្ជូនសំណាក)",
                "Analytical (កំឡុងពេលវិភាគ)",
                "Post-analytical (ក្រោយវិភាគ)",
                "គ្មានដំណាក់កាលណាអាចមានកំហុសទេ"
            ),
            correctIndex = 0,
            explanation = "ស្ថិតិគុណភាពមន្ទីរពិសោធន៍បង្ហាញថា ៦០–៧០% នៃកំហុសកើតឡើងនៅដំណាក់កាល Pre-analytical (ដូចជាដាក់ស្លាកខុស ឈាមបែកគ្រាប់ Hemolysis ឬសំណាកមិនគ្រប់)។",
            reference = "ប្រព័ន្ធគ្រប់គ្រងគុណភាពមន្ទីរពិសោធន៍ (LQMS / WHO)",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.LABORATORY
        ),
        ExamQuestion(
            id = "q_moh_lab_04",
            category = ExamCategory.ADMINISTRATION,
            question = "តើបាក់តេរី «Gram-Positive» និង «Gram-Negative» មានពណ៌អ្វីខ្លះក្រោយជ្រលក់ពណ៌ Gram Stain?",
            options = listOf(
                "Gram-Positive ពណ៌ស្វាយ/ខៀវចាស់ និង Gram-Negative ពណ៌ក្រហម/ផ្កាឈូក",
                "Gram-Positive ពណ៌លឿង និង Gram-Negative ពណ៌បៃតង",
                "ទាំងពីរពណ៌ខ្មៅដូចគ្នា",
                "Gram-Positive ពណ៌ក្រហម និង Gram-Negative ពណ៌ស្វាយ"
            ),
            correctIndex = 0,
            explanation = "បាក់តេរី Gram-Positive មានជញ្ជាំង Peptidoglycan ក្រាស់រក្សាពណ៌ Crystal Violet (ស្វាយ) ឯ Gram-Negative ទទួលពណ៌ Safranin (ក្រហម/ផ្កាឈូក)។",
            reference = "មីក្រូជីវសាស្ត្រវេជ្ជសាស្ត្រ BMLS",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.LABORATORY
        ),
        ExamQuestion(
            id = "q_moh_lab_05",
            category = ExamCategory.ADMINISTRATION,
            question = "តើក្រុមឈាមណាដែលត្រូវបានគេហៅថា «អ្នកផ្តល់កោសិកាឈាមក្រហមសកល» (Universal Red Cell Donor)?",
            options = listOf(
                "ក្រុមឈាម O Negative (O-)",
                "ក្រុមឈាម AB Positive (AB+)",
                "ក្រុមឈាម A Positive (A+)",
                "ក្រុមឈាម B Positive (B+)"
            ),
            correctIndex = 0,
            explanation = "កោសិកាឈាមក្រហម O- គ្មានអង់ទីសែន A, B និង Rh(D) លើផ្ទៃកោសិកា ដូច្នេះមានហានិភ័យប្រតិកម្មទាបបំផុតក្នុងករណីសង្គ្រោះបន្ទាន់។ ឯ AB+ ជាអ្នកទទួលកោសិកាឈាមក្រហមសកល។",
            reference = "មជ្ឈមណ្ឌលជាតិផ្តល់ឈាមកម្ពុជា (NBTC)",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.LABORATORY
        ),
        ExamQuestion(
            id = "q_moh_lab_06",
            category = ExamCategory.ADMINISTRATION,
            question = "តើតេស្តអង់ស៊ីម «ALT (SGPT)» និង «AST (SGOT)» ប្រើជាចម្បងសម្រាប់វាយតម្លៃមុខងារសរីរាង្គណា?",
            options = listOf(
                "ថ្លើម (Liver Function Test)",
                "សួត",
                "ឆ្អឹងខ្នង",
                "ភ្នែក"
            ),
            correctIndex = 0,
            explanation = "ALT និង AST (រួមជាមួយ Bilirubin, ALP, Albumin) ជាសូចនាករសំខាន់វាយតម្លៃការរលាក ឬខូចខាតកោសិកាថ្លើម ជាពិសេស ALT មានភាពជាក់លាក់ខ្ពស់ចំពោះថ្លើម។",
            reference = "ជីវគីមីគ្លីនិក — មន្ទីរពិសោធន៍វេជ្ជសាស្ត្រ",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.LABORATORY
        ),
        ExamQuestion(
            id = "q_moh_lab_07",
            category = ExamCategory.ADMINISTRATION,
            question = "តើតេស្តជីវគីមីឈាម «Creatinine» និង «Urea (BUN)» ប្រើជាចម្បងសម្រាប់វាយតម្លៃមុខងារសរីរាង្គណា?",
            options = listOf(
                "តម្រងនោម (Renal / Kidney Function Test)",
                "ក្រពះ",
                "ស្បែក",
                "ត្រចៀក"
            ),
            correctIndex = 0,
            explanation = "Creatinine ក្នុងសេរ៉ូមឈាមប្រើសម្រាប់គណនា eGFR ដើម្បីវាយតម្លៃសមត្ថភាពច្រោះរបស់តម្រងនោម និងរកឃើញជំងឺខ្សោយតម្រងនោម។",
            reference = "ជីវគីមីគ្លីនិក — មន្ទីរពិសោធន៍វេជ្ជសាស្ត្រ",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.LABORATORY
        ),
        ExamQuestion(
            id = "q_moh_lab_08",
            category = ExamCategory.ADMINISTRATION,
            question = "តើកែវពង្រីក (Objective Lens) ណានៃមីក្រូទស្សន៍ដែលត្រូវប្រើជាមួយ «ប្រេង Immersion Oil» ដើម្បីពិនិត្យបាក់តេរី និងប៉ារ៉ាស៊ីតគ្រុនចាញ់?",
            options = listOf(
                "100x (Oil Immersion Objective)",
                "4x",
                "10x",
                "40x"
            ),
            correctIndex = 0,
            explanation = "កែវ 100x ត្រូវប្រើជាមួយ Immersion Oil ដើម្បីកាត់បន្ថយការបត់ពន្លឺ និងផ្តល់រូបភាពច្បាស់ល្អ (ពង្រីកសរុប 1000x ពេលផ្សំជាមួយ Eyepiece 10x)។",
            reference = "បច្ចេកទេសមីក្រូទស្សន៍ BMLS",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.LABORATORY
        ),
        ExamQuestion(
            id = "q_moh_lab_09",
            category = ExamCategory.ADMINISTRATION,
            question = "តើការត្រួតពិនិត្យគុណភាពផ្ទៃក្នុង (IQC - Internal Quality Control) ក្នុងមន្ទីរពិសោធន៍ មានគោលបំណងអ្វី?",
            options = listOf(
                "ផ្ទៀងផ្ទាត់ភាពត្រឹមត្រូវ និងស្ថិរភាពនៃម៉ាស៊ីន/សារធាតុគីមីប្រចាំថ្ងៃ មុននឹងចេញលទ្ធផលជូនអ្នកជំងឺ",
                "រាប់ចំនួនតុ និងកៅអីក្នុងបន្ទប់ពិសោធន៍",
                "តុបតែងបន្ទប់ពិសោធន៍ឱ្យស្អាត",
                "កាត់បន្ថយចំនួនបុគ្គលិក"
            ),
            correctIndex = 0,
            explanation = "IQC ប្រើសំណាក Control ដើម្បីតាមដានភាពសុក្រឹតប្រចាំថ្ងៃ ចំណែក EQA (External Quality Assessment) ប្រៀបធៀបសមត្ថភាពជាមួយមន្ទីរពិសោធន៍យោងជាតិ។",
            reference = "ស្តង់ដារគុណភាពមន្ទីរពិសោធន៍ជាតិ (BMLS / ISO 15189)",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.LABORATORY
        ),
        ExamQuestion(
            id = "q_moh_lab_10",
            category = ExamCategory.ADMINISTRATION,
            question = "តើការដាក់ស្លាកលើបំពង់សំណាកឈាមអ្នកជំងឺ ត្រូវធ្វើនៅពេលណាទើបត្រឹមត្រូវតាមស្តង់ដារសុវត្ថិភាព?",
            options = listOf(
                "ដាក់ស្លាកភ្លាមៗនៅចំពោះមុខអ្នកជំងឺ ដោយផ្ទៀងផ្ទាត់អត្តសញ្ញាណយ៉ាងតិច ២ ចំណុច (ឈ្មោះពេញ និងលេខកូដ/ថ្ងៃខែឆ្នាំកំណើត)",
                "យកឈាមអ្នកជំងឺ ១០ នាក់រួចសឹមមកបិទស្លាកជុំគ្នា",
                "មិនចាំបាច់បិទស្លាកលើបំពង់ទេ គ្រាន់តែចាំក្នុងចិត្ត",
                "សរសេរតែពាក្យ «ឈាម» លើបំពង់"
            ),
            correctIndex = 0,
            explanation = "ការផ្ទៀងផ្ទាត់អត្តសញ្ញាណ ២ ចំណុច និងបិទស្លាកភ្លាមៗចំពោះមុខអ្នកជំងឺ ការពារកំហុសច្រឡំសំណាកអ្នកជំងឺដែលអាចនាំឱ្យព្យាបាលខុស។",
            reference = "ស្តង់ដារ Pre-analytical មន្ទីរពិសោធន៍វេជ្ជសាស្ត្រ",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.LABORATORY
        ),
        ExamQuestion(
            id = "q_moh_lab_11",
            category = ExamCategory.ADMINISTRATION,
            question = "តើតេស្ត «GeneXpert MTB/RIF» ដែលប្រើនៅតាមមន្ទីរពេទ្យបង្អែកកម្ពុជា អាចរកឃើញអ្វីខ្លះក្នុងរយៈពេលប្រហែល ២ ម៉ោង?",
            options = listOf(
                "វត្តមាន DNA មេរោគរបេង និងភាពស៊ាំនឹងថ្នាំ Rifampicin",
                "ក្រុមឈាម ABO",
                "កម្រិតជាតិខ្លាញ់ Cholesterol",
                "ជំងឺទឹកនោមផ្អែម"
            ),
            correctIndex = 0,
            explanation = "GeneXpert ជាតេស្តម៉ូលេគុលរហ័សដែលមានភាពជាក់លាក់ខ្ពស់ជាងកញ្ចក់កំហាកធម្មតា ហើយអាចរកឃើញរបេងស៊ាំថ្នាំ Rifampicin ភ្លាមៗ។",
            reference = "មជ្ឈមណ្ឌលជាតិរបេង (CENAT)",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.LABORATORY
        ),
        ExamQuestion(
            id = "q_moh_lab_12",
            category = ExamCategory.ADMINISTRATION,
            question = "តើការជ្រលក់ពណ៌ «Giemsa» លើកញ្ចក់ឈាមក្រាស់ និងស្តើង (Thick & Thin Blood Smear) ជាស្តង់ដារមាសសម្រាប់រកមេរោគជំងឺអ្វី?",
            options = listOf(
                "ប៉ារ៉ាស៊ីតជំងឺគ្រុនចាញ់ (Plasmodium spp.)",
                "វីរុស HIV",
                "បាក់តេរីរបេង",
                "ជំងឺរលាកថ្លើម C"
            ),
            correctIndex = 0,
            explanation = "កញ្ចក់ឈាមក្រាស់ជួយរកវត្តមាន និងរាប់ដង់ស៊ីតេប៉ារ៉ាស៊ីតគ្រុនចាញ់បានលឿន ឯកញ្ចក់ឈាមស្តើងជួយកំណត់ប្រភេទ (P. falciparum, P. vivax ។ល។) បានច្បាស់។",
            reference = "មជ្ឈមណ្ឌលជាតិប្រយុទ្ធនឹងជំងឺគ្រុនចាញ់ (CNM)",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.LABORATORY
        ),
        ExamQuestion(
            id = "q_moh_lab_13",
            category = ExamCategory.ADMINISTRATION,
            question = "តើប្លាកែត (Platelet Count) ធម្មតាក្នុងឈាមមនុស្សពេញវ័យ ស្ថិតក្នុងចន្លោះប៉ុន្មាន?",
            options = listOf(
                "150,000 – 450,000 /µL (150 – 450 × 10⁹/L)",
                "10,000 – 30,000 /µL",
                "4,000 – 10,000 /µL",
                "1,000,000 – 2,000,000 /µL"
            ),
            correctIndex = 0,
            explanation = "កម្រិតប្លាកែតធម្មតាគឺ 150,000–450,000 /µL។ ការធ្លាក់ចុះប្លាកែតខ្លាំង (<100,000 /µL) ជាសញ្ញាសំខាន់មួយក្នុងការតាមដានជំងឺគ្រុនឈាម។",
            reference = "លោហិតវិទ្យាគ្លីនិក (Hematology)",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.LABORATORY
        ),
        ExamQuestion(
            id = "q_moh_lab_14",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «Biological Safety Cabinet (BSC)» ក្នុងបន្ទប់ពិសោធន៍មីក្រូជីវសាស្ត្រ មានតួនាទីការពារអ្វីខ្លះ?",
            options = listOf(
                "ការពារអ្នកបច្ចេកទេស បរិស្ថាន និងសំណាកពិសោធន៍ពីការឆ្លងមេរោគតាមលំហអាកាស (Aerosols)",
                "ប្រើសម្រាប់ទុកអាហារថ្ងៃត្រង់បុគ្គលិក",
                "ប្រើសម្រាប់កម្តៅទឹកផឹក",
                "ប្រើសម្រាប់ថតកាំរស្មីអ៊ិច"
            ),
            correctIndex = 0,
            explanation = "BSC (ជាពិសេស Class II) ប្រើតម្រង HEPA Filter ដើម្បីការពារបុគ្គលិកមន្ទីរពិសោធន៍ និងបរិស្ថាននៅពេលធ្វើការជាមួយសំណាកឆ្លងរោគដូចជាកំហាករបេង។",
            reference = "ស្តង់ដារសុវត្ថិភាពជីវសាស្ត្រមន្ទីរពិសោធន៍ (WHO Biosafety)",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.LABORATORY
        ),
        ExamQuestion(
            id = "q_moh_lab_15",
            category = ExamCategory.ADMINISTRATION,
            question = "តើកំហាប់សូលុយស្យុងទឹកអូសាវ៉ែល (Sodium Hypochlorite / Chlorine) ស្តង់ដារសម្រាប់សម្លាប់មេរោគលើតុពិសោធន៍ដែលប្រឡាក់ឈាមកំពប់ គឺប៉ុន្មានភាគរយ?",
            options = listOf(
                "០.៥% (5,000 ppm) ទុករយៈពេលយ៉ាងតិច ១០ នាទី",
                "០.០០១%",
                "៥០%",
                "ទឹកធម្មតាគ្មានសារធាតុសម្លាប់មេរោគ"
            ),
            correctIndex = 0,
            explanation = "តាមគោលការណ៍ IPC កម្ពុជា សូលុយស្យុងក្លរីន ០.៥% ប្រើសម្រាប់សម្លាប់មេរោគលើផ្ទៃប្រឡាក់ឈាម ឬសារធាតុរាវជីវសាស្ត្រ ហើយត្រូវលាយប្រើថ្មីប្រចាំថ្ងៃ។",
            reference = "គោលការណ៍ IPC និង Biosafety ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.LABORATORY
        ),
        ExamQuestion(
            id = "q_moh_lab_16",
            category = ExamCategory.ADMINISTRATION,
            question = "តើសំណាកទឹកនោមប្រភេទណាដែលសមស្របបំផុតសម្រាប់ការពិនិត្យទឹកនោមទូទៅ និងបណ្តុះមេរោគទឹកនោម (Urine Culture)?",
            options = listOf(
                "ទឹកនោមពាក់កណ្តាលទីពេលព្រឹក (Clean-Catch Midstream Urine) ដាក់ក្នុងកំប៉ុងស្អាត/ស្តេរីល",
                "ទឹកនោមដំណក់ដំបូងដោយមិនលាងសម្អាត",
                "ទឹកនោមដែលទុកចោល ២៤ ម៉ោងនៅសីតុណ្ហភាពក្តៅ",
                "ទឹកនោមលាយជាមួយទឹកស្អាត"
            ),
            correctIndex = 0,
            explanation = "Clean-Catch Midstream Urine កាត់បន្ថយការប្រឡាក់បាក់តេរីពីស្បែកខាងក្រៅ ហើយគួរវិភាគក្នុងរយៈពេល ១–២ ម៉ោង (ឬរក្សាទុកត្រជាក់ ២–៨°C)។",
            reference = "បច្ចេកទេសយកសំណាកមន្ទីរពិសោធន៍ BMLS",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.LABORATORY
        ),
        ExamQuestion(
            id = "q_moh_lab_17",
            category = ExamCategory.ADMINISTRATION,
            question = "តើការបង្កើន «Hemolysis» (កោសិកាឈាមក្រហមបែក) ក្នុងសំណាកឈាម ធ្វើឱ្យតម្លៃសារធាតុណាមួយកើនឡើងខុសពីការពិតខ្លាំងបំផុត?",
            options = listOf(
                "ប៉ូតាស្យូម (Potassium - K+) និង LDH",
                "កម្រិតជាតិស្ករ (Glucose)",
                "កម្រិតក្រុមឈាម ABO",
                "កម្រិតទម្ងន់អ្នកជំងឺ"
            ),
            correctIndex = 0,
            explanation = "ប៉ូតាស្យូមមានកំហាប់ខ្ពស់ខ្លាំងនៅខាងក្នុងកោសិកាឈាមក្រហម ដូច្នេះពេលសំណាកមាន Hemolysis (ដោយសារបូមឈាមតឹងពេក ឬក្រឡុកខ្លាំង) តម្លៃ K+ នឹងខ្ពស់ក្លែងក្លាយ ហើយត្រូវស្នើសុំយកសំណាកថ្មី។",
            reference = "ជីវគីមីគ្លីនិក និង Pre-analytical QC",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.LABORATORY
        ),
        ExamQuestion(
            id = "q_moh_lab_18",
            category = ExamCategory.ADMINISTRATION,
            question = "តើតេស្ត «NS1 Antigen» ក្នុងតេស្តរហ័សគ្រុនឈាម (Dengue RDT) មានប្រសិទ្ធភាពរកឃើញខ្ពស់បំផុតនៅថ្ងៃទីប៉ុន្មាននៃការគ្រុនក្តៅ?",
            options = listOf(
                "ថ្ងៃទី ១ ដល់ថ្ងៃទី ៥ នៃការគ្រុនក្តៅ",
                "ថ្ងៃទី ១៥ ដល់ថ្ងៃទី ៣០",
                "៦ ខែក្រោយជាសះស្បើយ",
                "មុនពេលឆ្លងវីរុស"
            ),
            correctIndex = 0,
            explanation = "NS1 Antigen ចេញមកក្នុងឈាមតាំងពីថ្ងៃទី ១–៥ នៃការគ្រុនក្តៅ ចំណែកអង់ទីគ័រ IgM ចាប់ផ្តើមឡើងខ្ពស់ចាប់ពីថ្ងៃទី ៤–៥ ឡើងទៅ។",
            reference = "គោលការណ៍រោគវិនិច្ឆ័យគ្រុនឈាម MoH",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.LABORATORY
        ),
        ExamQuestion(
            id = "q_moh_lab_19",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «Autoclave» សម្រាប់សម្លាប់មេរោគឧបករណ៍ និងសំណល់បណ្តុះមេរោគ ដំណើរការតាមស្តង់ដារសីតុណ្ហភាព និងរយៈពេលប៉ុន្មាន?",
            options = listOf(
                "១២១°C ក្រោមសម្ពាធ 15 psi រយៈពេល ១៥–២០ នាទី",
                "៦០°C រយៈពេល ៥ នាទី",
                "១០០°C គ្មានសម្ពាធ រយៈពេល ២ នាទី",
                "៣៧°C រយៈពេល ១ ម៉ោង"
            ),
            correctIndex = 0,
            explanation = "ការសម្លាប់មេរោគដោយចំហាយទឹកមានសម្ពាធ (Autoclave 121°C, 15 psi, 15–20 នាទី) អាចសម្លាប់បាក់តេរី វីរុស និងស្ព័របាក់តេរីបានទាំងស្រុង។",
            reference = "ស្តង់ដារសុវត្ថិភាពជីវសាស្ត្រ BMLS",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.LABORATORY
        ),
        ExamQuestion(
            id = "q_moh_lab_20",
            category = ExamCategory.ADMINISTRATION,
            question = "តើការប្រើ «Critical Value» (តម្លៃគ្រោះថ្នាក់បន្ទាន់ ដូចជាជាតិស្ករឈាម 35 mg/dL ឬប៉ូតាស្យូម 6.8 mmol/L) តម្រូវឱ្យអ្នកបច្ចេកទេសមន្ទីរពិសោធន៍ធ្វើអ្វីភ្លាមៗ?",
            options = listOf(
                "ផ្ទៀងផ្ទាត់ភាពត្រឹមត្រូវ រួចទូរស័ព្ទជូនដំណឹងភ្លាមៗដល់វេជ្ជបណ្ឌិតព្យាបាល និងកត់ត្រាការរាយការណ៍ទុក",
                "រង់ចាំបញ្ជូនលទ្ធផលនៅថ្ងៃស្អែក",
                "លាក់លទ្ធផលមិនប្រាប់អ្នកណា",
                "បង្ហោះលទ្ធផលលើបណ្តាញសង្គម"
            ),
            correctIndex = 0,
            explanation = "ការរាយការណ៍ Critical Value ភ្លាមៗជាស្តង់ដារគុណភាពមន្ទីរពិសោធន៍ដើម្បីជួយវេជ្ជបណ្ឌិតសង្គ្រោះជីវិតអ្នកជំងឺបានទាន់ពេលវេលា។",
            reference = "ស្តង់ដារគុណភាពមន្ទីរពិសោធន៍ជាតិ (BMLS)",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.LABORATORY
        )
    )

    val mohPublicHealthQuestions: List<ExamQuestion> = listOf(
        ExamQuestion(
            id = "q_moh_pub_01",
            category = ExamCategory.ADMINISTRATION,
            question = "តើកញ្ចប់សេវាសុខាភិបាល «MPA» (Minimum Package of Activities) ត្រូវបានផ្តល់ជូននៅមូលដ្ឋានសុខាភិបាលកម្រិតណា?",
            options = listOf(
                "មណ្ឌលសុខភាព (Health Center)",
                "មន្ទីរពេទ្យជាតិនៅភ្នំពេញតែប៉ុណ្ណោះ",
                "ក្រសួងសេដ្ឋកិច្ច និងហិរញ្ញវត្ថុ",
                "ឱសថស្ថានឯកជន"
            ),
            correctIndex = 0,
            explanation = "ក្នុងប្រព័ន្ធសុខាភិបាលកម្ពុជា មណ្ឌលសុខភាពផ្តល់កញ្ចប់សេវាអប្បបរមា (MPA) ឯមន្ទីរពេទ្យបង្អែកផ្តល់កញ្ចប់សេវាបំពេញបន្ថែម (CPA កម្រិត ១, ២, ៣)។",
            reference = "ផែនការយុទ្ធសាស្ត្រសុខាភិបាលជាតិ (HSP4)",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PUBLIC_HEALTH
        ),
        ExamQuestion(
            id = "q_moh_pub_02",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «អត្រាឈឺថ្មី» (Incidence Rate) ក្នុងរោគរាតត្បាតវិទ្យា វាស់វែងអ្វី?",
            options = listOf(
                "ចំនួនករណីជំងឺកើតថ្មីក្នុងចំណោមប្រជាជនប្រឈម ក្នុងរយៈពេលជាក់លាក់ណាមួយ",
                "ចំនួនករណីជំងឺទាំងចាស់ទាំងថ្មីសរុបនៅពេលណាមួយ (Prevalence)",
                "ចំនួនគ្រែពេទ្យសរុបក្នុងខេត្ត",
                "ចំនួនគ្រូពេទ្យដែលចូលនិវត្តន៍"
            ),
            correctIndex = 0,
            explanation = "Incidence វាស់ករណីថ្មីៗក្នុងរយៈពេលកំណត់ (វាស់ហានិភ័យនៃការកើតជំងឺ) ចំណែក Prevalence វាស់ករណីសរុបទាំងចាស់ទាំងថ្មី (វាស់បន្ទុកជំងឺ)។",
            reference = "រោគរាតត្បាតវិទ្យាមូលដ្ឋាន — NIPH Cambodia",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PUBLIC_HEALTH
        ),
        ExamQuestion(
            id = "q_moh_pub_03",
            category = ExamCategory.ADMINISTRATION,
            question = "តើការបង្ការជំងឺ «កម្រិតទី១» (Primary Prevention) សំដៅលើសកម្មភាពអ្វី?",
            options = listOf(
                "ការទប់ស្កាត់កុំឱ្យជំងឺកើតឡើងតាំងពីដំបូង ដូចជាការចាក់វ៉ាក់សាំង ការអប់រំសុខភាព និងអនាម័យទឹកស្អាត",
                "ការពិនិត្យស្វែងរកជំងឺដំណាក់កាលដំបូង (Screening — កម្រិតទី២)",
                "ការស្តារនីតិសម្បទាអ្នកពិការក្រោយជំងឺ (កម្រិតទី៣)",
                "ការវះកាត់ព្យាបាលជំងឺធ្ងន់ធ្ងរ"
            ),
            correctIndex = 0,
            explanation = "កម្រិតបង្ការទាំង ៣៖ ទី១ = បង្ការមុនកើតជំងឺ (វ៉ាក់សាំង, អនាម័យ), ទី២ = រកឃើញ និងព្យាបាលទាន់ពេល (Screening), ទី៣ = កាត់បន្ថយពិការភាព និងស្តារនីតិសម្បទា។",
            reference = "សុខភាពសាធារណៈមូលដ្ឋាន NIPH",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PUBLIC_HEALTH
        ),
        ExamQuestion(
            id = "q_moh_pub_04",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «ប្រព័ន្ធព័ត៌មានសុខាភិបាល» (HMIS) របស់ក្រសួងសុខាភិបាល ប្រើសម្រាប់ធ្វើអ្វី?",
            options = listOf(
                "ប្រមូល វិភាគ និងរាយការណ៍ទិន្នន័យសុខភាពជាប្រចាំ ដើម្បីតាមដានសេវា និងរៀបចំផែនការសុខាភិបាលផ្អែកលើភស្តុតាង",
                "គ្រប់គ្រងពន្ធដារក្រុមហ៊ុន",
                "គ្រប់គ្រងការចុះឈ្មោះបោះឆ្នោត",
                "កត់ត្រាការលក់ទំនិញតាមផ្សារ"
            ),
            correctIndex = 0,
            explanation = "HMIS (Health Management Information System) ប្រមូលទិន្នន័យពីមណ្ឌលសុខភាព និងមន្ទីរពេទ្យទូទាំងប្រទេស ដើម្បីជួយដល់ការសម្រេចចិត្តគោលនយោបាយសុខាភិបាល។",
            reference = "នាយកដ្ឋានផែនការ និងព័ត៌មានសុខាភិបាល (DPHI / MoH)",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PUBLIC_HEALTH
        ),
        ExamQuestion(
            id = "q_moh_pub_05",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «ការគ្របដណ្តប់សុខភាពជាសកល» (Universal Health Coverage - UHC) មានគោលដៅស្នូលអ្វី?",
            options = listOf(
                "ធានាថាប្រជាជនគ្រប់រូបទទួលបានសេវាសុខាភិបាលប្រកបដោយគុណភាព ដោយមិនជួបប្រទះការលំបាកផ្នែកហិរញ្ញវត្ថុធ្ងន់ធ្ងរ",
                "ផ្តល់សេវាពេទ្យតែអ្នកមានប្រាក់ចំណូលខ្ពស់",
                "បិទមណ្ឌលសុខភាពនៅជនបទ",
                "ដំឡើងថ្លៃសេវាព្យាបាលគ្រប់ប្រភេទ"
            ),
            correctIndex = 0,
            explanation = "កម្ពុជាជំរុញ UHC តាមរយៈមូលនិធិសមធម៌សុខាភិបាល (HEF) សម្រាប់គ្រួសារក្រីក្រ និងរបបថែទាំសុខភាព ប.ស.ស. (NSSF) សម្រាប់មន្ត្រី កម្មករ និងបុគ្គលស្វ័យនិយោជន៍។",
            reference = "ផែនទីបង្ហាញផ្លូវឆ្ពោះទៅរកការគ្របដណ្តប់សុខភាពជាសកលកម្ពុជា ២០២៤–២០៣៥",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PUBLIC_HEALTH
        ),
        ExamQuestion(
            id = "q_moh_pub_06",
            category = ExamCategory.ADMINISTRATION,
            question = "តើលេខទូរស័ព្ទទាន់ហេតុការណ៍ឥតគិតថ្លៃ «១១៥» របស់នាយកដ្ឋានប្រយុទ្ធនឹងជំងឺឆ្លង (CDC) ក្រសួងសុខាភិបាល ប្រើសម្រាប់អ្វី?",
            options = listOf(
                "រាយការណ៍ការសង្ស័យផ្ទុះជំងឺឆ្លងរាតត្បាត និងសុំព័ត៌មានសុខភាពសាធារណៈបន្ទាន់ ២៤ ម៉ោង",
                "ហៅឡានពន្លត់អគ្គិភ័យ",
                "បង់វិក្កយបត្រអគ្គិសនី",
                "កក់សំបុត្រឡានក្រុង"
            ),
            correctIndex = 0,
            explanation = "ប្រព័ន្ធទូរស័ព្ទទាន់ហេតុការណ៍ ១១៥ (CamEWARN) ជួយឱ្យពលរដ្ឋ និងបុគ្គលិកសុខាភិបាលរាយការណ៍ព្រឹត្តិការណ៍ជំងឺឆ្លងបានភ្លាមៗ ដើម្បីក្រុមឆ្លើយតបបន្ទាន់ (RRT) ចុះអន្តរាគមន៍។",
            reference = "នាយកដ្ឋានប្រយុទ្ធនឹងជំងឺឆ្លង (CDC Cambodia)",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PUBLIC_HEALTH
        ),
        ExamQuestion(
            id = "q_moh_pub_07",
            category = ExamCategory.ADMINISTRATION,
            question = "តើអ្វីទៅជា «ការផ្ទុះជំងឺ» (Outbreak / Epidemic) ក្នុងរោគរាតត្បាតវិទ្យា?",
            options = listOf(
                "ការកើនឡើងចំនួនករណីជំងឺលើសពីកម្រិតធម្មតាដែលរំពឹងទុក នៅក្នុងតំបន់ និងរយៈពេលជាក់លាក់ណាមួយ",
                "ការកើតជំងឺតែ ១ ករណីរៀងរាល់ឆ្នាំដូចធម្មតា",
                "ការបើកសម្ពោធមណ្ឌលសុខភាពថ្មី",
                "ការចុះចាក់វ៉ាក់សាំងតាមសាលារៀន"
            ),
            correctIndex = 0,
            explanation = "ការកំណត់ Outbreak ជួយឱ្យប្រព័ន្ធតាមដានជំងឺចាប់ផ្តើមការស៊ើបអង្កេត (Outbreak Investigation) និងវិធានការទប់ស្កាត់ទាន់ពេលវេលា។",
            reference = "រោគរាតត្បាតវិទ្យា — CDC / NIPH Cambodia",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PUBLIC_HEALTH
        ),
        ExamQuestion(
            id = "q_moh_pub_08",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «ស្រុកប្រតិបត្តិសុខាភិបាល» (Operational District - OD) ក្នុងរចនាសម្ព័ន្ធសុខាភិបាលកម្ពុជា មានតួនាទីអ្វី?",
            options = listOf(
                "គ្រប់គ្រង និងសម្របសម្រួលប្រតិបត្តិការសេវារបស់មន្ទីរពេទ្យបង្អែក និងមណ្ឌលសុខភាពក្នុងដែនសមត្ថកិច្ចរបស់ខ្លួន",
                "បង្កើតច្បាប់រដ្ឋធម្មនុញ្ញ",
                "ដឹកនាំកងទ័ពតាមព្រំដែន",
                "ប្រមូលពន្ធគយ"
            ),
            correctIndex = 0,
            explanation = "ស្រុកប្រតិបត្តិ (OD) ជាអង្គភាពគ្រប់គ្រងស្នូលនៅថ្នាក់មូលដ្ឋាន ដែលភ្ជាប់បណ្តាញបញ្ជូនអ្នកជំងឺរវាងមណ្ឌលសុខភាព (MPA) និងមន្ទីរពេទ្យបង្អែក (CPA)។",
            reference = "រចនាសម្ព័ន្ធប្រព័ន្ធសុខាភិបាលកម្ពុជា MoH",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PUBLIC_HEALTH
        ),
        ExamQuestion(
            id = "q_moh_pub_09",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «មូលនិធិសមធម៌សុខាភិបាល» (Health Equity Fund - HEF) គាំទ្រក្រុមប្រជាជនណាជាចម្បង?",
            options = listOf(
                "គ្រួសារក្រីក្រមានប័ណ្ណសមធម៌ (IDPoor ១ និង ២) និងក្រុមងាយរងគ្រោះ ដើម្បីទទួលសេវាសុខាភិបាលសាធារណៈដោយឥតគិតថ្លៃ",
                "តែពាណិជ្ជករអន្តរជាតិ",
                "តែភ្ញៀវទេសចរបរទេស",
                "តែម្ចាស់ក្រុមហ៊ុនធំៗ"
            ),
            correctIndex = 0,
            explanation = "មូលនិធិសមធម៌សុខាភិបាលជួយទូទាត់ថ្លៃសេវាព្យាបាល សោហ៊ុយធ្វើដំណើរ និងអាហារសម្រាប់គ្រួសារក្រីក្រ ដើម្បីលុបបំបាត់ឧបសគ្គហិរញ្ញវត្ថុក្នុងការមកទទួលសេវាពេទ្យ។",
            reference = "ទីភ្នាក់ងារជាតិបញ្ជាក់ចំណាយ (PCA) / MoH",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PUBLIC_HEALTH
        ),
        ExamQuestion(
            id = "q_moh_pub_10",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «គោលការណ៍សុខភាពតែមួយ» (One Health Approach) ផ្តោតលើការសហការរវាងវិស័យសំខាន់ ៣ ណាខ្លះ?",
            options = listOf(
                "សុខភាពមនុស្ស សុខភាពសត្វ និងសុខភាពបរិស្ថាន",
                "សំណង់ ទេសចរណ៍ និងកីឡា",
                "ធនាគារ ពន្ធដារ និងគយ",
                "ដឹកជញ្ជូន ប្រៃសណីយ៍ និងអាកាសចរណ៍"
            ),
            correctIndex = 0,
            explanation = "One Health ភ្ជាប់ក្រសួងសុខាភិបាល ក្រសួងកសិកម្ម និងក្រសួងបរិស្ថាន ដើម្បីបង្ការ និងទប់ស្កាត់ជំងឺឆ្លងពីសត្វមកមនុស្ស (Zoonoses ដូចជាផ្តាសាយបក្សី ឆ្កែឆ្កួត) និងភាពស៊ាំថ្នាំផ្សះ។",
            reference = "គោលនយោបាយ One Health កម្ពុជា",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PUBLIC_HEALTH
        ),
        ExamQuestion(
            id = "q_moh_pub_11",
            category = ExamCategory.ADMINISTRATION,
            question = "តើអ្វីទៅជា «អត្រាមរណភាពមាតា» (Maternal Mortality Ratio - MMR)?",
            options = listOf(
                "ចំនួនមរណភាពមាតាពាក់ព័ន្ធការមានផ្ទៃពោះ ឬសម្រាល ក្នុងចំណោមទារកកើតរស់ ១០០,០០០ នាក់",
                "ចំនួនមរណភាពកុមារអាយុក្រោម ៥ ឆ្នាំក្នុង ១,០០០ នាក់",
                "ចំនួនប្រជាជនសរុបក្នុងប្រទេស",
                "ចំនួនស្ត្រីរៀបការក្នុងមួយឆ្នាំ"
            ),
            correctIndex = 0,
            explanation = "MMR ជាសូចនាករសំខាន់បំផុតមួយនៃ SDG 3 (គោលដៅកាត់បន្ថយឱ្យទាបជាង ៧០ ក្នុង ១០០,០០០ កំណើតរស់នៅឆ្នាំ ២០៣០) ដែលឆ្លុះបញ្ចាំងគុណភាពសេវាសម្ភព។",
            reference = "សូចនាករសុខភាពជាតិ និង SDG 3",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PUBLIC_HEALTH
        ),
        ExamQuestion(
            id = "q_moh_pub_12",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «Herd Immunity» (ភាពស៊ាំសហគមន៍) កើតឡើងនៅពេលណា?",
            options = listOf(
                "នៅពេលសមាមាត្រខ្ពស់នៃប្រជាជនទទួលបានភាពស៊ាំ (ភាគច្រើនតាមការចាក់វ៉ាក់សាំង) ដែលកាត់ផ្តាច់ការឆ្លងរាលដាល និងការពារអ្នកមិនទាន់មានភាពស៊ាំផងដែរ",
                "នៅពេលគ្មានអ្នកណាចាក់វ៉ាក់សាំងសោះ",
                "នៅពេលបិទសាលារៀន ១ ថ្ងៃ",
                "នៅពេលមនុស្សម្នាក់ញ៉ាំវីតាមីន"
            ),
            correctIndex = 0,
            explanation = "ការសម្រេចបានអត្រាគ្របដណ្តប់វ៉ាក់សាំងខ្ពស់ (ឧ. ≥៩៥% សម្រាប់កញ្ជ្រឹល) បង្កើតភាពស៊ាំសហគមន៍ដែលការពារទារកតូចៗ និងអ្នកខ្សោយប្រព័ន្ធការពារ។",
            reference = "កម្មវិធីជាតិផ្តល់ថ្នាំបង្ការ (NIP / MoH)",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PUBLIC_HEALTH
        ),
        ExamQuestion(
            id = "q_moh_pub_13",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «ប្រព័ន្ធបញ្ជូនអ្នកជំងឺ» (Referral System) ដ៏មានប្រសិទ្ធភាពក្នុងប្រព័ន្ធសុខាភិបាល មានលក្ខណៈដូចម្តេច?",
            options = listOf(
                "មានការជួយសង្គ្រោះបឋម លិខិតបញ្ជូនច្បាស់លាស់ ទំនាក់ទំនងជូនដំណឹងមុនទៅមន្ទីរពេទ្យទទួល និងមានរថយន្តសង្គ្រោះសមស្រប",
                "ប្រាប់អ្នកជំងឺឱ្យរកផ្លូវទៅមន្ទីរពេទ្យធំដោយខ្លួនឯងដោយគ្មានលិខិតបញ្ជូន",
                "រង់ចាំដល់អ្នកជំងឺសន្លប់ធ្ងន់ធ្ងរទើបគិតគូរ",
                "មិនចាំបាច់បញ្ជូនអ្នកជំងឺធ្ងន់ធ្ងរឡើយ"
            ),
            correctIndex = 0,
            explanation = "ប្រព័ន្ធបញ្ជូនទ្វេទិស (ពីមណ្ឌលសុខភាពទៅមន្ទីរពេទ្យបង្អែក និងត្រឡប់មកតាមដានបន្ត) ជួយសង្គ្រោះជីវិតអ្នកជំងឺ និងប្រើប្រាស់ធនធានមន្ទីរពេទ្យមានប្រសិទ្ធភាព។",
            reference = "គោលការណ៍ប្រព័ន្ធបញ្ជូនអ្នកជំងឺ ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PUBLIC_HEALTH
        ),
        ExamQuestion(
            id = "q_moh_pub_14",
            category = ExamCategory.ADMINISTRATION,
            question = "តើវិធានការ «WASH» ក្នុងសុខភាពសាធារណៈ តំណាងឱ្យធាតុសំខាន់ ៣ អ្វីខ្លះ?",
            options = listOf(
                "Water (ទឹកស្អាត), Sanitation (បង្គន់អនាម័យ), Hygiene (អនាម័យផ្ទាល់ខ្លួនដូចជាលាងដៃនឹងសាប៊ូ)",
                "Work, Air, Sleep, Health",
                "Weight, Age, Sex, Height",
                "Ward, Ambulance, Surgery, Hospital"
            ),
            correctIndex = 0,
            explanation = "ការលើកកម្ពស់ WASH នៅសហគមន៍ សាលារៀន និងមូលដ្ឋានសុខាភិបាល ជួយកាត់បន្ថយជំងឺរាក ជំងឺដង្កូវព្រូន និងកង្វះអាហារូបត្ថម្ភកុមារយ៉ាងខ្លាំង។",
            reference = "សុខភាពបរិស្ថាន និងសុខភាពសាធារណៈ MoH",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PUBLIC_HEALTH
        ),
        ExamQuestion(
            id = "q_moh_pub_15",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «កត្តាហានិភ័យចម្បងទាំង ៤» ដែលអាចបង្ការបាននៃជំងឺមិនឆ្លង (NCDs) រួមមានអ្វីខ្លះ?",
            options = listOf(
                "ការជក់បារី ការប្រើគ្រឿងស្រវឹងហួសកម្រិត របបអាហារមិនល្អ (ប្រៃ ផ្អែម ខ្លាញ់) និងកង្វះសកម្មភាពរាងកាយ",
                "ការហាត់ប្រាណប្រចាំថ្ងៃ និងការញ៉ាំបន្លែផ្លែឈើ",
                "ការផឹកទឹកស្អាតគ្រប់គ្រាន់",
                "ការចាក់វ៉ាក់សាំងការពារជំងឺ"
            ),
            correctIndex = 0,
            explanation = "ការផ្លាស់ប្តូរឥរិយាបថលើកត្តាហានិភ័យទាំង ៤ នេះ អាចបង្ការជំងឺបេះដូង លើសសម្ពាធឈាម ទឹកនោមផ្អែម និងមហារីកបានយ៉ាងច្រើន។",
            reference = "ផែនការយុទ្ធសាស្ត្រជាតិប្រយុទ្ធនឹងជំងឺមិនឆ្លង (NCDs)",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PUBLIC_HEALTH
        ),
        ExamQuestion(
            id = "q_moh_pub_16",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «វិធានការគន្លឹះក្នុងវិស័យសុខាភិបាល» របស់រាជរដ្ឋាភិបាលនីតិកាលទី៧ ផ្តោតអាទិភាពខ្ពស់លើការពង្រឹងអ្វី?",
            options = listOf(
                "ពង្រឹងសមត្ថភាពមណ្ឌលសុខភាព និងមន្ទីរពេទ្យបង្អែកស្រុក ដើម្បីផ្តល់សេវាថែទាំសុខភាពបឋមប្រកបដោយគុណភាព ២៤ ម៉ោង",
                "កាត់បន្ថយចំនួនមណ្ឌលសុខភាពតាមឃុំ",
                "ផ្ទេរមន្ទីរពេទ្យរដ្ឋទាំងអស់ទៅឱ្យបរទេស",
                "បញ្ឈប់ការផ្តល់វ៉ាក់សាំងកុមារ"
            ),
            correctIndex = 0,
            explanation = "រាជរដ្ឋាភិបាលនីតិកាលទី៧ ផ្តោតលើការពង្រឹងមណ្ឌលសុខភាព និងមន្ទីរពេទ្យបង្អែក (បុគ្គលិក ឱសថ ឧបករណ៍ អគារ) ដើម្បីឱ្យពលរដ្ឋទទួលសេវាជិតផ្ទះប្រកបដោយទំនុកចិត្ត។",
            reference = "យុទ្ធសាស្ត្របញ្ចកោណ ដំណាក់កាលទី១ — វិស័យសុខាភិបាល",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PUBLIC_HEALTH
        ),
        ExamQuestion(
            id = "q_moh_pub_17",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «អ្នកស្ម័គ្រចិត្តសុខាភិបាលភូមិ» (VHSG - Village Health Support Group) មានតួនាទីសំខាន់អ្វីក្នុងសហគមន៍?",
            options = listOf(
                "ជាស្ពានភ្ជាប់រវាងមណ្ឌលសុខភាព និងសហគមន៍ ផ្សព្វផ្សាយអប់រំសុខភាព តាមដានស្ត្រីមានផ្ទៃពោះ និងជំរុញការចាក់វ៉ាក់សាំង",
                "ធ្វើការវះកាត់ធំៗនៅតាមភូមិ",
                "ចេញវេជ្ជបញ្ជាថ្នាំញៀន",
                "ប្រមូលពន្ធដីធ្លីក្នុងភូមិ"
            ),
            correctIndex = 0,
            explanation = "VHSG ជាដៃគូសហគមន៍ដ៏សំខាន់របស់មណ្ឌលសុខភាព ក្នុងការលើកកម្ពស់ការយល់ដឹងសុខភាព និងការបញ្ជូនប្រជាពលរដ្ឋមកទទួលសេវាទាន់ពេលវេលា។",
            reference = "គោលនយោបាយការចូលរួមសហគមន៍ក្នុងវិស័យសុខាភិបាល MoH",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PUBLIC_HEALTH
        ),
        ExamQuestion(
            id = "q_moh_pub_18",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «ក្រិសក្រិន» (Stunting) ចំពោះកុមារអាយុក្រោម ៥ ឆ្នាំ ត្រូវបានវាស់វែងដោយសូចនាករអ្វី?",
            options = listOf(
                "កម្ពស់ទាបធៀបនឹងអាយុ (Height-for-Age < -2 SD) ដោយសារកង្វះអាហារូបត្ថម្ភរ៉ាំរ៉ៃ",
                "ទម្ងន់ទាបធៀបនឹងកម្ពស់ (Wasting)",
                "ទម្ងន់លើសធៀបនឹងកម្ពស់ (Overweight)",
                "ទំហំជើងធៀបនឹងដៃ"
            ),
            correctIndex = 0,
            explanation = "Stunting (កម្ពស់ធៀបនឹងអាយុទាប) ឆ្លុះបញ្ចាំងពីកង្វះអាហារូបត្ថម្ភរ៉ាំរ៉ៃក្នុងរយៈពេល ១,០០០ ថ្ងៃដំបូងនៃជីវិត ឯ Wasting ជាកង្វះអាហារូបត្ថម្ភស្រួចស្រាវ។",
            reference = "កម្មវិធីអាហារូបត្ថម្ភជាតិ MoH / WHO",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PUBLIC_HEALTH
        ),
        ExamQuestion(
            id = "q_moh_pub_19",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «ប្រព័ន្ធវាយតម្លៃគុណភាពសេវាសុខាភិបាល» (N-EQMP) របស់ក្រសួងសុខាភិបាល មានគោលដៅអ្វី?",
            options = listOf(
                "វាយតម្លៃ និងលើកកម្ពស់គុណភាពសេវា សុវត្ថិភាពអ្នកជំងឺ និងអភិបាលកិច្ចនៅតាមមណ្ឌលសុខភាព និងមន្ទីរពេទ្យបង្អែក",
                "វាយតម្លៃគុណភាពផ្លូវថ្នល់",
                "វាយតម្លៃសណ្ឋាគារទេសចរណ៍",
                "កំណត់តម្លៃប្រេងសាំង"
            ),
            correctIndex = 0,
            explanation = "N-EQMP (National Quality Enhancement Monitoring Program) វាយតម្លៃគុណភាពមូលដ្ឋានសុខាភិបាលជាប្រចាំ ផ្សារភ្ជាប់នឹងការគាំទ្រហិរញ្ញប្បទានផ្អែកលើសមិទ្ធកម្ម។",
            reference = "នាយកដ្ឋានមន្ទីរពេទ្យ និងគុណភាពសេវា MoH",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PUBLIC_HEALTH
        ),
        ExamQuestion(
            id = "q_moh_pub_20",
            category = ExamCategory.ADMINISTRATION,
            question = "តើការអប់រំសុខភាពសាធារណៈតាមគោលការណ៍ «SBCC» (Social and Behavior Change Communication) មានគោលដៅអ្វី?",
            options = listOf(
                "លើកកម្ពស់ចំណេះដឹង ជំរុញការផ្លាស់ប្តូរឥរិយាបថវិជ្ជមានផ្នែកសុខភាព និងការចូលរួមរបស់សហគមន៍",
                "បង្ខំប្រជាពលរដ្ឋដោយការផាកពិន័យតែមួយមុខ",
                "ផ្សាយពាណិជ្ជកម្មផលិតផលថ្នាំជក់",
                "កាត់បន្ថយព័ត៌មានសុខភាពដល់ពលរដ្ឋ"
            ),
            correctIndex = 0,
            explanation = "SBCC ប្រើការទំនាក់ទំនងជាយុទ្ធសាស្ត្រ ដើម្បីផ្លាស់ប្តូរទម្លាប់សុខភាពល្អដូចជាការលាងដៃ ការបំបៅដោះម្តាយ ការគេងក្នុងមុង និងការមកពិនិត្យផ្ទៃពោះទៀងទាត់។",
            reference = "មជ្ឈមណ្ឌលជាតិលើកកម្ពស់សុខភាព (NCHP / MoH)",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.PUBLIC_HEALTH
        )
    )
}
