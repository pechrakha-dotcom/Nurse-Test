package com.example.data.questionbank

import com.example.data.model.CambodiaMinistry
import com.example.data.model.ExamCategory
import com.example.data.model.ExamQuestion
import com.example.data.model.HealthSpecialty
import com.example.data.model.QuestionDifficulty

/**
 * Pre-bundled Ministry of Health (MoH) Specialty Question Bank (Part 17):
 * - Medicine (វេជ្ជសាស្ត្រទូទៅ): 20 questions
 * - Nursing (គិលានុបដ្ឋាក): 20 questions
 * - Midwifery (ឆ្មប): 20 questions
 */
internal object MinistryQuestionBankPart17 {

    val mohMedicineQuestions: List<ExamQuestion> = listOf(
        ExamQuestion(
            id = "q_moh_med_01",
            category = ExamCategory.ADMINISTRATION,
            question = "តាមគោលការណ៍វាយតម្លៃអ្នកជំងឺសង្គ្រោះបន្ទាន់ «ABCDE» តើអក្សរ «A» តំណាងឱ្យអ្វី?",
            options = listOf(
                "Airway (ការពិនិត្យ និងបើកផ្លូវដង្ហើម)",
                "Antibiotics (ការផ្តល់ថ្នាំផ្សះ)",
                "Anesthesia (ការដាក់ថ្នាំសណ្តំ)",
                "Allergy (ប្រវត្តិអាឡែហ្ស៊ី)"
            ),
            correctIndex = 0,
            explanation = "ABCDE ក្នុងការសង្គ្រោះបន្ទាន់មាន៖ A = Airway (ផ្លូវដង្ហើម), B = Breathing (ដង្ហើម), C = Circulation (ចរន្តឈាម), D = Disability (ប្រព័ន្ធប្រសាទ), E = Exposure (ការពិនិត្យទូទៅ)។",
            reference = "គោលការណ៍សង្គ្រោះបន្ទាន់ក្រសួងសុខាភិបាល (CPG)",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MEDICINE
        ),
        ExamQuestion(
            id = "q_moh_med_02",
            category = ExamCategory.ADMINISTRATION,
            question = "តើកម្រិតសម្ពាធឈាមប៉ុន្មានដែលត្រូវបានចាត់ទុកថាជាជំងឺលើសសម្ពាធឈាម (Hypertension) ចំពោះមនុស្សពេញវ័យតាមស្តង់ដារ WHO?",
            options = listOf(
                "≥ 140/90 mmHg (វាស់ផ្ទៀងផ្ទាត់លើសពី ២ ដងផ្សេងគ្នា)",
                "≥ 110/70 mmHg",
                "≥ 120/80 mmHg",
                "≥ 100/60 mmHg"
            ),
            correctIndex = 0,
            explanation = "តាម WHO និងពិធីសារក្រសួងសុខាភិបាល ការធ្វើរោគវិនិច្ឆ័យលើសសម្ពាធឈាមផ្អែកលើសម្ពាធឈាម Systolic ≥ 140 mmHg និង/ឬ Diastolic ≥ 90 mmHg នៅពេលវាស់ ២ ដងផ្សេងគ្នា។",
            reference = "ពិធីសារគ្រប់គ្រងជំងឺមិនឆ្លង (WHO PEN Cambodia)",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MEDICINE
        ),
        ExamQuestion(
            id = "q_moh_med_03",
            category = ExamCategory.ADMINISTRATION,
            question = "តើសញ្ញាព្រមានគ្រោះថ្នាក់ (Warning Signs) នៃជំងឺគ្រុនឈាម (Dengue) ដែលតម្រូវឱ្យដាក់អ្នកជំងឺសម្រាកពេទ្យភ្លាមៗ រួមមានអ្វីខ្លះ?",
            options = listOf(
                "ឈឺពោះខ្លាំង ក្អួតជាប់ៗគ្នា ហូរឈាមតាមអញ្ចាញ/ច្រមុះ ងងុយគេង/រសាប់រសល់ និង Hematocrit កើនខ្ពស់រួមនឹងប្លាកែតធ្លាក់ចុះលឿន",
                "គ្រុនក្តៅស្រាល ៣៧.៥°C តែមួយថ្ងៃ",
                "កណ្តាស់ និងហៀរសំបោរធម្មតា",
                "ឃ្លានអាហារខ្លាំង"
            ),
            correctIndex = 0,
            explanation = "ការស្គាល់សញ្ញាព្រមានគ្រោះថ្នាក់នៃជំងឺគ្រុនឈាមជួយបង្ការស្តុកគ្រុនឈាម (Dengue Shock Syndrome) និងកាត់បន្ថយអត្រាមរណភាពបានយ៉ាងមានប្រសិទ្ធភាព។",
            reference = "គោលការណ៍ជាតិព្យាបាលជំងឺគ្រុនឈាម ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MEDICINE
        ),
        ExamQuestion(
            id = "q_moh_med_04",
            category = ExamCategory.ADMINISTRATION,
            question = "តើថ្នាំបំបាត់ការឈឺចាប់ និងបញ្ចុះកម្តៅប្រភេទណាដែល «ហាមប្រើ» ចំពោះអ្នកជំងឺសង្ស័យគ្រុនឈាម (Dengue)?",
            options = listOf(
                "Aspirin និង NSAIDs (ដូចជា Ibuprofen, Diclofenac)",
                "Paracetamol (Acetaminophen) តាមកម្រិតត្រឹមត្រូវ",
                "ទឹកអូរ៉ាល់លីត (ORS)",
                "សូលុយស្យុង Ringer's Lactate"
            ),
            correctIndex = 0,
            explanation = "Aspirin និង NSAIDs បង្កើនហានិភ័យហូរឈាមក្រពះ និងផលវិបាក Reye's Syndrome ចំពោះកុមារ។ គួរប្រើតែ Paracetamol តាមកម្រិតវេជ្ជសាស្ត្រប៉ុណ្ណោះ។",
            reference = "គោលការណ៍ជាតិព្យាបាលជំងឺគ្រុនឈាម ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MEDICINE
        ),
        ExamQuestion(
            id = "q_moh_med_05",
            category = ExamCategory.ADMINISTRATION,
            question = "តើរបបព្យាបាលជំងឺរបេងសួតថ្មីដែលមិនស៊ាំថ្នាំ (Drug-Susceptible TB) តាមកម្មវិធីជាតិកម្ចាត់រោគរបេង មានរយៈពេលសរុបប៉ុន្មានខែ?",
            options = listOf(
                "៦ ខែ (២ ខែដំបូង 2RHZE + ៤ ខែបន្ទាប់ 4RH)",
                "១ ខែ",
                "៣ ខែ",
                "១៨ ខែ"
            ),
            correctIndex = 0,
            explanation = "របបស្តង់ដារ ៦ ខែ រួមមានដំណាក់កាលវាយលុក ២ ខែ (Rifampicin, Isoniazid, Pyrazinamide, Ethambutol) និងដំណាក់កាលបន្ត ៤ ខែ (Rifampicin, Isoniazid)។",
            reference = "មជ្ឈមណ្ឌលជាតិកម្ចាត់រោគរបេង និងហង់សិន (CENAT)",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MEDICINE
        ),
        ExamQuestion(
            id = "q_moh_med_06",
            category = ExamCategory.ADMINISTRATION,
            question = "តើអត្រាសង្កត់ទ្រូងធៀបនឹងការផ្លុំដង្ហើម (Compression-to-Ventilation Ratio) ក្នុងការសង្គ្រោះបេះដូង-សួត (CPR) សម្រាប់មនុស្សពេញវ័យគឺប៉ុន្មាន?",
            options = listOf(
                "៣០ ដង : ២ ដង (ក្នុងល្បឿន ១០០–១២០ ដង/នាទី)",
                "១០ ដង : ៥ ដង",
                "៥ ដង : ១ ដង",
                "៦០ ដង : ១០ ដង"
            ),
            correctIndex = 0,
            explanation = "តាមស្តង់ដារ BLS/CPR សម្រាប់មនុស្សពេញវ័យ ត្រូវសង្កត់ទ្រូង ៣០ ដង បន្តដោយផ្លុំដង្ហើម ២ ដង ជម្រៅ ៥–៦ សង់ទីម៉ែត្រ ក្នុងល្បឿន ១០០–១២០ ដងក្នុងមួយនាទី។",
            reference = "គោលការណ៍សង្គ្រោះបន្ទាន់ BLS/ACLS",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MEDICINE
        ),
        ExamQuestion(
            id = "q_moh_med_07",
            category = ExamCategory.ADMINISTRATION,
            question = "តើកម្រិតជាតិស្ករក្នុងឈាមពេលពោះទទេ (Fasting Plasma Glucose) ប៉ុន្មានដែលបញ្ជាក់ពីជំងឺទឹកនោមផ្អែម?",
            options = listOf(
                "≥ 126 mg/dL (≥ 7.0 mmol/L)",
                "≥ 90 mg/dL",
                "≥ 70 mg/dL",
                "≥ 100 mg/dL"
            ),
            correctIndex = 0,
            explanation = "រោគវិនិច្ឆ័យជំងឺទឹកនោមផ្អែមតាម WHO កំណត់ Fasting Plasma Glucose ≥ 126 mg/dL (7.0 mmol/L) ឬ HbA1c ≥ 6.5% ឬ Random Glucose ≥ 200 mg/dL រួមនឹងរោគសញ្ញា។",
            reference = "ពិធីសារជាតិព្យាបាលជំងឺទឹកនោមផ្អែម ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MEDICINE
        ),
        ExamQuestion(
            id = "q_moh_med_08",
            category = ExamCategory.ADMINISTRATION,
            question = "តើការព្យាបាលសង្គ្រោះបន្ទាន់ដំបូងគេបំផុត (First-line Drug) សម្រាប់ប្រតិកម្មអាឡែហ្ស៊ីធ្ងន់ធ្ងរ (Anaphylactic Shock) គឺជាឱសថអ្វី?",
            options = listOf(
                "Adrenaline (Epinephrine) ចាក់តាមសាច់ដុំភ្លៅខាងក្រៅ (IM)",
                "Paracetamol លេប",
                "Vitamin C លេប",
                "Amoxicillin លេប"
            ),
            correctIndex = 0,
            explanation = "Adrenaline (Epinephrine) 1:1000 ចាក់សាច់ដុំ (IM) ជាថ្នាំសង្គ្រោះជីវិតដំបូងបំផុតក្នុង Anaphylaxis ដើម្បីបង្រួមសរសៃឈាម បើកទងសួត និងបង្កើនសម្ពាធឈាម។",
            reference = "គោលការណ៍សង្គ្រោះបន្ទាន់ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MEDICINE
        ),
        ExamQuestion(
            id = "q_moh_med_09",
            category = ExamCategory.ADMINISTRATION,
            question = "ចំពោះកុមារអាយុក្រោម ៥ ឆ្នាំដែលមានជំងឺរាកស្រួចស្រាវគ្មានការខ្សោះជាតិទឹកធ្ងន់ធ្ងរ តើការព្យាបាលស្នូលតាមគោលការណ៍ IMCI គឺជាអ្វី?",
            options = listOf(
                "ផ្តល់ទឹកអូរ៉ាល់លីត (Low-Osmolarity ORS) រួមជាមួយថ្នាំស័ង្កសី (Zinc) ១០–១៤ ថ្ងៃ និងបន្តបំបៅដោះ/ផ្តល់អាហារ",
                "បង្អត់ទឹក និងបង្អត់អាហារ ២៤ ម៉ោង",
                "ផ្តល់ថ្នាំបំបាត់រាក Loperamide ដល់ទារក",
                "ចាក់ថ្នាំផ្សះគ្រប់ករណីដោយមិនពិនិត្យ"
            ),
            correctIndex = 0,
            explanation = "តាម IMCI ការផ្តល់ ORS + Zinc ១០–១៤ ថ្ងៃ និងការបន្តចិញ្ចឹមបំបៅកុមារ ជាមូលដ្ឋានសំខាន់បំផុតដើម្បីបង្ការការខ្សោះជាតិទឹក និងកាត់បន្ថយរយៈពេលរាក។",
            reference = "គោលការណ៍ IMCI ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MEDICINE
        ),
        ExamQuestion(
            id = "q_moh_med_10",
            category = ExamCategory.ADMINISTRATION,
            question = "តើសញ្ញាសំខាន់បំផុតនៃជំងឺរលាកសួត (Pneumonia) ចំពោះកុមារអាយុ ១–៥ ឆ្នាំតាមគោលការណ៍ IMCI គឺជាអ្វី?",
            options = listOf(
                "ដកដង្ហើមញាប់ (≥ ៤០ ដង/នាទី) និង/ឬ ផតទ្រូងខាងក្រោមពេលដកដង្ហើមចូល",
                "ហៀរសំបោរថ្លាគ្មានគ្រុនក្តៅ",
                "ដកដង្ហើម ២០ ដង/នាទី",
                "រមាស់ស្បែកតិចតួច"
            ),
            correctIndex = 0,
            explanation = "តាម IMCI អត្រាដកដង្ហើមញាប់តាមអាយុ (<២ខែ ≥៦០/នាទី, ២–១២ខែ ≥៥០/នាទី, ១–៥ឆ្នាំ ≥៤០/នាទី) និងការផតទ្រូង ជាសញ្ញាស្នូលនៃជំងឺរលាកសួត។",
            reference = "គោលការណ៍ IMCI ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MEDICINE
        ),
        ExamQuestion(
            id = "q_moh_med_11",
            category = ExamCategory.ADMINISTRATION,
            question = "តើតារាងវាយតម្លៃស្មារតី «Glasgow Coma Scale (GCS)» មានពិន្ទុអប្បបរមា និងអតិបរមាប៉ុន្មាន?",
            options = listOf(
                "អប្បបរមា ៣ និង អតិបរមា ១៥",
                "អប្បបរមា ០ និង អតិបរមា ១០",
                "អប្បបរមា ១ និង អតិបរមា ២០",
                "អប្បបរមា ៥ និង អតិបរមា ១៥"
            ),
            correctIndex = 0,
            explanation = "GCS វាយតម្លៃ ៣ ផ្នែកគឺ៖ ការបើកភ្នែក (E: 1–4), ការឆ្លើយតបពាក្យសម្តី (V: 1–5), និងចលនាដៃជើង (M: 1–6) សរុបពី ៣ ដល់ ១៥ ពិន្ទុ។",
            reference = "គោលការណ៍វាយតម្លៃសង្គ្រោះបន្ទាន់វេជ្ជសាស្ត្រ",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MEDICINE
        ),
        ExamQuestion(
            id = "q_moh_med_12",
            category = ExamCategory.ADMINISTRATION,
            question = "តើការព្យាបាលជំងឺគ្រុនចាញ់ប្រភេទ Plasmodium falciparum មិនធ្ងន់ធ្ងរនៅកម្ពុជា ប្រើក្រុមថ្នាំអ្វីជាជម្រើសទី១?",
            options = listOf(
                "ACT (Artemisinin-based Combination Therapy ដូចជា Artesunate-Mefloquine ឬ Artesunate-Pyronaridine)",
                "Chloroquine តែមួយមុខ",
                "Amoxicillin",
                "Paracetamol តែមួយមុខ"
            ),
            correctIndex = 0,
            explanation = "ដោយសារភាពស៊ាំថ្នាំចាស់ កម្មវិធីជាតិប្រយុទ្ធនឹងជំងឺគ្រុនចាញ់ (CNM) ណែនាំឱ្យប្រើ ACT តាមគោលការណ៍ជាតិ រួមនឹង Primaquine កម្រិតទាបមួយដូសដើម្បីកាត់ផ្តាច់ការចម្លង។",
            reference = "មជ្ឈមណ្ឌលជាតិប្រយុទ្ធនឹងជំងឺគ្រុនចាញ់ (CNM)",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MEDICINE
        ),
        ExamQuestion(
            id = "q_moh_med_13",
            category = ExamCategory.ADMINISTRATION,
            question = "តើសញ្ញាគ្លីនិកសំខាន់បំផុតនៃការធ្លាក់ជាតិស្ករក្នុងឈាមធ្ងន់ធ្ងរ (Hypoglycemia) ដែលត្រូវសង្គ្រោះបន្ទាន់ភ្លាមៗគឺជាអ្វី?",
            options = listOf(
                "បែកញើសត្រជាក់ ញ័រដៃ វង្វេងស្មារតី ឬសន្លប់ និងជាតិស្ករឈាម < 70 mg/dL (< 3.9 mmol/L)",
                "កម្តៅខ្លួនឡើង ៤០°C តែមួយមុខ",
                "ឈឺសន្លាក់ជង្គង់រ៉ាំរ៉ៃ",
                "សម្ពាធឈាម 120/80 mmHg"
            ),
            correctIndex = 0,
            explanation = "Hypoglycemia អាចបណ្តាលឱ្យខូចខួរក្បាល ឬស្លាប់យ៉ាងឆាប់រហ័ស បើមិនផ្តល់ជាតិស្ករ (តាមមាត់បើដឹងខ្លួន ឬចាក់ Glucose IV បើសន្លប់) ភ្លាមៗទេ។",
            reference = "គោលការណ៍សង្គ្រោះបន្ទាន់វេជ្ជសាស្ត្រ",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MEDICINE
        ),
        ExamQuestion(
            id = "q_moh_med_14",
            category = ExamCategory.ADMINISTRATION,
            question = "តើរោគសញ្ញា «FAST» សម្រាប់សម្គាល់ជំងឺដាច់ ឬស្ទះសរសៃឈាមខួរក្បាល (Stroke) តំណាងឱ្យអ្វីខ្លះ?",
            options = listOf(
                "Face (វៀចមុខ), Arm (ខ្សោយដៃ/ជើងមួយចំហៀង), Speech (និយាយមិនច្បាស់), Time (ប្រញាប់បញ្ជូនទៅពេទ្យភ្លាម)",
                "Fever, Allergy, Sleep, Temperature",
                "Food, Air, Salt, Tea",
                "Foot, Ankle, Spine, Toe"
            ),
            correctIndex = 0,
            explanation = "ការស្គាល់សញ្ញា FAST និងបញ្ជូនអ្នកជំងឺដល់មន្ទីរពេទ្យឱ្យបានឆាប់បំផុត ជួយកាត់បន្ថយពិការភាព និងសង្គ្រោះជីវិតអ្នកជំងឺ Stroke។",
            reference = "គោលការណ៍គ្រប់គ្រងជំងឺមិនឆ្លង ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MEDICINE
        ),
        ExamQuestion(
            id = "q_moh_med_15",
            category = ExamCategory.ADMINISTRATION,
            question = "តើមូលហេតុចម្បងដែលបង្កជំងឺរលាកក្រពះ និងដំបៅក្រពះ-ពោះវៀនតូច (Peptic Ulcer Disease) គឺអ្វីខ្លះ?",
            options = listOf(
                "ការឆ្លងបាក់តេរី Helicobacter pylori និងការប្រើប្រាស់ថ្នាំបំបាត់ការឈឺចាប់ក្រុម NSAIDs រយៈពេលយូរ",
                "ការផឹកទឹកស្អាតច្រើនពេក",
                "ការញ៉ាំបន្លែបៃតង",
                "ការគេងគ្រប់គ្រាន់"
            ),
            correctIndex = 0,
            explanation = "H. pylori និងថ្នាំ NSAIDs (ដូចជា Ibuprofen, Diclofenac, Aspirin) ជាមូលហេតុចម្បងពីរដែលបំផ្លាញភ្នាសការពារក្រពះ និងបង្កដំបៅក្រពះ។",
            reference = "វេជ្ជសាស្ត្រទូទៅ — រោគក្រពះពោះវៀន",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MEDICINE
        ),
        ExamQuestion(
            id = "q_moh_med_16",
            category = ExamCategory.ADMINISTRATION,
            question = "តើសញ្ញាសំខាន់ណាដែលបង្ហាញពីការខ្សោះជាតិទឹកធ្ងន់ធ្ងរ (Severe Dehydration) លើកុមារដែលមានជំងឺរាក?",
            options = listOf(
                "សន្លឹម/ពិបាកដាស់ ភ្នែករូងខ្លាំង ផឹកទឹកមិនបាន និងស្បែកពោះក្តិចត្រឡប់ទៅវិញយឺតខ្លាំង (> ២ វិនាទី)",
                "កុមាររត់លេងធម្មតា និងភ្នែកភ្លឺថ្លា",
                "នោមច្រើន និងថ្លា",
                "ស្បែកពោះក្តិចត្រឡប់វិញភ្លាមៗ"
            ),
            correctIndex = 0,
            explanation = "តាមផែនការ C នៃ IMCI កុមារដែលមានសញ្ញាខ្សោះជាតិទឹកធ្ងន់ធ្ងរ ត្រូវផ្តល់សេរ៉ូម Ringer's Lactate តាមសរសៃឈាម (IV) ជាបន្ទាន់។",
            reference = "គោលការណ៍ IMCI ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MEDICINE
        ),
        ExamQuestion(
            id = "q_moh_med_17",
            category = ExamCategory.ADMINISTRATION,
            question = "តើការធ្វើតេស្តឈាម «HbA1c» ប្រើសម្រាប់វាយតម្លៃកម្រិតជាតិស្ករមធ្យមក្នុងរយៈពេលប៉ុន្មានខែចុងក្រោយ?",
            options = listOf(
                "២ ទៅ ៣ ខែចុងក្រោយ",
                "២៤ ម៉ោងចុងក្រោយ",
                "១ សប្តាហ៍ចុងក្រោយ",
                "១២ ខែចុងក្រោយ"
            ),
            correctIndex = 0,
            explanation = "ដោយសារអាយុកាលកោសិកាឈាមក្រហមប្រហែល ១២០ ថ្ងៃ តេស្ត HbA1c ឆ្លុះបញ្ចាំងពីកម្រិតជាតិស្ករមធ្យមក្នុងឈាមរយៈពេល ២–៣ ខែចុងក្រោយ។",
            reference = "ពិធីសារគ្រប់គ្រងជំងឺទឹកនោមផ្អែម",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MEDICINE
        ),
        ExamQuestion(
            id = "q_moh_med_18",
            category = ExamCategory.ADMINISTRATION,
            question = "តើជំងឺរលាកថ្លើមប្រភេទណាខ្លះដែលឆ្លងជាចម្បងតាមឈាម ការប្រើម្ជុលរួមគ្នា និងពីម្តាយទៅកូនពេលសម្រាល?",
            options = listOf(
                "ជំងឺរលាកថ្លើមប្រភេទ B (HBV) និងប្រភេទ C (HCV)",
                "ជំងឺរលាកថ្លើមប្រភេទ A និងប្រភេទ E",
                "ជំងឺផ្តាសាយធម្មតា",
                "ជំងឺរលាកបំពង់ក"
            ),
            correctIndex = 0,
            explanation = "រលាកថ្លើម B និង C ឆ្លងតាមឈាម សារធាតុរាវរាងកាយ និងពីម្តាយទៅកូន (HBV) ចំណែករលាកថ្លើម A និង E ឆ្លងតាមចំណីអាហារ និងទឹកមិនស្អាត។",
            reference = "គោលការណ៍ជាតិគ្រប់គ្រងជំងឺរលាកថ្លើម ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MEDICINE
        ),
        ExamQuestion(
            id = "q_moh_med_19",
            category = ExamCategory.ADMINISTRATION,
            question = "តើករណីសង្ស័យជំងឺដាច់សរសៃឈាមបេះដូងស្រួចស្រាវ (Acute Coronary Syndrome) តម្រូវឱ្យធ្វើតេស្តដំបូងសំខាន់អ្វីក្នុងរយៈពេល ១០ នាទី?",
            options = listOf(
                "វាស់ចង្វាក់បេះដូង 12-Lead ECG និងពិនិត្យសញ្ញាជីវិត",
                "ថតកាំរស្មីអ៊ិចជង្គង់",
                "ពិនិត្យលាមក",
                "វាស់ភ្នែក"
            ),
            correctIndex = 0,
            explanation = "ការធ្វើ 12-Lead ECG ក្នុងរយៈពេល ១០ នាទីដំបូង ជួយបែងចែក STEMI ពី NSTEMI ដើម្បីចាប់ផ្តើមការព្យាបាលបើកសរសៃឈាមបេះដូងឱ្យទាន់ពេលវេលា។",
            reference = "គោលការណ៍សង្គ្រោះបន្ទាន់ជំងឺបេះដូង",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MEDICINE
        ),
        ExamQuestion(
            id = "q_moh_med_20",
            category = ExamCategory.ADMINISTRATION,
            question = "តើវេជ្ជបណ្ឌិតត្រូវពិនិត្យសួរព័ត៌មានអ្វីជាចាំបាច់មុននឹងចេញវេជ្ជបញ្ជាថ្នាំផ្សះប្រភេទ Penicillin/Amoxicillin ដល់អ្នកជំងឺ?",
            options = listOf(
                "ប្រវត្តិអាឡែហ្ស៊ីថ្នាំ (Drug Allergy History) របស់អ្នកជំងឺ",
                "ម៉ាកទូរស័ព្ទរបស់អ្នកជំងឺ",
                "ពណ៌សម្លៀកបំពាក់របស់អ្នកជំងឺ",
                "ចំនួនសមាជិកគ្រួសារ"
            ),
            correctIndex = 0,
            explanation = "ការសួរប្រវត្តិអាឡែហ្ស៊ីថ្នាំជាជំហានសុវត្ថិភាពអ្នកជំងឺជាកាតព្វកិច្ច ដើម្បីបង្ការប្រតិកម្មអាឡែហ្ស៊ីធ្ងន់ធ្ងរ (Anaphylaxis) ដែលអាចគំរាមកំហែងដល់អាយុជីវិត។",
            reference = "សុវត្ថិភាពអ្នកជំងឺ និងក្រមសីលធម៌វេជ្ជសាស្ត្រ",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MEDICINE
        )
    )

    val mohNursingQuestions: List<ExamQuestion> = listOf(
        ExamQuestion(
            id = "q_moh_nur_01",
            category = ExamCategory.ADMINISTRATION,
            question = "តើគោលការណ៍ «៥ ត្រូវ» (5 Rights) មុនពេលផ្តល់ថ្នាំដល់អ្នកជំងឺ រួមមានអ្វីខ្លះ?",
            options = listOf(
                "ត្រូវអ្នកជំងឺ ត្រូវឈ្មោះថ្នាំ ត្រូវកម្រិតថ្នាំ ត្រូវវិធីផ្តល់ថ្នាំ និងត្រូវពេលវេលា",
                "ត្រូវតម្លៃ ត្រូវពណ៌ប្រអប់ ត្រូវរូបរាង ត្រូវទំហំ និងត្រូវក្រុមហ៊ុន",
                "ត្រូវគ្រែ ត្រូវបន្ទប់ ត្រូវវេន ត្រូវអាហារ និងត្រូវភេសជ្ជៈ",
                "ត្រូវអាយុ ត្រូវកម្ពស់ ត្រូវភេទ ត្រូវខេត្ត និងត្រូវមុខរបរ"
            ),
            correctIndex = 0,
            explanation = "គោលការណ៍ ៥ ត្រូវ (Right Patient, Right Drug, Right Dose, Right Route, Right Time) ជាស្តង់ដារស្នូលរបស់គិលានុបដ្ឋាកដើម្បីបង្ការកំហុសផ្តល់ថ្នាំ។",
            reference = "គោលការណ៍សុវត្ថិភាពអ្នកជំងឺ និងថែទាំគិលានុបដ្ឋាក MoH",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.NURSING
        ),
        ExamQuestion(
            id = "q_moh_nur_02",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «ពេលវេលាទាំង ៥ នៃការលាងសម្អាតដៃ» (5 Moments for Hand Hygiene) តាម WHO រួមមានពេលណាខ្លះ?",
            options = listOf(
                "មុនប៉ះអ្នកជំងឺ មុនធ្វើទម្រង់ការអាស៊ិបទិក ក្រោយប៉ះសារធាតុរាវ ក្រោយប៉ះអ្នកជំងឺ និងក្រោយប៉ះបរិស្ថានជុំវិញអ្នកជំងឺ",
                "តែពេលព្រឹក និងពេលល្ងាចមុនត្រឡប់ទៅផ្ទះ",
                "តែពេលដៃប្រឡាក់ឈាមមើលឃើញដោយភ្នែកទទេ",
                "តែមុនញ៉ាំបាយថ្ងៃត្រង់ប៉ុណ្ណោះ"
            ),
            correctIndex = 0,
            explanation = "អនាម័យដៃ ៥ ពេលរបស់ WHO ជាវិធានការមានប្រសិទ្ធភាពខ្ពស់បំផុតក្នុងការបង្ការការឆ្លងរោគក្នុងមន្ទីរពេទ្យ (HAIs)។",
            reference = "គោលការណ៍ណែនាំ IPC ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.NURSING
        ),
        ExamQuestion(
            id = "q_moh_nur_03",
            category = ExamCategory.ADMINISTRATION,
            question = "តើជីពចរ (Pulse Rate) ធម្មតារបស់មនុស្សពេញវ័យពេលសម្រាក គឺស្ថិតក្នុងចន្លោះប៉ុន្មានដងក្នុងមួយនាទី?",
            options = listOf(
                "៦០ ទៅ ១០០ ដង/នាទី",
                "២០ ទៅ ៤០ ដង/នាទី",
                "១២០ ទៅ ១៦០ ដង/នាទី",
                "១០ ទៅ ៣០ ដង/នាទី"
            ),
            correctIndex = 0,
            explanation = "សញ្ញាជីវិតធម្មតាសម្រាប់មនុស្សពេញវ័យ៖ ជីពចរ ៦០–១០០ ដង/នាទី, ដង្ហើម ១២–២០ ដង/នាទី, កម្តៅ ៣៦.៥–៣៧.៥°C, SpO2 ៩៥–១០០%។",
            reference = "បច្ចេកទេសថែទាំគិលានុបដ្ឋាកមូលដ្ឋាន",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.NURSING
        ),
        ExamQuestion(
            id = "q_moh_nur_04",
            category = ExamCategory.ADMINISTRATION,
            question = "តើមុំចាក់ម្ជុលស្តង់ដារសម្រាប់ការចាក់ថ្នាំចូលសាច់ដុំ (Intramuscular - IM) គឺប៉ុន្មានដឺក្រេ?",
            options = listOf(
                "៩០ ដឺក្រេ (90°)",
                "១០–១៥ ដឺក្រេ",
                "២៥ ដឺក្រេ",
                "៤៥ ដឺក្រេ"
            ),
            correctIndex = 0,
            explanation = "មុំចាក់ថ្នាំស្តង់ដារ៖ IM (សាច់ដុំ) = ៩០°, SC (ក្រោមស្បែក) = ៤៥° ឬ ៩០°, IV (សរសៃវ៉ែន) = ១៥–៣០°, ID (ក្នុងស្បែក) = ១០–១៥°។",
            reference = "បច្ចេកទេសថែទាំគិលានុបដ្ឋាក MoH",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.NURSING
        ),
        ExamQuestion(
            id = "q_moh_nur_05",
            category = ExamCategory.ADMINISTRATION,
            question = "តើដំណាក់កាលទាំង ៥ នៃដំណើរការថែទាំគិលានុបដ្ឋាក (Nursing Process - ADPIE) តាមលំដាប់ត្រឹមត្រូវគឺអ្វី?",
            options = listOf(
                "ការប៉ាន់ប្រមាណ (Assessment) → ធ្វើរោគវិនិច្ឆ័យថែទាំ (Diagnosis) → រៀបចំផែនការ (Planning) → អនុវត្ត (Implementation) → វាយតម្លៃលទ្ធផល (Evaluation)",
                "អនុវត្ត → វាយតម្លៃ → ចេញពីពេទ្យ",
                "ចេញវេជ្ជបញ្ជា → វះកាត់ → គិតលុយ",
                "រៀបចំផែនការ → វាយតម្លៃ → មិនចាំបាច់កត់ត្រា"
            ),
            correctIndex = 0,
            explanation = "ដំណើរការថែទាំ ADPIE ជួយឱ្យគិលានុបដ្ឋាកផ្តល់ការថែទាំជាប្រព័ន្ធ ផ្តោតលើអ្នកជំងឺ និងតាមដានលទ្ធផលបានច្បាស់លាស់។",
            reference = "ស្តង់ដារវិជ្ជាជីវៈគិលានុបដ្ឋាកកម្ពុជា",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.NURSING
        ),
        ExamQuestion(
            id = "q_moh_nur_06",
            category = ExamCategory.ADMINISTRATION,
            question = "តើសំណល់វេជ្ជសាស្ត្រមុតស្រួច (ដូចជាម្ជុលសឺរ៉ាំង ផ្លែឡាម) ត្រូវបោះចោលយ៉ាងដូចម្តេចតាមគោលការណ៍ IPC?",
            options = listOf(
                "ដាក់ភ្លាមៗក្នុងប្រអប់សុវត្ថិភាពរឹងពណ៌លឿង (Safety Box) ដោយហាមបិទគម្របម្ជុលឡើងវិញដោយដៃពីរ ហើយបិទប្រអប់ពេលពេញ ៣/៤",
                "បិទគម្របម្ជុលវិញដោយដៃពីរ រួចបោះចូលធុងសំរាមធម្មតា",
                "ទុកលើគ្រែអ្នកជំងឺសិន",
                "បំបាក់ម្ជុលដោយដៃមុនបោះចោល"
            ),
            correctIndex = 0,
            explanation = "ការហាមបិទគម្របម្ជុលឡើងវិញ និងការបោះចូល Safety Box ភ្លាមៗ ជួយបង្ការគ្រោះថ្នាក់មុតម្ជុល និងការឆ្លងមេរោគ HIV, HBV, HCV ដល់បុគ្គលិកសុខាភិបាល។",
            reference = "គោលការណ៍ណែនាំ IPC ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.NURSING
        ),
        ExamQuestion(
            id = "q_moh_nur_07",
            category = ExamCategory.ADMINISTRATION,
            question = "តើសំរាមឆ្លងមេរោគ (Infectious Waste ដូចជាសំឡី ឬបង់រុំប្រឡាក់ឈាម) ត្រូវដាក់ក្នុងថង់សំរាមពណ៌អ្វីតាមស្តង់ដារមន្ទីរពេទ្យកម្ពុជា?",
            options = listOf(
                "ថង់ពណ៌លឿង",
                "ថង់ពណ៌ខ្មៅ (សម្រាប់សំរាមទូទៅមិនឆ្លងមេរោគ)",
                "ថង់ពណ៌ខៀវ",
                "ថង់ពណ៌សថ្លា"
            ),
            correctIndex = 0,
            explanation = "ការបែងចែកសំរាមតាមពណ៌៖ លឿង = សំរាមឆ្លងមេរោគ, ខ្មៅ = សំរាមទូទៅ, ប្រអប់រឹងពណ៌លឿង = សំណល់មុតស្រួច។",
            reference = "គោលការណ៍គ្រប់គ្រងសំណល់វេជ្ជសាស្ត្រ ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.NURSING
        ),
        ExamQuestion(
            id = "q_moh_nur_08",
            category = ExamCategory.ADMINISTRATION,
            question = "ដើម្បីបង្ការដំបៅដេក (Pressure Ulcer / Bedsore) ចំពោះអ្នកជំងឺដេកជាប់កន្ទេល តើគិលានុបដ្ឋាកត្រូវជួយបង្វិលខ្លួនអ្នកជំងឺរៀងរាល់ប៉ុន្មានម៉ោងម្តង?",
            options = listOf(
                "រៀងរាល់ ២ ម៉ោងម្តង",
                "រៀងរាល់ ២៤ ម៉ោងម្តង",
                "រៀងរាល់ ១២ ម៉ោងម្តង",
                "១ សប្តាហ៍ម្តង"
            ),
            correctIndex = 0,
            explanation = "ការផ្លាស់ប្តូរឥរិយាបថអ្នកជំងឺរៀងរាល់ ២ ម៉ោងម្តង រួមនឹងការរក្សាស្បែកឱ្យស្អាតស្ងួត និងអាហារូបត្ថម្ភល្អ ជួយបង្ការដំបៅដេកបានយ៉ាងមានប្រសិទ្ធភាព។",
            reference = "ស្តង់ដារថែទាំគិលានុបដ្ឋាក",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.NURSING
        ),
        ExamQuestion(
            id = "q_moh_nur_09",
            category = ExamCategory.ADMINISTRATION,
            question = "តើសញ្ញាណាខ្លះបង្ហាញពីការរលាកសរសៃវ៉ែន (Phlebitis) នៅកន្លែងចាក់ម្ជុលព្យួរសេរ៉ូម (IV Cannula)?",
            options = listOf(
                "ក្រហម ហើម ក្តៅ ឈឺតាមបណ្តោយសរសៃវ៉ែន និងសេរ៉ូមហូរយឺតឬគាំង",
                "ស្បែកធម្មតា មិនឈឺ និងសេរ៉ូមហូរស្រួល",
                "អ្នកជំងឺគេងលក់ស្រួល",
                "សម្ពាធឈាមធម្មតា"
            ),
            correctIndex = 0,
            explanation = "នៅពេលឃើញសញ្ញា Phlebitis គិលានុបដ្ឋាកត្រូវបិទសេរ៉ូម ដកម្ជុលចេញភ្លាម ស្អំក្តៅ/ត្រជាក់តាមពិធីសារ និងប្តូរទីតាំងព្យួរសេរ៉ូមថ្មី។",
            reference = "បច្ចេកទេសព្យួរសេរ៉ូម និងថែទាំសរសៃឈាម",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.NURSING
        ),
        ExamQuestion(
            id = "q_moh_nur_10",
            category = ExamCategory.ADMINISTRATION,
            question = "តើការលាងសម្អាតដៃដោយអាល់កុល (Alcohol-Based Hand Rub) ត្រូវត្រដុសដៃយ៉ាងតិចប៉ុន្មានវិនាទីទើបមានប្រសិទ្ធភាពសម្លាប់មេរោគ?",
            options = listOf(
                "២០ ទៅ ៣០ វិនាទី (រហូតដល់ដៃស្ងួត)",
                "៣ វិនាទី",
                "៥ វិនាទី",
                "៥ នាទី"
            ),
            correctIndex = 0,
            explanation = "តាម WHO ការលាងដៃដោយជែលអាល់កុលត្រូវចំណាយពេល ២០–៣០ វិនាទី ចំណែកការលាងដៃដោយសាប៊ូ និងទឹកស្អាតត្រូវចំណាយពេល ៤០–៦០ វិនាទី។",
            reference = "គោលការណ៍ណែនាំអនាម័យដៃ WHO / MoH",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.NURSING
        ),
        ExamQuestion(
            id = "q_moh_nur_11",
            category = ExamCategory.ADMINISTRATION,
            question = "តើឥរិយាបថដេក «Semi-Fowler's Position» (លើកក្បាលគ្រែ ៣០°–៤៥°) សមស្របបំផុតសម្រាប់អ្នកជំងឺប្រភេទណា?",
            options = listOf(
                "អ្នកជំងឺពិបាកដកដង្ហើម ខ្សោយបេះដូង ឬកំពុងបញ្ចូលអាហារតាមទុយោច្រមុះ (NG Tube)",
                "អ្នកជំងឺត្រូវធ្វើការចាក់ឆ្អឹងខ្នង",
                "អ្នកជំងឺស្តុកបាត់ឈាមធ្ងន់ធ្ងរ",
                "អ្នកជំងឺបាក់ឆ្អឹងកងខ្នងមិនទាន់ទប់លំនឹង"
            ),
            correctIndex = 0,
            explanation = "ការលើកក្បាលគ្រែ ៣០°–៤៥° ជួយឱ្យសួតរីកបានល្អ សម្រួលដង្ហើម និងបង្ការការឈ្លក់អាហារចូលសួតពេលបញ្ចូលអាហារតាមទុយោ។",
            reference = "បច្ចេកទេសថែទាំគិលានុបដ្ឋាក",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.NURSING
        ),
        ExamQuestion(
            id = "q_moh_nur_12",
            category = ExamCategory.ADMINISTRATION,
            question = "តើអត្រាកម្រិតអុកស៊ីសែនក្នុងឈាម (SpO2) ធម្មតារបស់មនុស្សមានសុខភាពល្អ គឺប៉ុន្មានភាគរយ?",
            options = listOf(
                "៩៥% ទៅ ១០០%",
                "៧០% ទៅ ៨០%",
                "៨០% ទៅ ៨៥%",
                "៥០% ទៅ ៦០%"
            ),
            correctIndex = 0,
            explanation = "SpO2 ធម្មតាគឺ ៩៥–១០០%។ ប្រសិនបើ SpO2 ធ្លាក់ក្រោម ៩៤% (ឬ <៩០% ជាសញ្ញាខ្វះអុកស៊ីសែនធ្ងន់) ត្រូវរាយការណ៍វេជ្ជបណ្ឌិត និងផ្តល់អុកស៊ីសែនតាមពិធីសារ។",
            reference = "ការតាមដានសញ្ញាជីវិតអ្នកជំងឺ MoH",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.NURSING
        ),
        ExamQuestion(
            id = "q_moh_nur_13",
            category = ExamCategory.ADMINISTRATION,
            question = "តើនៅពេលលាងសម្អាតរបួសស្អាត (Clean Surgical Wound) ត្រូវជូតសម្អាតតាមទិសដៅណា?",
            options = listOf(
                "ជូតពីកន្លែងស្អាតបំផុត (កណ្តាលមុខរបួស) ចេញទៅខាងក្រៅ ដោយប្រើសំឡី ១ ដុំជូតតែ ១ ដង",
                "ជូតពីខាងក្រៅដែលប្រឡាក់ចូលមកក្នុងមុខរបួស",
                "ប្រើសំឡីដដែលជូតចុះឡើងច្រើនដង",
                "មិនចាំបាច់ពាក់ស្រោមដៃស្អាត/ស្តេរីលទេ"
            ),
            correctIndex = 0,
            explanation = "គោលការណ៍អាស៊ិបទិកក្នុងការលាងរបួស គឺសម្អាតពីផ្នែកស្អាតទៅផ្នែកមិនសូវស្អាត ដើម្បីកុំឱ្យនាំមេរោគពីស្បែកជុំវិញចូលក្នុងមុខរបួស។",
            reference = "បច្ចេកទេសថែទាំរបួស និង IPC",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.NURSING
        ),
        ExamQuestion(
            id = "q_moh_nur_14",
            category = ExamCategory.ADMINISTRATION,
            question = "តើមុនពេលបញ្ចូលឈាម (Blood Transfusion) ដល់អ្នកជំងឺ គិលានុបដ្ឋាកត្រូវផ្ទៀងផ្ទាត់អ្វីជាចាំបាច់?",
            options = listOf(
                "ផ្ទៀងផ្ទាត់ដោយបុគ្គលិក ២ នាក់៖ ឈ្មោះអ្នកជំងឺ លេខកូដ ក្រុមឈាម ABO/Rh លទ្ធផល Cross-match កាលបរិច្ឆេទផុតកំណត់ និងវាស់សញ្ញាជីវិតមុនបញ្ចូល",
                "បញ្ចូលភ្លាមៗដោយមិនចាំបាច់មើលក្រុមឈាម",
                "កម្តៅថង់ឈាមក្នុងទឹកពុះមុនបញ្ចូល",
                "បញ្ចូលរួមជាមួយថ្នាំផ្សះក្នុងខ្សែសេរ៉ូមតែមួយ"
            ),
            correctIndex = 0,
            explanation = "ការផ្ទៀងផ្ទាត់ទ្វេដង និងតាមដានសញ្ញាជីវិតយ៉ាងដិតដល់ក្នុង ១៥ នាទីដំបូង ជួយបង្ការប្រតិកម្មខុសក្រុមឈាមដែលអាចបណ្តាលឱ្យស្លាប់។",
            reference = "គោលការណ៍សុវត្ថិភាពការបញ្ចូលឈាម MoH",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.NURSING
        ),
        ExamQuestion(
            id = "q_moh_nur_15",
            category = ExamCategory.ADMINISTRATION,
            question = "តើករណីគិលានុបដ្ឋាកចាក់ថ្នាំឱ្យអ្នកជំងឺ រួចមុតម្ជុលចំដៃខ្លួនឯង (Needlestick Injury) ត្រូវធ្វើអ្វីដំបូងបំផុត?",
            options = listOf(
                "លាងកន្លែងមុតភ្លាមៗដោយសាប៊ូ និងទឹកហូរច្រើន (ហាមច្របាច់ខ្លាំងពេក) រួចរាយការណ៍ទៅអ្នកទទួលបន្ទុក IPC ដើម្បីវាយតម្លៃ PEP ក្នុងរយៈពេល ៧២ ម៉ោង",
                "បឺតឈាមចេញដោយមាត់",
                "លាក់ទុកមិនប្រាប់អ្នកណាទាំងអស់",
                "លាបប្រេងកូឡាលើមុខរបួស"
            ),
            correctIndex = 0,
            explanation = "ការលាងទឹកសាប៊ូភ្លាមៗ និងការទទួលថ្នាំបង្ការក្រោយការប្រឈម (PEP) ឱ្យបានឆាប់បំផុត (ល្អបំផុតក្នុង ២ ម៉ោង និងមិនឱ្យលើស ៧២ ម៉ោង) ជួយការពារការឆ្លងមេរោគ HIV/HBV។",
            reference = "គោលការណ៍ណែនាំ IPC និង PEP ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.NURSING
        ),
        ExamQuestion(
            id = "q_moh_nur_16",
            category = ExamCategory.ADMINISTRATION,
            question = "តើគោលការណ៍កត់ត្រាវេជ្ជសាស្ត្រ (Nursing Documentation) ដែលត្រឹមត្រូវ ត្រូវមានលក្ខណៈសម្បត្តិអ្វីខ្លះ?",
            options = listOf(
                "ត្រឹមត្រូវតាមការពិត ច្បាស់លាស់ ទាន់ពេលវេលា មានកាលបរិច្ឆេទ-ម៉ោង និងហត្ថលេខាអ្នកកត់ត្រា (ហាមលុបដោយទឹកលុប)",
                "កត់ត្រាទុកមុនពេលធ្វើសកម្មភាពថែទាំ",
                "ប្រើទឹកលុបដើម្បីកែតម្រូវកំហុស",
                "កត់ត្រាតាមការចងចាំនៅចុងសប្តាហ៍"
            ),
            correctIndex = 0,
            explanation = "សំណុំឯកសារអ្នកជំងឺជាភស្តុតាងគតិយុត្ត និងជាមធ្យោបាយទំនាក់ទំនងរវាងក្រុមគ្រូពេទ្យ។ បើសរសេរខុស ត្រូវគូសបន្ទាត់មួយពីលើ រួចស៊ីញ៉េក្បែរនោះ។",
            reference = "ស្តង់ដារវិជ្ជាជីវៈគិលានុបដ្ឋាកកម្ពុជា",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.NURSING
        ),
        ExamQuestion(
            id = "q_moh_nur_17",
            category = ExamCategory.ADMINISTRATION,
            question = "តើការដាក់ទុយោនោម (Urinary Catheterization) ត្រូវអនុវត្តតាមបច្ចេកទេសណា ដើម្បីបង្ការការឆ្លងមេរោគផ្លូវទឹកនោម (CAUTI)?",
            options = listOf(
                "បច្ចេកទេសស្តេរីល (Sterile Aseptic Technique) និងរក្សាថង់ទឹកនោមឱ្យនៅទាបជាងកម្រិតប្លោកនោមជានិច្ច",
                "ដាក់ថង់ទឹកនោមលើពោះអ្នកជំងឺ",
                "ប្រើទុយោចាស់ដែលលាងទឹកធម្មតា",
                "មិនចាំបាច់លាងសម្អាតមុនដាក់ទុយោ"
            ),
            correctIndex = 0,
            explanation = "ការប្រើបច្ចេកទេសស្តេរីល ការរក្សាប្រព័ន្ធបិទជិត និងដាក់ថង់ទឹកនោមទាបជាងប្លោកនោម (មិនប៉ះឥដ្ឋ) ជួយបង្ការការហូរត្រឡប់ និងការឆ្លងមេរោគ CAUTI។",
            reference = "គោលការណ៍ IPC ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.NURSING
        ),
        ExamQuestion(
            id = "q_moh_nur_18",
            category = ExamCategory.ADMINISTRATION,
            question = "តើសីតុណ្ហភាពរាងកាយប៉ុន្មានឡើងទៅ (វាស់តាមក្លៀក) ដែលត្រូវបានចាត់ទុកថាមាន «គ្រុនក្តៅ» (Fever)?",
            options = listOf(
                "≥ ៣៧.៥°C (ឬ ≥ ៣៨.០°C តាមមាត់/ត្រចៀក)",
                "៣៥.៥°C",
                "៣៦.២°C",
                "៣៦.៨°C"
            ),
            correctIndex = 0,
            explanation = "សីតុណ្ហភាពធម្មតារបស់រាងកាយស្ថិតនៅចន្លោះ ៣៦.៥–៣៧.៤°C។ ការកើនឡើង ≥ ៣៧.៥°C តាមក្លៀក (ឬ ≥ ៣៨°C core temp) បង្ហាញពីអាការៈគ្រុនក្តៅ។",
            reference = "បច្ចេកទេសវាស់សញ្ញាជីវិតគិលានុបដ្ឋាក",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.NURSING
        ),
        ExamQuestion(
            id = "q_moh_nur_19",
            category = ExamCategory.ADMINISTRATION,
            question = "តើអ្វីជាការទទួលខុសត្រូវសំខាន់នៃក្រមសីលធម៌គិលានុបដ្ឋាក ចំពោះព័ត៌មានជំងឺរបស់អ្នកជំងឺ?",
            options = listOf(
                "រក្សាការសម្ងាត់វេជ្ជសាស្ត្រ និងគោរពភាពឯកជន សេចក្តីថ្លៃថ្នូររបស់អ្នកជំងឺគ្រប់កាលៈទេសៈ",
                "ថតរូបអ្នកជំងឺបង្ហោះលើបណ្តាញសង្គម",
                "និយាយរឿងជំងឺអ្នកជំងឺប្រាប់អ្នកជិតខាង",
                "បដិសេធមិនថែទាំអ្នកជំងឺក្រីក្រ"
            ),
            correctIndex = 0,
            explanation = "គណៈគិលានុបដ្ឋាកកម្ពុជាតម្រូវឱ្យគិលានុបដ្ឋាកគ្រប់រូបគោរពការសម្ងាត់វិជ្ជាជីវៈ ភាពស្មើភាព និងមិនរើសអើងក្នុងការផ្តល់សេវាថែទាំ។",
            reference = "ក្រមសីលធម៌គិលានុបដ្ឋាក — គណៈគិលានុបដ្ឋាកកម្ពុជា",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.NURSING
        ),
        ExamQuestion(
            id = "q_moh_nur_20",
            category = ExamCategory.ADMINISTRATION,
            question = "តើពេលប្រគល់វេនការងាររវាងគិលានុបដ្ឋាក (Nursing Handover) គួរប្រើទម្រង់ទំនាក់ទំនងស្តង់ដារអ្វីដើម្បីកុំឱ្យភ្លេចព័ត៌មានសំខាន់?",
            options = listOf(
                "SBAR (Situation, Background, Assessment, Recommendation)",
                "និយាយខ្លីៗតែឈ្មោះអ្នកជំងឺ",
                "មិនចាំបាច់ប្រគល់វេនដោយផ្ទាល់",
                "ផ្ញើតែរូបអ៊ីម៉ូជីតាមទូរស័ព្ទ"
            ),
            correctIndex = 0,
            explanation = "ទម្រង់ SBAR (ស្ថានភាពបច្ចុប្បន្ន, ប្រវត្តិ, ការវាយតម្លៃ, អនុសាសន៍) ជាស្តង់ដារសុវត្ថិភាពអ្នកជំងឺអន្តរជាតិសម្រាប់ការប្រគល់វេន និងរាយការណ៍ដល់វេជ្ជបណ្ឌិត។",
            reference = "គោលការណ៍សុវត្ថិភាពអ្នកជំងឺ WHO / MoH",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.NURSING
        )
    )

    val mohMidwiferyQuestions: List<ExamQuestion> = listOf(
        ExamQuestion(
            id = "q_moh_mid_01",
            category = ExamCategory.ADMINISTRATION,
            question = "តាមគោលការណ៍ជាតិសុខភាពមាតា និងទារករបស់ក្រសួងសុខាភិបាល ស្ត្រីមានផ្ទៃពោះគួរទៅពិនិត្យផ្ទៃពោះ (ANC) យ៉ាងតិចប៉ុន្មានដង?",
            options = listOf(
                "យ៉ាងតិច ៤ ដង (និង WHO ថ្មីណែនាំរហូតដល់ ៨ ដងសម្រាប់ការតាមដានដិតដល់)",
                "១ ដងមុនសម្រាលតែប៉ុណ្ណោះ",
                "មិនចាំបាច់ពិនិត្យទេបើមិនឈឺពោះ",
                "២០ ដងក្នុងមួយខែ"
            ),
            correctIndex = 0,
            explanation = "ការពិនិត្យផ្ទៃពោះយ៉ាងតិច ៤ ដង ជួយតាមដានការលូតលាស់ទារក ផ្តល់ថ្នាំជាតិដែក-ហ្វូលីក ចាក់ថ្នាំបង្ការតេតាណុស និងរកឃើញសញ្ញាគ្រោះថ្នាក់ទាន់ពេលវេលា។",
            reference = "មជ្ឈមណ្ឌលជាតិគាំពារមាតា និងទារក (NMCHC)",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MIDWIFERY
        ),
        ExamQuestion(
            id = "q_moh_mid_02",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «ការគ្រប់គ្រងសកម្មនៃដំណាក់កាលទី៣ នៃការសម្រាល» (AMTSL) ដើម្បីបង្ការការហូរឈាមក្រោយសម្រាល (PPH) ប្រើឱសថស្នូលអ្វី?",
            options = listOf(
                "Oxytocin 10 IU ចាក់តាមសាច់ដុំ (IM) ក្នុងរយៈពេល ១ នាទីក្រោយទារកកើត",
                "Aspirin លេប",
                "Diazepam ចាក់សាច់ដុំ",
                "Paracetamol 500mg"
            ),
            correctIndex = 0,
            explanation = "AMTSL មាន ៣ ជំហានសំខាន់៖ ១) ចាក់ Oxytocin 10 IU IM ក្នុង ១ នាទីក្រោយសម្រាលទារក ២) ទាញទងផ្ចិតដោយមានការគ្រប់គ្រង (CCT) ៣) ឈ្លីស្បូនក្រោយសុកធ្លាក់។",
            reference = "ពិធីសារជាតិសម្ភព និងរោគស្ត្រី NMCHC / MoH",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MIDWIFERY
        ),
        ExamQuestion(
            id = "q_moh_mid_03",
            category = ExamCategory.ADMINISTRATION,
            question = "តើតារាង «Partograph» ត្រូវចាប់ផ្តើមកត់ត្រានៅពេលមាត់ស្បូនស្ត្រីសម្រាលបើកដល់ប៉ុន្មានសង់ទីម៉ែត្រ (ដំណាក់កាលសកម្ម)?",
            options = listOf(
                "៤ សង់ទីម៉ែត្រ (ឬ ៥ សង់ទីម៉ែត្រតាម Labour Care Guide ថ្មីរបស់ WHO)",
                "១ សង់ទីម៉ែត្រ",
                "១០ សង់ទីម៉ែត្រ (ពេលសម្រាលរួច)",
                "មុនស្ត្រីមានផ្ទៃពោះ"
            ),
            correctIndex = 0,
            explanation = "Partograph ចាប់ផ្តើមកត់ត្រានៅដំណាក់កាលសកម្ម (Active Phase ≥ ៤ ស.ម.) ដើម្បីតាមដានចង្វាក់បេះដូងទារក ការបើកមាត់ស្បូន ការកន្ត្រាក់ស្បូន និងសញ្ញាជីវិតម្តាយ។",
            reference = "គោលការណ៍ណែនាំការសម្រាលកូនដោយសុវត្ថិភាព MoH",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MIDWIFERY
        ),
        ExamQuestion(
            id = "q_moh_mid_04",
            category = ExamCategory.ADMINISTRATION,
            question = "តើមូលហេតុចម្បងបំផុត (ប្រហែល ៧០–៨០%) នៃការហូរឈាមក្រោយសម្រាល (Postpartum Hemorrhage - PPH) គឺអ្វី?",
            options = listOf(
                "ស្បូនមិនកន្ត្រាក់ ឬស្បូនទន់ (Uterine Atony)",
                "ស្ត្រីញ៉ាំទឹកត្រជាក់",
                "ទារកយំខ្លាំង",
                "ស្ត្រីមានកម្ពស់ខ្ពស់"
            ),
            correctIndex = 0,
            explanation = "មូលហេតុ 4Ts នៃ PPH រួមមាន៖ Tone (ស្បូនមិនកន្ត្រាក់ — ញឹកញាប់ជាងគេ), Trauma (រហែកផ្លូវសម្រាល), Tissue (នៅសល់សុក), Thrombin (វិបត្តិកំណកឈាម)។",
            reference = "ពិធីសារសង្គ្រោះបន្ទាន់សម្ភព EmONC",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MIDWIFERY
        ),
        ExamQuestion(
            id = "q_moh_mid_05",
            category = ExamCategory.ADMINISTRATION,
            question = "តើឱសថជម្រើសទី១ សម្រាប់បង្ការ និងព្យាបាលការប្រកាច់ចំពោះស្ត្រីមានជំងឺបម្រុងក្រឡាភ្លើងធ្ងន់ធ្ងរ (Severe Pre-eclampsia) ឬក្រឡាភ្លើង (Eclampsia) គឺអ្វី?",
            options = listOf(
                "Magnesium Sulfate (MgSO4)",
                "Paracetamol",
                "Vitamin B Complex",
                "Amoxicillin"
            ),
            correctIndex = 0,
            explanation = "Magnesium Sulfate (MgSO4) ជាឱសថស្តង់ដារមាសសម្រាប់បង្ការ និងបញ្ឈប់ការប្រកាច់ក្នុងជំងឺក្រឡាភ្លើង ដោយត្រូវតាមដានដង្ហើម ទឹកនោម និងប្រតិកម្មជង្គង់ (Patellar Reflex)។",
            reference = "ពិធីសារសង្គ្រោះបន្ទាន់សម្ភព EmONC / NMCHC",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MIDWIFERY
        ),
        ExamQuestion(
            id = "q_moh_mid_06",
            category = ExamCategory.ADMINISTRATION,
            question = "តើសញ្ញាសំខាន់ទាំង ២ ដែលកំណត់រោគវិនិច្ឆ័យ «បម្រុងក្រឡាភ្លើង» (Pre-eclampsia) ក្រោយអាយុគភ៌ ២០ សប្តាហ៍ គឺអ្វី?",
            options = listOf(
                "លើសសម្ពាធឈាម (≥ 140/90 mmHg) រួមជាមួយមានប្រូតេអ៊ីនក្នុងទឹកនោម (Proteinuria) ឬសញ្ញាខូចសរីរាង្គ",
                "គ្រុនផ្តាសាយ និងក្អកស្ងួត",
                "សម្ពាធឈាមទាប 90/60 mmHg",
                "រមាស់ដៃជើងតែមួយមុខ"
            ),
            correctIndex = 0,
            explanation = "Pre-eclampsia កើតឡើងក្រោយសប្តាហ៍ទី ២០ នៃគភ៌ ដោយមានសម្ពាធឈាម ≥ 140/90 mmHg និង Proteinuria (ឬសញ្ញាឈឺក្បាលខ្លាំង ស្រវាំងភ្នែក ឈឺចុងដង្ហើម)។",
            reference = "ពិធីសារជាតិសម្ភព និងរោគស្ត្រី NMCHC",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MIDWIFERY
        ),
        ExamQuestion(
            id = "q_moh_mid_07",
            category = ExamCategory.ADMINISTRATION,
            question = "តើចង្វាក់បេះដូងទារកក្នុងផ្ទៃ (Fetal Heart Rate - FHR) ធម្មតា ស្ថិតក្នុងចន្លោះប៉ុន្មានដងក្នុងមួយនាទី?",
            options = listOf(
                "១១០ ទៅ ១៦០ ដង/នាទី (ឬ ១២០–១៦០ ដង/នាទី)",
                "៦០ ទៅ ៨០ ដង/នាទី",
                "១៨០ ទៅ ២២០ ដង/នាទី",
                "៤០ ទៅ ៦០ ដង/នាទី"
            ),
            correctIndex = 0,
            explanation = "ចង្វាក់បេះដូងទារកក្នុងផ្ទៃធម្មតាគឺ ១១០–១៦០ ដង/នាទី។ បើទាបជាង ១១០ ឬខ្ពស់ជាង ១៦០ ដង/នាទី ជាសញ្ញាទារកខ្សោយ/ថប់ដង្ហើមក្នុងផ្ទៃ (Fetal Distress)។",
            reference = "គោលការណ៍ណែនាំឆ្មប ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MIDWIFERY
        ),
        ExamQuestion(
            id = "q_moh_mid_08",
            category = ExamCategory.ADMINISTRATION,
            question = "តើការថែទាំទារកទើបកើតភ្លាមៗ (EENC - Early Essential Newborn Care) ជំហានដំបូងបំផុតក្នុង ៣០ វិនាទីដំបូងគឺអ្វី?",
            options = listOf(
                "ជូតសម្ងួតខ្លួនទារកឱ្យស្ងួតស្អាតភ្លាមៗ ហើយដាក់ទារកឱ្យប៉ះស្បែកផ្ទាល់នឹងទ្រូងម្តាយ (Skin-to-Skin Contact)",
                "យកទារកទៅងូតទឹកភ្លាមៗក្រោយកើត",
                "បូមមាត់ច្រមុះទារកគ្រប់រូបទោះទារកយំល្អក៏ដោយ",
                "កាត់ទងផ្ចិតភ្លាមក្នុង ៥ វិនាទី"
            ),
            correctIndex = 0,
            explanation = "EENC ផ្តោតលើ៖ ១) ជូតសម្ងួតភ្លាម ២) ប៉ះស្បែកផ្ទាល់នឹងម្តាយយ៉ាងតិច ៩០ នាទី ៣) កាត់ទងផ្ចិតពេលឈប់លោត (១–៣ នាទី) ៤) បំបៅដោះម្តាយភ្លាមៗក្នុងម៉ោងដំបូង។",
            reference = "គោលការណ៍ជាតិ EENC ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MIDWIFERY
        ),
        ExamQuestion(
            id = "q_moh_mid_09",
            category = ExamCategory.ADMINISTRATION,
            question = "តើ «ពិន្ទុ APGAR» សម្រាប់វាយតម្លៃសុខភាពទារកទើបកើត ត្រូវបានវាយតម្លៃនៅនាទីទីប៉ុន្មានក្រោយកើត?",
            options = listOf(
                "នាទីទី ១ និងនាទីទី ៥ ក្រោយកើត",
                "នាទីទី ៣០ និង ៦០",
                "២៤ ម៉ោងក្រោយកើត",
                "១ សប្តាហ៍ក្រោយកើត"
            ),
            correctIndex = 0,
            explanation = "ពិន្ទុ APGAR (០–១០ ពិន្ទុ) វាយតម្លៃ ៥ ចំណុច (Appearance, Pulse, Grimace, Activity, Respiration) នៅនាទីទី ១ និងទី ៥ ក្រោយទារកកើត។",
            reference = "ពិធីសារថែទាំទារកទើបកើត NMCHC",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MIDWIFERY
        ),
        ExamQuestion(
            id = "q_moh_mid_10",
            category = ExamCategory.ADMINISTRATION,
            question = "តើការផ្តល់ថ្នាំជាតិដែក និងអាស៊ីតហ្វូលីក (Iron-Folic Acid) ដល់ស្ត្រីមានផ្ទៃពោះ មានអត្ថប្រយោជន៍សំខាន់អ្វី?",
            options = listOf(
                "បង្ការភាពស្លេកស្លាំងរបស់ម្តាយ និងបង្ការភាពមិនប្រក្រតីបំពង់ប្រសាទ (Neural Tube Defects) របស់ទារក",
                "ព្យាបាលជំងឺផ្តាសាយ",
                "បង្កើនសម្ពាធឈាម",
                "ជំនួសការចាក់វ៉ាក់សាំងតេតាណុស"
            ),
            correctIndex = 0,
            explanation = "ក្រសួងសុខាភិបាលណែនាំឱ្យស្ត្រីមានផ្ទៃពោះលេបថ្នាំជាតិដែក-អាស៊ីតហ្វូលីក ១ គ្រាប់/ថ្ងៃ (យ៉ាងតិច ៩០ គ្រាប់អំឡុងមានផ្ទៃពោះ និង ៤២ គ្រាប់ក្រោយសម្រាល)។",
            reference = "កម្មវិធីអាហារូបត្ថម្ភជាតិ NMCHC",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MIDWIFERY
        ),
        ExamQuestion(
            id = "q_moh_mid_11",
            category = ExamCategory.ADMINISTRATION,
            question = "តើស្ត្រីគួរចាប់ផ្តើមបំបៅដោះទារកដំបូង (ទឹកដោះដំបូង/Colostrum) នៅពេលណាក្រោយសម្រាល?",
            options = listOf(
                "ក្នុងរយៈពេល ១ ម៉ោងដំបូងក្រោយទារកកើត ហើយបំបៅតែទឹកដោះម្តាយសុទ្ធរយៈពេល ៦ ខែ",
                "រង់ចាំ ៣ ថ្ងៃក្រោយសម្រាល",
                "ច្របាច់ទឹកដោះដំបូងចោលសិន",
                "ផ្តល់ទឹកឃ្មុំឱ្យទារកមុនបំបៅដោះ"
            ),
            correctIndex = 0,
            explanation = "ទឹកដោះដំបូង (Colostrum) សម្បូរអង់ទីគ័រដូចជាវ៉ាក់សាំងធម្មជាតិដំបូងសម្រាប់ទារក និងជួយជំរុញស្បូនម្តាយកន្ត្រាក់បង្ការការហូរឈាម។",
            reference = "គោលការណ៍ជាតិចិញ្ចឹមទារក និងកុមារតូច (IYCF)",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MIDWIFERY
        ),
        ExamQuestion(
            id = "q_moh_mid_12",
            category = ExamCategory.ADMINISTRATION,
            question = "តើការហូរឈាមក្រោយសម្រាលធម្មតា (PPH) ត្រូវបានកំណត់ថានៅពេលស្ត្រីបាត់បង់ឈាមចាប់ពីប៉ុន្មានមីលីលីត្រឡើងទៅ?",
            options = listOf(
                "≥ ៥០០ មីលីលីត្រ (ក្រោយសម្រាលតាមធម្មជាតិ) ឬ ≥ ១,០០០ មីលីលីត្រ (ក្រោយវះកាត់)",
                "≥ ៥០ មីលីលីត្រ",
                "≥ ១០០ មីលីលីត្រ",
                "≥ ២០០ មីលីលីត្រ"
            ),
            correctIndex = 0,
            explanation = "PPH កំណត់ជាការបាត់បង់ឈាម ≥ 500 mL ក្នុងរយៈពេល ២៤ ម៉ោងក្រោយសម្រាលតាមធម្មជាតិ ឬបរិមាណណាមួយដែលធ្វើឱ្យស្ត្រីមានសញ្ញាខ្សោយ/ស្តុក។",
            reference = "ពិធីសារសង្គ្រោះបន្ទាន់សម្ភព EmONC",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MIDWIFERY
        ),
        ExamQuestion(
            id = "q_moh_mid_13",
            category = ExamCategory.ADMINISTRATION,
            question = "តើរយៈពេលនៃការសម្រាលកូនធម្មតា ត្រូវបានបែងចែកជាប៉ុន្មានដំណាក់កាល?",
            options = listOf(
                "៤ ដំណាក់កាល (១.បើកមាត់ស្បូន ២.បង្កើតទារក ៣.ទម្លាក់សុក ៤.តាមដាន ២ ម៉ោងដំបូងក្រោយសម្រាល)",
                "២ ដំណាក់កាល",
                "១ ដំណាក់កាល",
                "៦ ដំណាក់កាល"
            ),
            correctIndex = 0,
            explanation = "ដំណាក់កាលទាំង ៤ នៃការសម្រាលមានសារៈសំខាន់ដូចគ្នា ជាពិសេសដំណាក់កាលទី ៤ (២ ម៉ោងដំបូងក្រោយសម្រាល) ដែលងាយមានការហូរឈាម PPH បំផុត។",
            reference = "សម្ភព និងរោគស្ត្រីមូលដ្ឋាន NMCHC",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MIDWIFERY
        ),
        ExamQuestion(
            id = "q_moh_mid_14",
            category = ExamCategory.ADMINISTRATION,
            question = "តើទារកទើបកើតត្រូវចាក់វីតាមីនអ្វី (IM) ដើម្បីបង្ការជំងឺហូរឈាមលើទារកទើបកើត (Vitamin K Deficiency Bleeding)?",
            options = listOf(
                "Vitamin K1 (1 mg ចាក់សាច់ដុំភ្លៅខាងក្រៅ)",
                "Vitamin C",
                "Vitamin D",
                "Vitamin B12"
            ),
            correctIndex = 0,
            explanation = "ទារកទើបកើតមានកម្រិត Vitamin K ទាប ដូច្នេះត្រូវចាក់ Vitamin K1 1 mg (0.5 mg បើទារក < 1500g) ដើម្បីបង្ការការហូរឈាមក្នុងខួរក្បាល និងពោះវៀន។",
            reference = "គោលការណ៍ជាតិថែទាំទារកទើបកើត EENC",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MIDWIFERY
        ),
        ExamQuestion(
            id = "q_moh_mid_15",
            category = ExamCategory.ADMINISTRATION,
            question = "តើគួរងូតទឹកដំបូងឱ្យទារកទើបកើតនៅពេលណា ដើម្បីបង្ការភាពត្រជាក់ខ្លួន (Hypothermia)?",
            options = listOf(
                "រង់ចាំយ៉ាងតិច ២៤ ម៉ោងក្រោយទារកកើត",
                "ភ្លាមៗក្នុង ១០ នាទីក្រោយកើត",
                "២ ម៉ោងក្រោយកើត",
                "១ ខែក្រោយកើត"
            ),
            correctIndex = 0,
            explanation = "ការពន្យារពេលងូតទឹកយ៉ាងតិច ២៤ ម៉ោង ជួយរក្សាស្រទាប់ការពារស្បែក (Vernix) និងការពារទារកកុំឱ្យធ្លាក់កម្តៅខ្លួន (Hypothermia)។",
            reference = "គោលការណ៍ជាតិ EENC ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MIDWIFERY
        ),
        ExamQuestion(
            id = "q_moh_mid_16",
            category = ExamCategory.ADMINISTRATION,
            question = "តើសញ្ញាគ្រោះថ្នាក់ពេលមានផ្ទៃពោះដែលតម្រូវឱ្យស្ត្រីមកមណ្ឌលសុខភាព ឬមន្ទីរពេទ្យភ្លាមៗ រួមមានអ្វីខ្លះ?",
            options = listOf(
                "ធ្លាក់ឈាមតាមទ្វារមាស ឈឺក្បាលខ្លាំង/ស្រវាំងភ្នែក ហើមមុខ/ដៃ គ្រុនក្តៅខ្លាំង បែកទឹកភ្លោះមុនឈឺពោះ ឬទារកលែងរើ",
                "ឃ្លានអាហារធម្មតា",
                "ទារករើញឹកញាប់ធម្មតា",
                "ឡើងទម្ងន់ ១ គីឡូក្រាមក្នុងមួយខែ"
            ),
            correctIndex = 0,
            explanation = "ឆ្មបត្រូវអប់រំស្ត្រីមានផ្ទៃពោះ និងក្រុមគ្រួសារឱ្យស្គាល់សញ្ញាគ្រោះថ្នាក់ទាំងនេះ ដើម្បីបញ្ជូនមកសង្គ្រោះទាន់ពេលវេលា។",
            reference = "សៀវភៅតាមដានសុខភាពមាតា និងទារក (សៀវភៅពណ៌ផ្កាឈូក)",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MIDWIFERY
        ),
        ExamQuestion(
            id = "q_moh_mid_17",
            category = ExamCategory.ADMINISTRATION,
            question = "តើរយៈពេល «ក្រោយសម្រាល» (Postpartum / Puerperium Period) ត្រូវបានគិតរយៈពេលប៉ុន្មានសប្តាហ៍ក្រោយសម្រាល?",
            options = listOf(
                "៦ សប្តាហ៍ (៤២ ថ្ងៃ)",
                "១ សប្តាហ៍ (៧ ថ្ងៃ)",
                "២ សប្តាហ៍",
                "២៤ សប្តាហ៍"
            ),
            correctIndex = 0,
            explanation = "រយៈពេល ៦ សប្តាហ៍ (៤២ ថ្ងៃ) ក្រោយសម្រាល គឺជាពេលដែលសរីរាង្គបន្តពូជរបស់ម្តាយវិលត្រឡប់ទៅរកសភាពដើមវិញ ហើយត្រូវមានការតាមដានសុខភាពម្តាយ-ទារក (PNC)។",
            reference = "ពិធីសារថែទាំក្រោយសម្រាល NMCHC",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MIDWIFERY
        ),
        ExamQuestion(
            id = "q_moh_mid_18",
            category = ExamCategory.ADMINISTRATION,
            question = "តើវិធីគណនាថ្ងៃកំណត់សម្រាល (Expected Date of Delivery - EDD) តាមរូបមន្ត Naegele's Rule ធ្វើដូចម្តេច?",
            options = listOf(
                "ថ្ងៃដំបូងនៃរដូវចុងក្រោយ (LMP) + ៧ ថ្ងៃ - ៣ ខែ + ១ ឆ្នាំ",
                "LMP + ១០ ថ្ងៃ + ៦ ខែ",
                "LMP - ៧ ថ្ងៃ + ៩ ខែ",
                "LMP + ៣០ ថ្ងៃ + ១ ឆ្នាំ"
            ),
            correctIndex = 0,
            explanation = "រូបមន្ត Naegele's Rule (LMP + 7 ថ្ងៃ - 3 ខែ + 1 ឆ្នាំ ឬ + 280 ថ្ងៃ) ប្រើសម្រាប់ប៉ាន់ស្មានថ្ងៃសម្រាលសម្រាប់ស្ត្រីមានវដ្តរដូវទៀងទាត់ ២៨ ថ្ងៃ។",
            reference = "សម្ភព និងរោគស្ត្រីមូលដ្ឋាន",
            difficulty = QuestionDifficulty.MEDIUM,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MIDWIFERY
        ),
        ExamQuestion(
            id = "q_moh_mid_19",
            category = ExamCategory.ADMINISTRATION,
            question = "តើថ្នាំបង្ការអ្វីខ្លះដែលទារកទើបកើតគួរទទួលភ្លាមៗក្នុងរយៈពេល ២៤ ម៉ោងដំបូងក្រោយកើត តាមកម្មវិធីជាតិ EPI កម្ពុជា?",
            options = listOf(
                "វ៉ាក់សាំងការពារជំងឺរលាកថ្លើមប្រភេទ B (HepB Birth Dose) និងវ៉ាក់សាំងរបេង (BCG)",
                "វ៉ាក់សាំងកញ្ជ្រឹល (Measles)",
                "វ៉ាក់សាំងជំងឺរលាកខួរក្បាលជប៉ុន (JE)",
                "វ៉ាក់សាំងមហារីកមាត់ស្បូន (HPV)"
            ),
            correctIndex = 0,
            explanation = "ការចាក់ HepB Birth Dose ក្នុង ២៤ ម៉ោងដំបូង ជួយកាត់ផ្តាច់ការចម្លងរលាកថ្លើមប្រភេទ B ពីម្តាយទៅកូនបានយ៉ាងមានប្រសិទ្ធភាព រួមជាមួយ BCG ការពារជំងឺរបេងធ្ងន់ធ្ងរ។",
            reference = "កម្មវិធីជាតិផ្តល់ថ្នាំបង្ការ (NIP / EPI Cambodia)",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MIDWIFERY
        ),
        ExamQuestion(
            id = "q_moh_mid_20",
            category = ExamCategory.ADMINISTRATION,
            question = "តើការថែទាំទងផ្ចិតទារកទើបកើតត្រឹមត្រូវតាមគោលការណ៍ក្រសួងសុខាភិបាល គួរអនុវត្តដូចម្តេច?",
            options = listOf(
                "រក្សាទងផ្ចិតឱ្យស្អាត និងស្ងួត (Clean & Dry Cord Care) ហាមលាបសារធាតុមិនស្អាតដូចជាប្រេង ម្សៅ ឬថ្នាំបុរាណ",
                "រុំបិទជិតដោយកន្សែងសើមជានិច្ច",
                "លាបប្រេងកូឡា ឬផេះលើទងផ្ចិត",
                "ទាញទងផ្ចិតចេញដោយដៃមុនពេលជ្រុះ"
            ),
            correctIndex = 0,
            explanation = "ការរក្សាទងផ្ចិតឱ្យស្អាត និងស្ងួត ជួយបង្ការការឆ្លងមេរោគទងផ្ចិត (Omphalitis) និងជំងឺតេតាណុសលើទារកទើបកើត។",
            reference = "គោលការណ៍ជាតិ EENC ក្រសួងសុខាភិបាល",
            difficulty = QuestionDifficulty.EASY,
            ministry = CambodiaMinistry.MOH,
            healthSpecialty = HealthSpecialty.MIDWIFERY
        )
    )
}
