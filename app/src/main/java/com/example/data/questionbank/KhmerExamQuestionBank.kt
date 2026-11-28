package com.example.data.questionbank

import com.example.data.model.CambodiaMinistry
import com.example.data.model.ExamCategory
import com.example.data.model.ExamQuestion
import com.example.data.model.HealthSpecialty
import java.util.concurrent.atomic.AtomicLong
import kotlin.random.Random

object KhmerExamQuestionBank {

    private fun String.khmerToEnglishDigits(): String {
        var found = false
        for (ch in this) {
            if (ch in '០'..'៩') {
                found = true
                break
            }
        }
        if (!found) return this
        val sb = StringBuilder(length)
        for (ch in this) {
            if (ch in '០'..'៩') {
                sb.append(('0'.code + (ch.code - '០'.code)).toChar())
            } else {
                sb.append(ch)
            }
        }
        return sb.toString()
    }

    private fun ExamQuestion.withEnglishDigits(): ExamQuestion = copy(
        question = question.khmerToEnglishDigits(),
        options = options.map { it.khmerToEnglishDigits() },
        explanation = explanation.khmerToEnglishDigits(),
        reference = reference.khmerToEnglishDigits()
    )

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
    }.map { it.withEnglishDigits() }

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
    }.map { it.withEnglishDigits() }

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
        bundledAssetQuestions = questions.map { it.withEnglishDigits() }
        isBundledAssetsLoaded = true
        rebuildIndexes()
    }

    @Synchronized
    fun registerDynamicQuestions(questions: List<ExamQuestion>) {
        if (questions.isEmpty()) return
        dynamicQuestions = (dynamicQuestions + questions.map { it.withEnglishDigits() }).distinctBy { it.id }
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

    private val selectionCounter = AtomicLong(0L)
    private val guillemetConceptRegex = Regex("«([^»]{4,})»")
    private val whitespaceRegex = Regex("\\s+")

    private fun nextRandom(): Random {
        val step = selectionCounter.incrementAndGet()
        val seed = System.nanoTime() xor (step * 0x61C8864680B583EBL) xor System.currentTimeMillis()
        return Random(seed)
    }

    /**
     * Extracts a normalized concept signature so variations/rephrasings of the same underlying
     * fact (e.g., same `«topic»` or same correct answer) are never clustered in the same test
     * or repeated immediately on consecutive tests.
     */
    fun conceptKeyOf(question: ExamQuestion): String {
        val quoted = guillemetConceptRegex.find(question.question)?.groupValues?.getOrNull(1)
        if (!quoted.isNullOrBlank()) {
            return "topic:" + normalizeForKey(quoted)
        }
        val correctOption = question.options.getOrNull(question.correctIndex).orEmpty()
        val normAnswer = normalizeForKey(correctOption)
        if (normAnswer.length >= 4) {
            return "ans:" + normAnswer.take(64)
        }
        return "q:" + normalizeForKey(question.question).take(48)
    }

    private fun stemPrefixOf(question: ExamQuestion): String =
        normalizeForKey(question.question).take(26)

    private fun normalizeForKey(text: String): String =
        text.lowercase().replace(whitespaceRegex, " ").trim()

    fun getQuestionById(id: String): ExamQuestion? = _byIdMap[id]

    fun getByCategory(category: ExamCategory): List<ExamQuestion> = when (category) {
        ExamCategory.CIVIL_SERVICE_LAW,
        ExamCategory.ADMINISTRATION,
        ExamCategory.DIGITAL_GOV -> _allQuestions.filter {
            it.category == category && it.healthSpecialty == null
        }
        else -> _generalQuestions.filter { it.category == category }
    }

    fun countByCategory(category: ExamCategory): Int = when (category) {
        ExamCategory.CIVIL_SERVICE_LAW,
        ExamCategory.ADMINISTRATION,
        ExamCategory.DIGITAL_GOV -> _allQuestions.count {
            it.category == category && it.healthSpecialty == null
        }
        else -> _generalQuestions.count { it.category == category }
    }

    fun getByMinistry(ministry: CambodiaMinistry): List<ExamQuestion> =
        _ministryQuestions.filter { it.ministry == ministry }

    fun countByMinistry(ministry: CambodiaMinistry): Int =
        _ministryQuestions.count { it.ministry == ministry }

    fun getByHealthSpecialty(specialty: HealthSpecialty): List<ExamQuestion> =
        _ministryQuestions.filter { it.healthSpecialty == specialty }

    fun countByHealthSpecialty(specialty: HealthSpecialty): Int =
        _ministryQuestions.count { it.healthSpecialty == specialty }

    /**
     * High-entropy diverse random selector across the entire [pool]:
     * 1. Uses a brand-new nanoTime-seeded [Random] on every call so every test is freshly randomized.
     * 2. Prioritizes unseen questions whose underlying concept has not been tested recently AND
     *    whose opening sentence frame is distinct within this test.
     * 3. Strictly avoids placing two questions with the same concept/correct answer inside the same test
     *    whenever enough distinct concepts exist.
     * 4. When a smaller pool completes a full cycle, recycles least-recently-seen questions first
     *    while avoiding [lastRoundIds] so consecutive tests never repeat the previous round.
     */
    private fun pickDiverseRandom(
        pool: List<ExamQuestion>,
        count: Int,
        seenIdsOrdered: Collection<String>,
        recentConceptKeys: Set<String> = emptySet(),
        lastRoundIds: Set<String> = emptySet(),
        rng: Random = nextRandom()
    ): List<ExamQuestion> {
        if (pool.isEmpty() || count <= 0) return emptyList()
        val target = count.coerceAtMost(pool.size)

        val seenSet = if (seenIdsOrdered is Set<String>) seenIdsOrdered else seenIdsOrdered.toHashSet()
        val chosen = ArrayList<ExamQuestion>(target)
        val chosenIds = HashSet<String>(target * 2)
        val chosenConcepts = HashSet<String>(target * 2)
        val chosenPrefixes = HashSet<String>(target * 2)

        fun tryAdd(q: ExamQuestion, requireDistinctConcept: Boolean, requireDistinctPrefix: Boolean): Boolean {
            if (chosen.size >= target) return false
            if (q.id in chosenIds) return false
            val concept = conceptKeyOf(q)
            if (requireDistinctConcept && concept in chosenConcepts) return false
            val prefix = stemPrefixOf(q)
            if (requireDistinctPrefix && prefix in chosenPrefixes) return false
            chosen.add(q)
            chosenIds.add(q.id)
            chosenConcepts.add(concept)
            chosenPrefixes.add(prefix)
            return true
        }

        val unseenShuffled = pool.filter { it.id !in seenSet }.shuffled(rng)

        // Pass 1: Brand-new ID + brand-new concept (not in recent tests) + distinct opening frame
        for (q in unseenShuffled) {
            if (chosen.size >= target) break
            if (conceptKeyOf(q) !in recentConceptKeys) {
                tryAdd(q, requireDistinctConcept = true, requireDistinctPrefix = true)
            }
        }

        // Pass 2: Brand-new ID + brand-new concept (not in recent tests), relax opening frame
        if (chosen.size < target) {
            for (q in unseenShuffled) {
                if (chosen.size >= target) break
                if (conceptKeyOf(q) !in recentConceptKeys) {
                    tryAdd(q, requireDistinctConcept = true, requireDistinctPrefix = false)
                }
            }
        }

        // Pass 3: Brand-new ID + distinct concept within this test (allow older concepts if needed)
        if (chosen.size < target) {
            for (q in unseenShuffled) {
                if (chosen.size >= target) break
                tryAdd(q, requireDistinctConcept = true, requireDistinctPrefix = false)
            }
        }

        // Pass 4: Any remaining unseen IDs
        if (chosen.size < target) {
            for (q in unseenShuffled) {
                if (chosen.size >= target) break
                tryAdd(q, requireDistinctConcept = false, requireDistinctPrefix = false)
            }
        }

        // Pass 5: Smooth LRU cycle when pool has been exhausted — oldest seen first, avoid lastRoundIds
        if (chosen.size < target) {
            val recencyRank = HashMap<String, Int>(seenIdsOrdered.size * 2)
            var idx = 0
            for (id in seenIdsOrdered) {
                recencyRank[id] = idx++
            }

            val seenNotLastRound = pool
                .filter { it.id !in chosenIds && it.id !in lastRoundIds }
                .sortedBy { recencyRank[it.id] ?: Int.MAX_VALUE }

            // Split into older half (least recently seen) and newer half, shuffling each half randomly
            val splitPoint = ((seenNotLastRound.size + 1) / 2).coerceAtLeast(target - chosen.size)
                .coerceAtMost(seenNotLastRound.size)
            val olderTier = seenNotLastRound.subList(0, splitPoint).shuffled(rng)
            val newerTier = if (splitPoint < seenNotLastRound.size) {
                seenNotLastRound.subList(splitPoint, seenNotLastRound.size).shuffled(rng)
            } else {
                emptyList()
            }

            for (tier in listOf(olderTier, newerTier)) {
                if (chosen.size >= target) break
                // Prefer distinct concept & not in recentConceptKeys first
                for (q in tier) {
                    if (chosen.size >= target) break
                    if (conceptKeyOf(q) !in recentConceptKeys) {
                        tryAdd(q, requireDistinctConcept = true, requireDistinctPrefix = false)
                    }
                }
                for (q in tier) {
                    if (chosen.size >= target) break
                    tryAdd(q, requireDistinctConcept = true, requireDistinctPrefix = false)
                }
                for (q in tier) {
                    if (chosen.size >= target) break
                    tryAdd(q, requireDistinctConcept = false, requireDistinctPrefix = false)
                }
            }

            // Absolute last resort (only if pool.size <= requestedCount): allow lastRoundIds shuffled
            if (chosen.size < target) {
                val lastRoundFallback = pool.filter { it.id !in chosenIds }.shuffled(rng)
                for (q in lastRoundFallback) {
                    if (chosen.size >= target) break
                    tryAdd(q, requireDistinctConcept = false, requireDistinctPrefix = false)
                }
            }
        }

        return chosen.shuffled(rng)
    }

    fun selectQuestionsForExam(
        categoryId: String,
        requestedCount: Int,
        bookmarkedIds: Set<String> = emptySet(),
        wrongQuestionIds: Set<String> = emptySet(),
        excludeIds: Collection<String> = emptySet(),
        recentConceptKeys: Set<String> = emptySet(),
        lastRoundIds: Set<String> = emptySet()
    ): List<ExamQuestion> {
        val rng = nextRandom()

        // Health specialty exam (MoH): strictly return ONLY questions belonging to this medical specialty
        val healthSpecialty = HealthSpecialty.fromIdOrNull(categoryId)
        if (healthSpecialty != null) {
            return pickDiverseRandom(
                pool = getByHealthSpecialty(healthSpecialty),
                count = requestedCount,
                seenIdsOrdered = excludeIds,
                recentConceptKeys = recentConceptKeys,
                lastRoundIds = lastRoundIds,
                rng = rng
            )
        }

        // Ministry-specific exam: strictly return ONLY questions belonging to this ministry
        val ministry = CambodiaMinistry.fromIdOrNull(categoryId)
        if (ministry != null) {
            return pickDiverseRandom(
                pool = getByMinistry(ministry),
                count = requestedCount,
                seenIdsOrdered = excludeIds,
                recentConceptKeys = recentConceptKeys,
                lastRoundIds = lastRoundIds,
                rng = rng
            )
        }

        // Mixed All-Questions exam: randomize across ALL 13,000+ questions in the entire bank
        if (categoryId == ExamCategory.CATEGORY_ALL) {
            return pickDiverseRandom(
                pool = allQuestions,
                count = requestedCount,
                seenIdsOrdered = excludeIds,
                recentConceptKeys = recentConceptKeys,
                lastRoundIds = lastRoundIds,
                rng = rng
            )
        }

        val pool = when (categoryId) {
            ExamCategory.CATEGORY_BOOKMARKS -> allQuestions.filter { it.id in bookmarkedIds }
            ExamCategory.CATEGORY_WRONG_REVIEW -> allQuestions.filter { it.id in wrongQuestionIds }
            else -> {
                val category = ExamCategory.fromIdOrNull(categoryId)
                if (category != null) getByCategory(category) else allQuestions
            }
        }
        if (pool.isEmpty()) return emptyList()

        return pickDiverseRandom(
            pool = pool,
            count = requestedCount,
            seenIdsOrdered = excludeIds,
            recentConceptKeys = recentConceptKeys,
            lastRoundIds = lastRoundIds,
            rng = rng
        )
    }

    /**
     * Strictly returns ONLY questions whose IDs are NOT in [excludeIds] (never recycles old questions).
     */
    fun selectUnseenQuestions(
        categoryId: String,
        requestedCount: Int,
        excludeIds: Set<String>
    ): List<ExamQuestion> {
        if (requestedCount <= 0) return emptyList()
        val rng = nextRandom()
        val pool = when {
            HealthSpecialty.fromIdOrNull(categoryId) != null ->
                getByHealthSpecialty(HealthSpecialty.fromIdOrNull(categoryId)!!)
            CambodiaMinistry.fromIdOrNull(categoryId) != null ->
                getByMinistry(CambodiaMinistry.fromIdOrNull(categoryId)!!)
            categoryId == ExamCategory.CATEGORY_ALL -> allQuestions
            else -> ExamCategory.fromIdOrNull(categoryId)?.let { getByCategory(it) } ?: allQuestions
        }
        return pool.filter { it.id !in excludeIds }.shuffled(rng).take(requestedCount)
    }
}
