package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.LibraryBooks
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.CambodiaMinistry
import com.example.data.model.ExamCategory
import com.example.data.model.ExamQuestion
import com.example.data.model.HealthSpecialty
import com.example.data.questionbank.DynamicQuestionStore
import com.example.ui.components.SectionHeaderRow
import com.example.ui.components.khmerOptionLetter
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.KhmerGold
import com.example.ui.theme.RoyalNavy
import com.example.ui.viewmodel.ExamPrepViewModel
import com.example.ui.viewmodel.VaultBuilderState

private const val FILTER_ALL_VAULT = "FILTER_ALL"

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun QuestionBankVaultScreen(
    allQuestions: List<ExamQuestion>,
    bookmarkedIds: Set<String>,
    vaultBuilderState: VaultBuilderState,
    initialScopeId: String? = null,
    onStartStockpile: (scopeId: String, targetAddCount: Int) -> Unit,
    onStopStockpile: () -> Unit,
    onToggleBookmark: (ExamQuestion) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    val resolvedInitialScope = initialScopeId ?: CambodiaMinistry.MCS.id
    var selectedBuildScope by rememberSaveable(resolvedInitialScope) {
        mutableStateOf(resolvedInitialScope)
    }
    var selectedFilterId by rememberSaveable(resolvedInitialScope) {
        mutableStateOf(
            if (resolvedInitialScope == ExamPrepViewModel.VAULT_SCOPE_ALL_MOH_SPECIALTIES) {
                CambodiaMinistry.MOH.id
            } else {
                resolvedInitialScope
            }
        )
    }
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var expandedQuestionId by rememberSaveable { mutableStateOf<String?>(null) }
    var visibleLimit by rememberSaveable { mutableIntStateOf(40) }

    val totalCount = allQuestions.size
    val selectedSpecialtyScope = HealthSpecialty.fromIdOrNull(selectedBuildScope)
    val isAllMohSpecialtiesScope = selectedBuildScope == ExamPrepViewModel.VAULT_SCOPE_ALL_MOH_SPECIALTIES
    val isGeneralCultureScope = selectedBuildScope == ExamCategory.GENERAL_KNOWLEDGE.id

    val scopedCurrentCount = when {
        selectedSpecialtyScope != null ->
            allQuestions.count { it.healthSpecialty == selectedSpecialtyScope }
        isAllMohSpecialtiesScope ->
            allQuestions.count { it.healthSpecialty != null }
        isGeneralCultureScope ->
            allQuestions.count { it.ministry == null && it.category == ExamCategory.GENERAL_KNOWLEDGE }
        else ->
            allQuestions.count { it.healthSpecialty == null }
    }
    val scopedGoalCount = when {
        selectedSpecialtyScope != null -> selectedSpecialtyScope.targetQuestionsCount
        isAllMohSpecialtiesScope -> HealthSpecialty.entries.sumOf { it.targetQuestionsCount }
        isGeneralCultureScope -> DynamicQuestionStore.GOAL_GENERAL_CULTURE
        else -> DynamicQuestionStore.GOAL_TOTAL_QUESTIONS
    }
    val remainingToGoal = (scopedGoalCount - scopedCurrentCount).coerceAtLeast(0)
    val isRunning = vaultBuilderState is VaultBuilderState.Running

    val mohSpecialtiesCount = HealthSpecialty.entries.size
    val mohSpecialtiesTotalGoal = HealthSpecialty.entries.sumOf { it.targetQuestionsCount }
    val heroTitleKh = when {
        selectedSpecialtyScope != null ->
            "គោលដៅឯកទេស៖ ${selectedSpecialtyScope.shortNameKh} (១,០០០)"
        isAllMohSpecialtiesScope ->
            "គោលដៅឯកទេសសុខាភិបាលទាំង $mohSpecialtiesCount ($mohSpecialtiesCount × ១,០០០)"
        isGeneralCultureScope ->
            "គោលដៅ៖ វប្បធម៌ទូទៅ ប្រវត្តិសាស្ត្រ និងសង្គម (១,០០០)"
        else ->
            "គោលដៅឃ្លាំងសំណួរ ៥,០០០"
    }
    val heroSubtitleKh = when {
        selectedSpecialtyScope != null ->
            "$scopedCurrentCount / ១,០០០ សំណួរ-ចម្លើយឯកទេស${selectedSpecialtyScope.shortNameKh}"
        isAllMohSpecialtiesScope ->
            "$scopedCurrentCount / $mohSpecialtiesTotalGoal សំណួរ-ចម្លើយឯកទេសសុខាភិបាលទាំង $mohSpecialtiesCount"
        isGeneralCultureScope ->
            "$scopedCurrentCount / ១,០០០ សំណួរវប្បធម៌ទូទៅ គោលនយោបាយ ប្រវត្តិសាស្ត្រ និងសង្គមថ្មីៗ"
        else ->
            "$scopedCurrentCount / ៥,០០០ សំណួរ-ចម្លើយត្រូវបានរក្សាទុកជាស្រេច (សរុបទាំងអស់ $totalCount)"
    }

    val filteredQuestions = remember(allQuestions, selectedFilterId, searchQuery) {
        val byCategory = when (selectedFilterId) {
            FILTER_ALL_VAULT -> allQuestions
            else -> {
                val spec = HealthSpecialty.fromIdOrNull(selectedFilterId)
                if (spec != null) {
                    allQuestions.filter { it.healthSpecialty == spec }
                } else {
                    val min = CambodiaMinistry.fromIdOrNull(selectedFilterId)
                    if (min != null) {
                        allQuestions.filter { it.ministry == min }
                    } else {
                        val cat = ExamCategory.fromIdOrNull(selectedFilterId)
                        if (cat != null) allQuestions.filter { it.ministry == null && it.category == cat } else allQuestions
                    }
                }
            }
        }
        val q = searchQuery.trim()
        if (q.isEmpty()) {
            byCategory
        } else {
            byCategory.filter { item ->
                item.question.contains(q, ignoreCase = true) ||
                    item.explanation.contains(q, ignoreCase = true) ||
                    item.reference.contains(q, ignoreCase = true) ||
                    item.options.any { it.contains(q, ignoreCase = true) }
            }
        }
    }

    val displayedQuestions = remember(filteredQuestions, visibleLimit) {
        filteredQuestions.take(visibleLimit)
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets.safeDrawing,
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "ឃ្លាំងសំណួរ-ចម្លើយ (សរុប $totalCount)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "$scopedCurrentCount / $scopedGoalCount សំណួរក្នុងផ្នែកគោលដៅ",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("vault_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "ត្រឡប់ក្រោយ"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // 1. 5,000-Question Vault Progress & Stockpiler Card
                item {
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = RoyalNavy),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.LibraryBooks,
                                        contentDescription = null,
                                        tint = KhmerGold,
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Text(
                                        text = heroTitleKh,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = KhmerGold.copy(alpha = 0.22f)
                                ) {
                                    Text(
                                        text = "${((scopedCurrentCount * 100f) / scopedGoalCount).toInt().coerceIn(0, 100)}%",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = KhmerGold,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }

                            Text(
                                text = heroSubtitleKh,
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )

                            LinearProgressIndicator(
                                progress = { (scopedCurrentCount.toFloat() / scopedGoalCount.toFloat()).coerceIn(0f, 1f) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(4.dp)),
                                color = KhmerGold,
                                trackColor = Color.White.copy(alpha = 0.2f)
                            )

                            Text(
                                text = "រាល់ជុំដែលបង្កើតរួច (១០ សំណួរ/ជុំ) ត្រូវបានរក្សាទុកអចិន្ត្រៃយ៍ក្នុងទូរស័ព្ទភ្លាមៗ ដើម្បីចូលតេស្តដោយមិនចាំបាច់រង់ចាំ។ អាចផ្អាក និងបន្តពេលណាក៏បាន!",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.85f)
                            )

                            // Live Stockpiler Status Banner
                            when (vaultBuilderState) {
                                is VaultBuilderState.Running -> {
                                    val batchRatio = if (vaultBuilderState.targetAdd > 0) {
                                        (vaultBuilderState.generatedThisRun.toFloat() / vaultBuilderState.targetAdd)
                                            .coerceIn(0f, 1f)
                                    } else {
                                        0f
                                    }
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = Color.White.copy(alpha = 0.12f),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(12.dp),
                                            verticalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Text(
                                                text = "កំពុងបង្កើតស្តុកទុក៖ ${vaultBuilderState.currentTrackKh} (+${vaultBuilderState.generatedThisRun} / +${vaultBuilderState.targetAdd})",
                                                style = MaterialTheme.typography.labelLarge,
                                                color = KhmerGold,
                                                fontWeight = FontWeight.Bold
                                            )
                                            LinearProgressIndicator(
                                                progress = { batchRatio },
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .height(6.dp)
                                                    .clip(RoundedCornerShape(3.dp)),
                                                color = CorrectGreen,
                                                trackColor = Color.White.copy(alpha = 0.2f)
                                            )
                                            Button(
                                                onClick = onStopStockpile,
                                                colors = ButtonDefaults.buttonColors(
                                                    containerColor = MaterialTheme.colorScheme.error,
                                                    contentColor = MaterialTheme.colorScheme.onError
                                                ),
                                                shape = RoundedCornerShape(12.dp),
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .height(48.dp)
                                                    .testTag("vault_stop_build_button")
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Filled.Stop,
                                                    contentDescription = null,
                                                    modifier = Modifier.size(18.dp)
                                                )
                                                Spacer(modifier = Modifier.width(6.dp))
                                                Text("ផ្អាកការបង្កើត (រក្សាទុកសំណួរដែលបានបង្កើតរួច)")
                                            }
                                        }
                                    }
                                }

                                is VaultBuilderState.Completed -> {
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = CorrectGreen.copy(alpha = 0.22f),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = "បង្កើតរួចរាល់ +${vaultBuilderState.generatedThisRun} សំណួរ! សរុបក្នុងឃ្លាំង៖ ${vaultBuilderState.totalInBank} សំណួរ។",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color.White,
                                            modifier = Modifier.padding(12.dp)
                                        )
                                    }
                                }

                                is VaultBuilderState.Paused -> {
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = Color.White.copy(alpha = 0.14f),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = "បានផ្អាក — រក្សាទុកបាន +${vaultBuilderState.generatedThisRun} សំណួរថ្មី (សរុប ${vaultBuilderState.totalInBank})។",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color.White,
                                            modifier = Modifier.padding(12.dp)
                                        )
                                    }
                                }

                                is VaultBuilderState.Error -> {
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = MaterialTheme.colorScheme.errorContainer,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = vaultBuilderState.message,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onErrorContainer,
                                            modifier = Modifier.padding(12.dp)
                                        )
                                    }
                                }

                                VaultBuilderState.Idle -> Unit
                            }
                        }
                    }
                }

                // 2. Stockpile Target & Batch Trigger Controls
                item {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = "បង្កើតសំណួរស្តុកទុកជាស្រេច",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "ឯកទេសក្រសួងសុខាភិបាល ($mohSpecialtiesCount ឯកទេស • ១,០០០ សំណួរ/ឯកទេស)៖",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )

                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                item {
                                    val mohSpecTotal = allQuestions.count { it.healthSpecialty != null }
                                    FilterChip(
                                        selected = selectedBuildScope == ExamPrepViewModel.VAULT_SCOPE_ALL_MOH_SPECIALTIES,
                                        onClick = {
                                            selectedBuildScope = ExamPrepViewModel.VAULT_SCOPE_ALL_MOH_SPECIALTIES
                                        },
                                        enabled = !isRunning,
                                        label = { Text("គ្រប់ឯកទេសសុខាភិបាល $mohSpecialtiesCount ($mohSpecTotal/$mohSpecialtiesTotalGoal)") },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                        ),
                                        modifier = Modifier.testTag("vault_scope_moh_all")
                                    )
                                }
                                items(HealthSpecialty.entries, key = { "scope_spec_${it.id}" }) { specialty ->
                                    val specCount = allQuestions.count { it.healthSpecialty == specialty }
                                    FilterChip(
                                        selected = selectedBuildScope == specialty.id,
                                        onClick = {
                                            selectedBuildScope = specialty.id
                                            selectedFilterId = specialty.id
                                        },
                                        enabled = !isRunning,
                                        label = { Text("${specialty.shortNameKh} ($specCount/1000)") },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                        ),
                                        modifier = Modifier.testTag("vault_scope_${specialty.code.lowercase()}")
                                    )
                                }
                            }

                            Text(
                                text = "ឬជ្រើសរើសតាមក្រសួងទាំង ២ និងមុខវិជ្ជាស្នូលទាំង ៦៖",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                item {
                                    FilterChip(
                                        selected = selectedBuildScope == ExamPrepViewModel.VAULT_SCOPE_BALANCED_5000,
                                        onClick = {
                                            selectedBuildScope = ExamPrepViewModel.VAULT_SCOPE_BALANCED_5000
                                        },
                                        enabled = !isRunning,
                                        label = { Text("គ្រប់ក្រសួង ២ + មុខវិជ្ជា ៦") },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                        ),
                                        modifier = Modifier.testTag("vault_scope_balanced")
                                    )
                                }
                                items(CambodiaMinistry.entries, key = { it.id }) { ministry ->
                                    val count = allQuestions.count { it.ministry == ministry }
                                    FilterChip(
                                        selected = selectedBuildScope == ministry.id,
                                        onClick = { selectedBuildScope = ministry.id },
                                        enabled = !isRunning,
                                        label = { Text("${ministry.shortNameKh} ($count)") },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                        ),
                                        modifier = Modifier.testTag("vault_scope_${ministry.acronym.lowercase()}")
                                    )
                                }
                                items(ExamCategory.entries, key = { it.id }) { cat ->
                                    val count = allQuestions.count { it.ministry == null && it.category == cat }
                                    val chipLabel = if (cat == ExamCategory.GENERAL_KNOWLEDGE) {
                                        "${cat.shortTitleKh} ($count/1000)"
                                    } else {
                                        "${cat.shortTitleKh} ($count)"
                                    }
                                    FilterChip(
                                        selected = selectedBuildScope == cat.id,
                                        onClick = {
                                            selectedBuildScope = cat.id
                                            selectedFilterId = cat.id
                                        },
                                        enabled = !isRunning,
                                        label = { Text(chipLabel) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                        ),
                                        modifier = Modifier.testTag("vault_scope_${cat.id.lowercase()}")
                                    )
                                }
                            }

                            val quickBatchSizes = when {
                                selectedSpecialtyScope != null || isGeneralCultureScope -> listOf(50, 100, 250)
                                isAllMohSpecialtiesScope -> listOf(100, 300, 600)
                                else -> listOf(50, 200, 500)
                            }
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                quickBatchSizes.forEach { batchSize ->
                                    FilledTonalButton(
                                        onClick = { onStartStockpile(selectedBuildScope, batchSize) },
                                        enabled = !isRunning && remainingToGoal > 0,
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier
                                            .height(48.dp)
                                            .testTag("vault_add_${batchSize}_button")
                                    ) {
                                        Text("+$batchSize សំណួរ", fontWeight = FontWeight.Bold)
                                    }
                                }
                            }

                            val fillButtonLabel = when {
                                remainingToGoal <= 0 && selectedSpecialtyScope != null ->
                                    "ឯកទេស${selectedSpecialtyScope.shortNameKh} គ្រប់ ១,០០០ សំណួរហើយ"
                                remainingToGoal <= 0 && isAllMohSpecialtiesScope ->
                                    "ឯកទេសសុខាភិបាលទាំង $mohSpecialtiesCount គ្រប់ $mohSpecialtiesTotalGoal សំណួរហើយ"
                                remainingToGoal <= 0 && isGeneralCultureScope ->
                                    "វប្បធម៌ទូទៅ និងសង្គម គ្រប់ ១,០០០ សំណួរហើយ"
                                remainingToGoal <= 0 ->
                                    "គ្រប់ ៥,០០០ សំណួររួចរាល់"
                                selectedSpecialtyScope != null ->
                                    "បង្កើតស្តុកទុក ${selectedSpecialtyScope.shortNameKh} ដល់ ១,០០០ (ខ្វះ $remainingToGoal)"
                                isAllMohSpecialtiesScope ->
                                    "បង្កើតឯកទេសសុខាភិបាល $mohSpecialtiesCount ដល់ $mohSpecialtiesTotalGoal (ខ្វះ $remainingToGoal)"
                                isGeneralCultureScope ->
                                    "បង្កើតស្តុកទុកវប្បធម៌ទូទៅ ដល់ ១,០០០ (ខ្វះ $remainingToGoal)"
                                else ->
                                    "បង្កើតស្តុកទុកបន្តរហូតដល់ ៥,០០០ (នៅខ្វះ $remainingToGoal)"
                            }

                            Button(
                                onClick = {
                                    onStartStockpile(
                                        selectedBuildScope,
                                        remainingToGoal.coerceAtLeast(10)
                                    )
                                },
                                enabled = !isRunning && remainingToGoal > 0,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("vault_fill_to_goal_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.PlayArrow,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = fillButtonLabel,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }

                // 3. Search & Filter All Stored Q&As
                item {
                    SectionHeaderRow(
                        title = "អានសំណួរ-ចម្លើយក្នុងឃ្លាំង (${filteredQuestions.size})"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = {
                            searchQuery = it
                            visibleLimit = 40
                        },
                        placeholder = { Text("ស្វែងរកសំណួរ ចម្លើយ ឬមាត្រាច្បាប់...") },
                        leadingIcon = {
                            Icon(imageVector = Icons.Filled.Search, contentDescription = "ស្វែងរក")
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { searchQuery = "" }) {
                                    Icon(imageVector = Icons.Filled.Clear, contentDescription = "សម្អាត")
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("vault_search_input")
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = selectedFilterId == FILTER_ALL_VAULT,
                                onClick = {
                                    selectedFilterId = FILTER_ALL_VAULT
                                    visibleLimit = 40
                                },
                                label = { Text("ទាំងអស់ ($totalCount)") }
                            )
                        }
                        items(HealthSpecialty.entries, key = { "filter_spec_${it.id}" }) { specialty ->
                            val count = allQuestions.count { it.healthSpecialty == specialty }
                            FilterChip(
                                selected = selectedFilterId == specialty.id,
                                onClick = {
                                    selectedFilterId = specialty.id
                                    visibleLimit = 40
                                },
                                label = { Text("សុខាភិបាល•${specialty.shortNameKh} ($count)") }
                            )
                        }
                        items(CambodiaMinistry.entries, key = { "filter_${it.id}" }) { ministry ->
                            val count = allQuestions.count { it.ministry == ministry }
                            FilterChip(
                                selected = selectedFilterId == ministry.id,
                                onClick = {
                                    selectedFilterId = ministry.id
                                    visibleLimit = 40
                                },
                                label = { Text("${ministry.shortNameKh} ($count)") }
                            )
                        }
                        items(ExamCategory.entries, key = { "filter_${it.id}" }) { cat ->
                            val count = allQuestions.count { it.ministry == null && it.category == cat }
                            FilterChip(
                                selected = selectedFilterId == cat.id,
                                onClick = {
                                    selectedFilterId = cat.id
                                    visibleLimit = 40
                                },
                                label = { Text("${cat.shortTitleKh} ($count)") }
                            )
                        }
                    }
                }

                // 4. Q&A Study Cards
                itemsIndexed(
                    items = displayedQuestions,
                    key = { _, item -> item.id }
                ) { index, question ->
                    val isExpanded = expandedQuestionId == question.id
                    val isBookmarked = question.id in bookmarkedIds
                    VaultQaCard(
                        number = index + 1,
                        question = question,
                        expanded = isExpanded,
                        bookmarked = isBookmarked,
                        onToggleExpand = {
                            expandedQuestionId = if (isExpanded) null else question.id
                        },
                        onToggleBookmark = { onToggleBookmark(question) }
                    )
                }

                if (filteredQuestions.size > displayedQuestions.size) {
                    item {
                        OutlinedButton(
                            onClick = { visibleLimit += 50 },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("vault_load_more_button")
                        ) {
                            Text(
                                text = "បង្ហាញបន្ថែម ៥០ សំណួរទៀត (${displayedQuestions.size} / ${filteredQuestions.size})",
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}

@Composable
private fun VaultQaCard(
    number: Int,
    question: ExamQuestion,
    expanded: Boolean,
    bookmarked: Boolean,
    onToggleExpand: () -> Unit,
    onToggleBookmark: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = if (expanded) BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)) else null,
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onToggleExpand)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                ) {
                    Text(
                        text = "#$number • ${question.effectiveShortLabelKh}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onToggleBookmark,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Icon(
                            imageVector = if (bookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                            contentDescription = if (bookmarked) "ដកចំណាំ" else "ចំណាំសំណួរ",
                            tint = if (bookmarked) KhmerGold else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Icon(
                        imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                        contentDescription = if (expanded) "បង្រួម" else "មើលចម្លើយ",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Text(
                text = question.question,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.SemiBold
            )

            AnimatedVisibility(visible = expanded) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.padding(top = 4.dp)
                ) {
                    question.options.forEachIndexed { idx, opt ->
                        val isCorrect = idx == question.correctIndex
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (isCorrect) {
                                CorrectGreen.copy(alpha = 0.14f)
                            } else {
                                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                            },
                            border = if (isCorrect) BorderStroke(1.dp, CorrectGreen) else null,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${khmerOptionLetter(idx)}. ",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (isCorrect) CorrectGreen else MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = opt,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    fontWeight = if (isCorrect) FontWeight.Bold else FontWeight.Normal,
                                    modifier = Modifier.weight(1f)
                                )
                                if (isCorrect) {
                                    Icon(
                                        imageVector = Icons.Filled.CheckCircle,
                                        contentDescription = "ចម្លើយត្រឹមត្រូវ",
                                        tint = CorrectGreen,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }

                    if (question.explanation.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = "ការពន្យល់៖ ${question.explanation}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                if (question.reference.isNotBlank()) {
                                    Text(
                                        text = "យោង៖ ${question.reference}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
