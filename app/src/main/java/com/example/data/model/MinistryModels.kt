package com.example.data.model

enum class CambodiaMinistry(
    val id: String,
    val acronym: String,
    val nameKh: String,
    val shortNameKh: String,
    val missionKh: String,
    val contractRolesKh: List<String>,
    val examTopicsKh: List<String>,
    val legalRefKh: String
) {
    MCS(
        id = "MINISTRY_MCS",
        acronym = "MCS",
        nameKh = "ក្រសួងមុខងារសាធារណៈ",
        shortNameKh = "មុខងារសាធារណៈ",
        missionKh = "ដឹកនាំ និងគ្រប់គ្រងវិស័យមុខងារសាធារណៈ កំណែទម្រង់រដ្ឋបាលសាធារណៈ ប្រព័ន្ធជ្រើសរើសមន្ត្រីប្រកបដោយគុណាធិបតេយ្យ និងការគ្រប់គ្រងធនធានមនុស្សមន្ត្រីរាជការ។",
        contractRolesKh = listOf(
            "មន្ត្រីកិច្ចព្រមព្រៀងការងាររដ្ឋបាលមុខងារសាធារណៈ",
            "មន្ត្រីគ្រប់គ្រងធនធានមនុស្ស និងប្រព័ន្ធ HRMIS",
            "មន្ត្រីកំណែទម្រង់រដ្ឋបាលសាធារណៈ (PAR)",
            "មន្ត្រីរៀបចំការប្រឡងប្រជែង និងវាយតម្លៃសមិទ្ធកម្ម"
        ),
        examTopicsKh = listOf(
            "ច្បាប់ស្តីពីសហលក្ខន្តិកៈមន្ត្រីរាជការស៊ីវិល និងអនុក្រឹត្យមន្ត្រីកិច្ចព្រមព្រៀងការងារ",
            "វិធានការគន្លឹះទាំង 3 ក្នុងការកែទម្រង់រដ្ឋបាលសាធារណៈ (នីតិកាលទី 7)",
            "និយាមនីតិវិធីប្រតិបត្តិ (SOP) ប្រឡងប្រជែងជ្រើសរើសមន្ត្រី «ជាប់ដោយមោទនៈ ធ្លាក់ដោយអស់ចិត្ត»",
            "ប្រព័ន្ធគ្រប់គ្រងធនធានមនុស្ស (HRMIS) បៀវត្ស វិន័យ និងសាលាភូមិន្ទរដ្ឋបាល (ERA)"
        ),
        legalRefKh = "ច្បាប់សហលក្ខន្តិកៈមន្ត្រីរាជការ និងកម្មវិធីជាតិកំណែទម្រង់រដ្ឋបាលសាធារណៈ"
    ),
    MOH(
        id = "MINISTRY_MOH",
        acronym = "MoH",
        nameKh = "ក្រសួងសុខាភិបាល",
        shortNameKh = "សុខាភិបាល",
        missionKh = "ពង្រឹងប្រព័ន្ធសេវាសុខាភិបាលសាធារណៈ មណ្ឌលសុខភាព មន្ទីរពេទ្យបង្អែក ការបង្ការជំងឺ និងការគ្របដណ្តប់សុខភាពជាសកល។",
        contractRolesKh = listOf(
            "មន្ត្រីគិលានុបដ្ឋាក / ឆ្មបកិច្ចព្រមព្រៀង",
            "មន្ត្រីឱសថសាស្ត្រ និងមន្ទីរពិសោធន៍",
            "មន្ត្រីរដ្ឋបាល និងព័ត៌មានសុខាភិបាល",
            "មន្ត្រីសុខភាពសាធារណៈ"
        ),
        examTopicsKh = listOf(
            "ប្រព័ន្ធសេវាសុខាភិបាលមូលដ្ឋាន (មណ្ឌលសុខភាព MPA និងមន្ទីរពេទ្យ CPA)",
            "ការគ្របដណ្តប់សុខភាពជាសកល (UHC) និងមូលនិធិសមធម៌ / ប.ស.ស.",
            "ការបង្ការ និងគ្រប់គ្រងការឆ្លងរោគ (IPC) និងសុវត្ថិភាពអ្នកជំងឺ",
            "ក្រមសីលធម៌វិជ្ជាជីវៈសុខាភិបាល និងការសម្ងាត់វេជ្ជសាស្ត្រ"
        ),
        legalRefKh = "ផែនការយុទ្ធសាស្ត្រសុខាភិបាល និងក្រមសីលធម៌វិជ្ជាជីវៈ"
    );

    companion object {
        fun fromIdOrNull(id: String): CambodiaMinistry? =
            entries.firstOrNull { it.id == id }
    }
}

data class MinistryProgressStat(
    val ministry: CambodiaMinistry,
    val attemptsCount: Int,
    val averageScore: Int?,
    val specializedQuestionsCount: Int
)

/**
 * Specialized exam tracks under the Ministry of Health (ក្រសួងសុខាភិបាល - MoH),
 * each organized separately with a dedicated 1,000-question capacity target.
 */
enum class HealthSpecialty(
    val id: String,
    val code: String,
    val nameKh: String,
    val shortNameKh: String,
    val descriptionKh: String,
    val topicsKh: List<String>,
    val legalRefKh: String,
    val targetQuestionsCount: Int = 1000
) {
    MEDICINE(
        id = "MOH_MEDICINE",
        code = "MED",
        nameKh = "ឯកទេសវេជ្ជសាស្ត្រទូទៅ (វេជ្ជបណ្ឌិត)",
        shortNameKh = "វេជ្ជសាស្ត្រ",
        descriptionKh = "រោគវិនិច្ឆ័យ ការព្យាបាលជំងឺទូទៅ កុមារ សង្គ្រោះបន្ទាន់ ជំងឺឆ្លង និងជំងឺមិនឆ្លងតាមពិធីសារក្រសួងសុខាភិបាល។",
        topicsKh = listOf(
            "ពិធីសារព្យាបាលជំងឺទូទៅ និងជំងឺកុមារ (CPG / IMCI)",
            "ការសង្គ្រោះបន្ទាន់ (ABCDE, CPR, Shock Management)",
            "ជំងឺមិនឆ្លង (លើសសម្ពាធឈាម ទឹកនោមផ្អែម ជំងឺបេះដូង)",
            "ជំងឺឆ្លងសំខាន់ៗនៅកម្ពុជា (របេង គ្រុនឈាម គ្រុនចាញ់ រលាកថ្លើម)"
        ),
        legalRefKh = "គោលការណ៍ណែនាំព្យាបាលគ្លីនិកក្រសួងសុខាភិបាល (CPG)"
    ),
    NURSING(
        id = "MOH_NURSING",
        code = "NUR",
        nameKh = "ឯកទេសគិលានុបដ្ឋាក (ថែទាំវេជ្ជសាស្ត្រ)",
        shortNameKh = "គិលានុបដ្ឋាក",
        descriptionKh = "បច្ចេកទេសថែទាំអ្នកជំងឺ សញ្ញាជីវិត ការផ្តល់ថ្នាំ 5 ត្រូវ ការព្យួរសេរ៉ូម ការលាងរបួស និងការបង្ការការឆ្លងរោគ (IPC)។",
        topicsKh = listOf(
            "ដំណើរការថែទាំគិលានុបដ្ឋាក (Nursing Process) និងសញ្ញាជីវិត",
            "សុវត្ថិភាពការចាក់ថ្នាំ និងការផ្តល់ឱសថ (គោលការណ៍ 5 ត្រូវ)",
            "ការបង្ការ និងគ្រប់គ្រងការឆ្លងរោគ (IPC / អនាម័យដៃ 5 ពេល)",
            "ការថែទាំរបួស ការព្យួរសេរ៉ូម និងក្រមសីលធម៌គិលានុបដ្ឋាក"
        ),
        legalRefKh = "គោលការណ៍ណែនាំគិលានុបដ្ឋាក និង IPC ក្រសួងសុខាភិបាល"
    ),
    MIDWIFERY(
        id = "MOH_MIDWIFERY",
        code = "MID",
        nameKh = "ឯកទេសឆ្មប (សម្ភព និងរោគស្ត្រី)",
        shortNameKh = "ឆ្មប",
        descriptionKh = "ការពិនិត្យផ្ទៃពោះ (ANC) ការសម្រាលកូនដោយសុវត្ថិភាព តារាងតាមដានការឈឺពោះ (Partograph) និងសង្គ្រោះបន្ទាន់សម្ភព។",
        topicsKh = listOf(
            "ការពិនិត្យថែទាំផ្ទៃពោះយ៉ាងតិច 4 ដង (ANC) និងសញ្ញាគ្រោះថ្នាក់",
            "ការគ្រប់គ្រងដំណាក់កាលសម្រាល និងការប្រើ Partograph",
            "ការបង្ការ និងសង្គ្រោះការហូរឈាមក្រោយសម្រាល (PPH / AMTSL) និងក្រឡាភ្លើង",
            "ការថែទាំទារកទើបកើតភ្លាមៗ (EENC) និងការបំបៅដោះម្តាយ"
        ),
        legalRefKh = "ពិធីសារជាតិស្តីពីសុខភាពមាតា និងទារក (NMCHC)"
    ),
    PHARMACY(
        id = "MOH_PHARMACY",
        code = "PHA",
        nameKh = "ឯកទេសឱសថសាស្ត្រ (ឱសថការី)",
        shortNameKh = "ឱសថសាស្ត្រ",
        descriptionKh = "ឱសថវិទ្យា បញ្ជីឱសថសារវន្តជាតិ ការគ្រប់គ្រងឃ្លាំងឱសថ (FEFO/Cold Chain) និងការប្រើប្រាស់ថ្នាំផ្សះសមហេតុផល។",
        topicsKh = listOf(
            "ឱសថវិទ្យា (Pharmacology) ផលរំខាន និងអន្តរកម្មឱសថ",
            "ការគ្រប់គ្រងស្តុកឱសថ (FEFO/FIFO) និងប្រព័ន្ធត្រជាក់វ៉ាក់សាំង (2–8°C)",
            "ការប្រើប្រាស់ឱសថផ្សះសមហេតុផល និងការទប់ស្កាត់ភាពស៊ាំថ្នាំ (AMR)",
            "ច្បាប់ស្តីពីការគ្រប់គ្រងឱសថ និងគុណភាពឱសថ (DDF)"
        ),
        legalRefKh = "ច្បាប់គ្រប់គ្រងឱសថ និងបញ្ជីឱសថសារវន្តជាតិកម្ពុជា"
    ),
    LABORATORY(
        id = "MOH_LABORATORY",
        code = "LAB",
        nameKh = "ឯកទេសមន្ទីរពិសោធន៍វេជ្ជសាស្ត្រ",
        shortNameKh = "មន្ទីរពិសោធន៍",
        descriptionKh = "ការយកសំណាក លោហិតវិទ្យា (CBC) ជីវគីមី មីក្រូជីវសាស្ត្រ ប៉ារ៉ាស៊ីតវិទ្យា សុវត្ថិភាពជីវសាស្ត្រ និងការធានាគុណភាព។",
        topicsKh = listOf(
            "នីតិវិធីយក ដាក់ស្លាក និងរក្សាសំណាកឈាម ទឹកនោម និងកំហាក",
            "លោហិតវិទ្យា (CBC, ក្រុមឈាម ABO/Rh) និងជីវគីមីឈាម",
            "មីក្រូជីវសាស្ត្រ (Gram Stain, AFB របេង) និងតេស្តរហ័ស (RDT)",
            "សុវត្ថិភាពជីវសាស្ត្រ (Biosafety) និងការត្រួតពិនិត្យគុណភាព (IQC/EQA)"
        ),
        legalRefKh = "ស្តង់ដារគុណភាព និងសុវត្ថិភាពមន្ទីរពិសោធន៍ជាតិ (BMLS)"
    ),
    PUBLIC_HEALTH(
        id = "MOH_PUBLIC_HEALTH",
        code = "PH",
        nameKh = "ឯកទេសសុខភាពសាធារណៈ និងរដ្ឋបាល",
        shortNameKh = "សុខភាពសាធារណៈ",
        descriptionKh = "រោគរាតត្បាតវិទ្យា កម្មវិធីជាតិផ្តល់ថ្នាំបង្ការ (EPI) សេវាមណ្ឌលសុខភាព MPA/CPA ប្រព័ន្ធ HMIS និង UHC។",
        topicsKh = listOf(
            "រោគរាតត្បាតវិទ្យា ការតាមដានជំងឺឆ្លង និងការឆ្លើយតបការផ្ទុះជំងឺ",
            "កម្មវិធីជាតិផ្តល់ថ្នាំបង្ការ (EPI) និងសុខភាពបរិស្ថាន",
            "ប្រព័ន្ធសេវាសុខាភិបាល (MPA មណ្ឌលសុខភាព និង CPA មន្ទីរពេទ្យបង្អែក)",
            "ការគ្របដណ្តប់សុខភាពជាសកល (UHC, មូលនិធិសមធម៌, ប.ស.ស.) និង HMIS"
        ),
        legalRefKh = "ផែនការយុទ្ធសាស្ត្រសុខាភិបាលជាតិ និង NIPH"
    ),
    PROFESSIONAL_ETHICS(
        id = "MOH_ETHICS",
        code = "ETH",
        nameKh = "ក្រមសីលធម៌វិជ្ជាជីវៈសុខាភិបាល",
        shortNameKh = "ក្រមសីលធម៌វិជ្ជាជីវៈ",
        descriptionKh = "សិទ្ធិអ្នកជំងឺ ការរក្សាការសម្ងាត់វេជ្ជសាស្ត្រ ការយល់ព្រមក្រោយការពន្យល់ (Informed Consent) ច្បាប់គ្រប់គ្រងអ្នកប្រកបវិជ្ជាជីវៈសុខាភិបាល និងគណៈវិជ្ជាជីវៈទាំង 5 នៅកម្ពុជា។",
        topicsKh = listOf(
            "ច្បាប់ស្តីពីការគ្រប់គ្រងអ្នកប្រកបវិជ្ជាជីវៈវិស័យសុខាភិបាល 2016 និងអាជ្ញាប័ណ្ណប្រកបវិជ្ជាជីវៈ",
            "គោលការណ៍សីលធម៌វេជ្ជសាស្ត្រទាំង 4 (Autonomy, Beneficence, Non-Maleficence, Justice)",
            "សិទ្ធិអ្នកជំងឺ ការយល់ព្រមក្រោយការពន្យល់ (Informed Consent) និងការរក្សាការសម្ងាត់",
            "គណៈវិជ្ជាជីវៈសុខាភិបាលទាំង 5 នៅកម្ពុជា ទំនាស់ផលប្រយោជន៍ និងវិន័យវិជ្ជាជីវៈ"
        ),
        legalRefKh = "ច្បាប់គ្រប់គ្រងអ្នកប្រកបវិជ្ជាជីវៈសុខាភិបាល 2016 និងក្រមសីលធម៌វិជ្ជាជីវៈ"
    );

    companion object {
        fun fromIdOrNull(id: String): HealthSpecialty? =
            entries.firstOrNull { it.id == id }
    }
}

data class HealthSpecialtyProgressStat(
    val specialty: HealthSpecialty,
    val attemptsCount: Int,
    val averageScore: Int?,
    val questionsInBankCount: Int
)
