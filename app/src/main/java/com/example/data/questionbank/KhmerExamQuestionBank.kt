package com.example.data.questionbank

import com.example.data.model.CambodiaMinistry
import com.example.data.model.ExamCategory
import com.example.data.model.ExamQuestion
import com.example.data.model.HealthSpecialty

object KhmerExamQuestionBank {

    private val bundledGeneralQuestions: List<ExamQuestion> = buildList {
        addAll(KhmerExamQuestionBankPart1.generalKnowledgeQuestions)
        addAll(KhmerExamQuestionBankPart3.generalKnowledgeExtra)
        addAll(KhmerExamQuestionBankPart6.generalKnowledgeExtra2)
        addAll(KhmerExamQuestionBankPart8.generalCultureQuestions)
        addAll(KhmerExamQuestionBankPart8.nationalPolicyQuestions)
        addAll(KhmerExamQuestionBankPart9.historyQuestions)
        addAll(KhmerExamQuestionBankPart9.currentEventsQuestions)
        addAll(KhmerExamQuestionBankPart10.generalCultureAndEventsExtra)
        addAll(KhmerExamQuestionBankPart1.civilServiceLawQuestions)
        addAll(KhmerExamQuestionBankPart3.civilServiceLawExtra)
        addAll(KhmerExamQuestionBankPart6.civilServiceLawExtra2)
        addAll(KhmerExamQuestionBankPart1.administrationQuestions)
        addAll(KhmerExamQuestionBankPart4.administrationExtra)
        addAll(KhmerExamQuestionBankPart6.administrationExtra2)
        addAll(KhmerExamQuestionBankPart2.logicIqQuestions)
        addAll(KhmerExamQuestionBankPart4.logicIqExtra)
        addAll(KhmerExamQuestionBankPart7.logicIqExtra2)
        addAll(KhmerExamQuestionBankPart2.digitalGovQuestions)
        addAll(KhmerExamQuestionBankPart5.digitalGovExtra)
        addAll(KhmerExamQuestionBankPart7.digitalGovExtra2)
        addAll(KhmerExamQuestionBankPart2.englishQuestions)
        addAll(KhmerExamQuestionBankPart5.englishExtra)
        addAll(KhmerExamQuestionBankPart7.englishExtra2)
    }

    private val bundledMinistryQuestions: List<ExamQuestion> = buildList {
        addAll(MinistryQuestionBankPart15.mcsQuestions)
        addAll(MinistryQuestionBankPart16.mcsQuestionsExtra)
        addAll(MinistryQuestionBankPart1.mohQuestions)
        addAll(MinistryQuestionBankPart3.mohQuestionsExtra)
        addAll(MinistryQuestionBankPart5.mohQuestionsExtra2)
        addAll(MinistryQuestionBankPart10.mohQuestionsExtra3)
        addAll(MinistryQuestionBankPart17.mohMedicineQuestions)
        addAll(MinistryQuestionBankPart17.mohNursingQuestions)
        addAll(MinistryQuestionBankPart17.mohMidwiferyQuestions)
        addAll(MinistryQuestionBankPart18.mohPharmacyQuestions)
        addAll(MinistryQuestionBankPart18.mohLaboratoryQuestions)
        addAll(MinistryQuestionBankPart18.mohPublicHealthQuestions)
        addAll(MinistryQuestionBankPart19.mohEthicsQuestions)
    }

    @Volatile
    private var bundledAssetQuestions: List<ExamQuestion> = emptyList()

    @Volatile
    var isBundledAssetsLoaded: Boolean = false
        private set

    @Volatile
    private var dynamicQuestions: List<ExamQuestion> = emptyList()

    @Volatile
    private var _generalQuestions: List<ExamQuestion> = bundledGeneralQuestions

    @Volatile
    private var _ministryQuestions: List<ExamQuestion> = bundledMinistryQuestions

    @Volatile
    private var _allQuestions: List<ExamQuestion> = bundledGeneralQuestions + bundledMinistryQuestions

    @Volatile
    private var _byIdMap: Map<String, ExamQuestion> = _allQuestions.associateBy { it.id }

    val generalQuestions: List<ExamQuestion>
        get() = _generalQuestions

    val ministryQuestions: List<ExamQuestion>
        get() = _ministryQuestions

    val allQuestions: List<ExamQuestion>
        get() = _allQuestions

    val dynamicQuestionsCount: Int
        get() = dynamicQuestions.size

    @Synchronized
    fun registerBundledAssetQuestions(questions: List<ExamQuestion>) {
        if (isBundledAssetsLoaded || questions.isEmpty()) return
        bundledAssetQuestions = questions
        isBundledAssetsLoaded = true
        rebuildIndexes()
    }

    @Synchronized
    fun registerDynamicQuestions(questions: List<ExamQuestion>) {
        if (questions.isEmpty()) return
        dynamicQuestions = (dynamicQuestions + questions).distinctBy { it.id }
        rebuildIndexes()
    }

    private fun rebuildIndexes() {
        val assetGeneral = bundledAssetQuestions.filter { it.ministry == null }
        val assetMinistry = bundledAssetQuestions.filter { it.ministry != null }
        val dynamicGeneral = dynamicQuestions.filter { it.ministry == null }
        val dynamicMinistry = dynamicQuestions.filter { it.ministry != null }

        val updatedGeneral = (bundledGeneralQuestions + assetGeneral + dynamicGeneral).distinctBy { it.id }
        val updatedMinistry = (bundledMinistryQuestions + assetMinistry + dynamicMinistry).distinctBy { it.id }
        val updatedAll = (updatedGeneral + updatedMinistry).distinctBy { it.id }

        _generalQuestions = updatedGeneral
        _ministryQuestions = updatedMinistry
        _allQuestions = updatedAll
        _byIdMap = updatedAll.associateBy { it.id }
    }

    fun recentQuestionSnippets(categoryId: String, limit: Int = 45): List<String> {
        val healthSpecialty = HealthSpecialty.fromIdOrNull(categoryId)
        val ministry = CambodiaMinistry.fromIdOrNull(categoryId)
        val pool = when {
            healthSpecialty != null -> getByHealthSpecialty(healthSpecialty)
            ministry != null -> getByMinistry(ministry)
            categoryId == ExamCategory.CATEGORY_ALL -> generalQuestions
            else -> ExamCategory.fromIdOrNull(categoryId)?.let { getByCategory(it) } ?: generalQuestions
        }
        val dynamicFirst = pool.filter { it.id.startsWith("ai_") }.takeLast(limit)
        val remaining = (limit - dynamicFirst.size).coerceAtLeast(0)
        val bundledSample = if (remaining > 0) {
            pool.filterNot { it.id.startsWith("ai_") }.shuffled().take(remaining)
        } else {
            emptyList()
        }
        return (dynamicFirst + bundledSample).map { it.question.take(90) }
    }

    fun getQuestionById(id: String): ExamQuestion? = _byIdMap[id]

    fun getByCategory(category: ExamCategory): List<ExamQuestion> =
        _generalQuestions.filter { it.category == category }

    fun countByCategory(category: ExamCategory): Int =
        _generalQuestions.count { it.category == category }

    fun getByMinistry(ministry: CambodiaMinistry): List<ExamQuestion> =
        _ministryQuestions.filter { it.ministry == ministry }

    fun countByMinistry(ministry: CambodiaMinistry): Int =
        _ministryQuestions.count { it.ministry == ministry }

    fun getByHealthSpecialty(specialty: HealthSpecialty): List<ExamQuestion> =
        _ministryQuestions.filter { it.healthSpecialty == specialty }

    fun countByHealthSpecialty(specialty: HealthSpecialty): Int =
        _ministryQuestions.count { it.healthSpecialty == specialty }

    /**
     * Picks up to [count] items from [pool], prioritizing unseen questions ([id] not in [excludeIds])
     * before recycling previously seen questions so consecutive tests do not repeat questions.
     */
    private fun pickFreshFirst(
        pool: List<ExamQuestion>,
        count: Int,
        excludeIds: Set<String>
    ): List<ExamQuestion> {
        if (pool.isEmpty() || count <= 0) return emptyList()
        val target = count.coerceAtMost(pool.size)
        val unseen = pool.filter { it.id !in excludeIds }.shuffled()
        if (unseen.size >= target) {
            return unseen.take(target)
        }
        val seen = pool.filter { it.id in excludeIds }.shuffled()
        return (unseen + seen).take(target)
    }

    /**
     * Picks balanced questions across all 6 core subjects, prioritizing unseen questions first
     * in every subject so consecutive 50-question mock tests stay fresh and varied.
     */
    private fun pickBalancedCoreFreshFirst(
        requestedCount: Int,
        excludeIds: Set<String>
    ): List<ExamQuestion> {
        val target = requestedCount.coerceAtMost(generalQuestions.size)
        if (target <= 0) return emptyList()

        val perCategory = target / ExamCategory.entries.size
        val selected = mutableListOf<ExamQuestion>()
        val selectedIds = mutableSetOf<String>()

        ExamCategory.entries.forEach { cat ->
            val picked = pickFreshFirst(getByCategory(cat), perCategory, excludeIds)
            selected.addAll(picked)
            picked.forEach { selectedIds.add(it.id) }
        }

        val stillNeeded = (target - selected.size).coerceAtLeast(0)
        if (stillNeeded > 0) {
            val remainingPool = generalQuestions.filter { it.id !in selectedIds }
            selected.addAll(pickFreshFirst(remainingPool, stillNeeded, excludeIds))
        }
        return selected.shuffled()
    }

    fun selectQuestionsForExam(
        categoryId: String,
        requestedCount: Int,
        bookmarkedIds: Set<String> = emptySet(),
        wrongQuestionIds: Set<String> = emptySet(),
        excludeIds: Set<String> = emptySet()
    ): List<ExamQuestion> {
        // Health specialty exam (MoH): strictly return ONLY questions belonging to this medical specialty
        val healthSpecialty = HealthSpecialty.fromIdOrNull(categoryId)
        if (healthSpecialty != null) {
            return pickFreshFirst(
                pool = getByHealthSpecialty(healthSpecialty),
                count = requestedCount,
                excludeIds = excludeIds
            )
        }

        // Ministry-specific exam: strictly return ONLY questions belonging to this ministry
        // so ministry exams are never mixed with unrelated general subjects.
        val ministry = CambodiaMinistry.fromIdOrNull(categoryId)
        if (ministry != null) {
            return pickFreshFirst(
                pool = getByMinistry(ministry),
                count = requestedCount,
                excludeIds = excludeIds
            )
        }

        if (categoryId == ExamCategory.CATEGORY_ALL) {
            return if (requestedCount >= ExamCategory.entries.size) {
                pickBalancedCoreFreshFirst(requestedCount, excludeIds)
            } else {
                pickFreshFirst(generalQuestions, requestedCount, excludeIds)
            }
        }

        val pool = when (categoryId) {
            ExamCategory.CATEGORY_BOOKMARKS -> allQuestions.filter { it.id in bookmarkedIds }
            ExamCategory.CATEGORY_WRONG_REVIEW -> allQuestions.filter { it.id in wrongQuestionIds }
            else -> {
                val category = ExamCategory.fromIdOrNull(categoryId)
                if (category != null) getByCategory(category) else generalQuestions
            }
        }
        if (pool.isEmpty()) return emptyList()

        return pickFreshFirst(pool, requestedCount, excludeIds)
    }

    /**
     * Strictly returns ONLY questions whose IDs are NOT in [excludeIds] (never recycles old questions).
     * Used to detect when we need to auto-generate fresh AI questions so attempts #2, #3, ... never repeat.
     */
    fun selectUnseenQuestions(
        categoryId: String,
        requestedCount: Int,
        excludeIds: Set<String>
    ): List<ExamQuestion> {
        if (requestedCount <= 0) return emptyList()
        val healthSpecialty = HealthSpecialty.fromIdOrNull(categoryId)
        if (healthSpecialty != null) {
            return getByHealthSpecialty(healthSpecialty)
                .filter { it.id !in excludeIds }
                .shuffled()
                .take(requestedCount)
        }
        val ministry = CambodiaMinistry.fromIdOrNull(categoryId)
        if (ministry != null) {
            return getByMinistry(ministry)
                .filter { it.id !in excludeIds }
                .shuffled()
                .take(requestedCount)
        }

        if (categoryId == ExamCategory.CATEGORY_ALL) {
            val perCategory = (requestedCount / ExamCategory.entries.size).coerceAtLeast(1)
            val selected = mutableListOf<ExamQuestion>()
            val selectedIds = mutableSetOf<String>()
            ExamCategory.entries.forEach { cat ->
                val picked = getByCategory(cat)
                    .filter { it.id !in excludeIds }
                    .shuffled()
                    .take(perCategory)
                selected.addAll(picked)
                picked.forEach { selectedIds.add(it.id) }
            }
            val remainingNeeded = (requestedCount - selected.size).coerceAtLeast(0)
            if (remainingNeeded > 0) {
                val extra = generalQuestions
                    .filter { it.id !in excludeIds && it.id !in selectedIds }
                    .shuffled()
                    .take(remainingNeeded)
                selected.addAll(extra)
            }
            return selected.shuffled().take(requestedCount)
        }

        val category = ExamCategory.fromIdOrNull(categoryId)
        val pool = if (category != null) getByCategory(category) else generalQuestions
        return pool.filter { it.id !in excludeIds }.shuffled().take(requestedCount)
    }
}
