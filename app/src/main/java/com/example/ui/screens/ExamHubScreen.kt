package com.example.ui.screens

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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LibraryBooks
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.CambodiaMinistry
import com.example.data.model.ExamCategory
import com.example.data.model.ExamConfig
import com.example.data.model.ExamMode
import com.example.data.model.HealthSpecialty
import com.example.data.questionbank.KhmerExamQuestionBank
import com.example.ui.components.SectionHeaderRow

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun ExamHubScreen(
    targetMinistryId: String,
    totalQuestionsCount: Int,
    onStartExam: (ExamConfig) -> Unit,
    onOpenQuestionVault: () -> Unit,
    modifier: Modifier = Modifier
) {
    // 0 = តាមផ្នែកក្រសួង (default — strictly separated), 1 = មុខវិជ្ជាស្នូលទូទៅ
    var selectedTrackIndex by rememberSaveable { mutableIntStateOf(0) }
    var selectedModeId by rememberSaveable { mutableStateOf(ExamMode.TIMED_EXAM.id) }
    val initialMinistryId = CambodiaMinistry.fromIdOrNull(targetMinistryId)?.id ?: CambodiaMinistry.MCS.id
    var selectedMinistryCategoryId by rememberSaveable(initialMinistryId) {
        mutableStateOf(initialMinistryId)
    }
    var selectedHealthSpecialtyId by rememberSaveable { mutableStateOf<String?>(null) }
    var selectedCoreCategoryId by rememberSaveable { mutableStateOf(ExamCategory.CATEGORY_ALL) }
    var selectedQuestionCount by rememberSaveable { mutableIntStateOf(10) }

    val selectedCategoryId = if (selectedTrackIndex == 0) {
        if (selectedMinistryCategoryId == CambodiaMinistry.MOH.id && selectedHealthSpecialtyId != null) {
            selectedHealthSpecialtyId!!
        } else {
            selectedMinistryCategoryId
        }
    } else {
        selectedCoreCategoryId
    }

    val selectedMode = ExamMode.fromId(selectedModeId)
    val selectedHealthSpecialty = HealthSpecialty.fromIdOrNull(selectedCategoryId)
    val selectedMinistry = CambodiaMinistry.fromIdOrNull(selectedCategoryId)

    // Keep counts reactive whenever AI adds new questions to the bank
    val _reactiveBankCount = totalQuestionsCount
    val countOptions = listOf(10, 20, 30, 50)

    val effectiveCount = if (selectedQuestionCount in countOptions) {
        selectedQuestionCount
    } else {
        10
    }
    val estimatedMinutes = effectiveCount.coerceAtLeast(5)

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "បង្កើតវិញ្ញាសាប្រឡងសាកល្បង",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "ជ្រើសរើសតាមផ្នែកក្រសួង ឬមុខវិជ្ជាស្នូលដាច់ដោយឡែកពីគ្នា មិនលាយឡំ (ធនាគារសរុប $totalQuestionsCount សំណួរ)។",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // 5,000 Q&A Bank Vault Card
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable(onClick = onOpenQuestionVault)
                        .testTag("exam_hub_open_vault_card")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.primary
                        ) {
                            Icon(
                                imageVector = Icons.Filled.LibraryBooks,
                                contentDescription = "ឃ្លាំងសំណួរ ៥,០០០",
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier
                                    .padding(10.dp)
                                    .size(22.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "ឃ្លាំងសំណួរ-ចម្លើយស្រាប់ ($totalQuestionsCount សំណួរ)",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "មានស្រាប់ ១០០% ក្រៅអ៊ីនធឺណិត • អាន និងស្វែងរកសំណួរ-ចម្លើយទាំងអស់ដោយមិនបាច់ប្រើ API",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f),
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "បើកឃ្លាំងសំណួរ",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            // 1. Clean Track Selector: Ministry vs Core Subjects
            item {
                SectionHeaderRow(title = "១. ជ្រើសរើសផ្នែកវិញ្ញាសា")
                Spacer(modifier = Modifier.height(10.dp))
                SingleChoiceSegmentedButtonRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("exam_hub_track_switcher")
                ) {
                    SegmentedButton(
                        selected = selectedTrackIndex == 0,
                        onClick = {
                            selectedTrackIndex = 0
                            selectedQuestionCount = 10
                        },
                        shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                        modifier = Modifier.testTag("exam_hub_track_ministries")
                    ) {
                        Text(
                            text = "តាមផ្នែកក្រសួង (២)",
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    SegmentedButton(
                        selected = selectedTrackIndex == 1,
                        onClick = {
                            selectedTrackIndex = 1
                            selectedQuestionCount = if (selectedCoreCategoryId == ExamCategory.CATEGORY_ALL) 20 else 10
                        },
                        shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                        modifier = Modifier.testTag("exam_hub_track_core")
                    ) {
                        Text(
                            text = "មុខវិជ្ជាស្នូល (៦)",
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                if (selectedTrackIndex == 0) {
                    // Pure Ministry Selection ONLY
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        CambodiaMinistry.entries.forEach { ministry ->
                            val minCount = KhmerExamQuestionBank.countByMinistry(ministry)
                            FilterChip(
                                selected = selectedMinistryCategoryId == ministry.id,
                                onClick = {
                                    selectedMinistryCategoryId = ministry.id
                                    if (ministry != CambodiaMinistry.MOH) {
                                        selectedHealthSpecialtyId = null
                                    }
                                    selectedQuestionCount = 10
                                },
                                label = { Text("${ministry.shortNameKh} ($minCount)") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier.testTag("ministry_chip_${ministry.acronym.lowercase()}")
                            )
                        }
                    }

                    // Dedicated 6-Specialty sub-selector when Ministry of Health (MoH) is active
                    if (selectedMinistryCategoryId == CambodiaMinistry.MOH.id) {
                        Spacer(modifier = Modifier.height(12.dp))
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = "ជ្រើសរើសឯកទេសក្រសួងសុខាភិបាល (១,០០០ សំណួរ/ឯកទេស)",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    FilterChip(
                                        selected = selectedHealthSpecialtyId == null,
                                        onClick = { selectedHealthSpecialtyId = null },
                                        label = {
                                            Text("សុខាភិបាលទូទៅ (${KhmerExamQuestionBank.countByMinistry(CambodiaMinistry.MOH)})")
                                        },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                        ),
                                        modifier = Modifier.testTag("moh_sub_chip_general")
                                    )
                                    HealthSpecialty.entries.forEach { specialty ->
                                        val specCount = KhmerExamQuestionBank.countByHealthSpecialty(specialty)
                                        FilterChip(
                                            selected = selectedHealthSpecialtyId == specialty.id,
                                            onClick = { selectedHealthSpecialtyId = specialty.id },
                                            label = { Text("${specialty.shortNameKh} ($specCount/1000)") },
                                            colors = FilterChipDefaults.filterChipColors(
                                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                            ),
                                            modifier = Modifier.testTag("moh_sub_chip_${specialty.code.lowercase()}")
                                        )
                                    }
                                }
                            }
                        }
                    }
                } else {
                    // Pure Core Subjects Selection ONLY
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = selectedCoreCategoryId == ExamCategory.CATEGORY_ALL,
                            onClick = {
                                selectedCoreCategoryId = ExamCategory.CATEGORY_ALL
                                selectedQuestionCount = 20
                            },
                            label = { Text("ចម្រុះមុខវិជ្ជាស្នូល (${KhmerExamQuestionBank.generalQuestions.size})") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                            ),
                            modifier = Modifier.testTag("category_chip_all")
                        )
                        ExamCategory.entries.forEach { cat ->
                            val catCount = KhmerExamQuestionBank.countByCategory(cat)
                            FilterChip(
                                selected = selectedCoreCategoryId == cat.id,
                                onClick = {
                                    selectedCoreCategoryId = cat.id
                                    selectedQuestionCount = 10
                                },
                                label = { Text("${cat.shortTitleKh} ($catCount)") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier.testTag("category_chip_${cat.id.lowercase()}")
                            )
                        }
                    }
                }
            }

            // 2. Mode Selection
            item {
                SectionHeaderRow(title = "២. ជ្រើសរើសរបៀបតេស្ត")
                Spacer(modifier = Modifier.height(10.dp))
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    ModeSelectionCard(
                        icon = Icons.Filled.Timer,
                        title = "ប្រឡងដូចពិត (កំណត់ម៉ោង)",
                        description = "លាក់ចម្លើយរហូតដល់បញ្ជូនវិញ្ញាសា មាននាឡិការាប់ថយក្រោយ និងគណនាពិន្ទុជាប់/ធ្លាក់ (≥៥០%)។",
                        selected = selectedMode == ExamMode.TIMED_EXAM,
                        testTagName = "mode_timed_exam_card",
                        onClick = { selectedModeId = ExamMode.TIMED_EXAM.id }
                    )
                    ModeSelectionCard(
                        icon = Icons.AutoMirrored.Filled.MenuBook,
                        title = "ហ្វឹកហាត់រៀន (បង្ហាញការពន្យល់ភ្លាមៗ)",
                        description = "មិនកំណត់ម៉ោង ជ្រើសរើសចម្លើយភ្លាម ឃើញចម្លើយត្រឹមត្រូវ និងការបកស្រាយលម្អិតភ្លាម។",
                        selected = selectedMode == ExamMode.PRACTICE,
                        testTagName = "mode_practice_card",
                        onClick = { selectedModeId = ExamMode.PRACTICE.id }
                    )
                }
            }

            // 3. Question Count Selection
            item {
                SectionHeaderRow(title = "៣. ចំនួនសំណួរ (សុទ្ធក្នុងផ្នែកនេះ)")
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    countOptions.forEach { count ->
                        val isSelected = effectiveCount == count
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (isSelected) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.surface
                            },
                            border = BorderStroke(
                                width = 1.dp,
                                color = if (isSelected) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.outline
                                }
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .clickable { selectedQuestionCount = count }
                                .testTag("question_count_$count")
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "$count សំណួរ",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (isSelected) {
                                        MaterialTheme.colorScheme.onPrimary
                                    } else {
                                        MaterialTheme.colorScheme.onSurface
                                    },
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // Summary & Start CTA
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "សេចក្តីសង្ខេបវិញ្ញាសា",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = when {
                                selectedHealthSpecialty != null ->
                                    "• ឯកទេសសុខាភិបាល៖ ${selectedHealthSpecialty.nameKh} (សុទ្ធតាមឯកទេស • គោលដៅ ១,០០០)"
                                selectedMinistry != null ->
                                    "• ក្រសួង៖ ${selectedMinistry.nameKh} (សំណួរឯកទេសសុទ្ធ)"
                                else ->
                                    "• មុខវិជ្ជា៖ ${ExamCategory.displayNameForId(selectedCategoryId)}"
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = "• របៀបតេស្ត៖ ${selectedMode.labelKh}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = if (selectedMode == ExamMode.TIMED_EXAM) {
                                "• ចំនួន $effectiveCount សំណួរ • រយៈពេលកំណត់ $estimatedMinutes នាទី"
                            } else {
                                "• ចំនួន $effectiveCount សំណួរ • គ្មានការកំណត់ម៉ោង"
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = "• សំណួរថ្មីសុទ្ធ មិនចេញដដែលៗ • មានស្រាប់ ១០០% ក្រៅអ៊ីនធឺណិត មិនបាច់ប្រើ API",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.88f)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Button(
                            onClick = {
                                onStartExam(
                                    ExamConfig(
                                        mode = selectedMode,
                                        categoryId = selectedCategoryId,
                                        questionCount = effectiveCount,
                                        timeLimitSeconds = if (selectedMode == ExamMode.TIMED_EXAM) {
                                            estimatedMinutes * 60
                                        } else {
                                            0
                                        }
                                    )
                                )
                            },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
                                .testTag("start_custom_exam_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.PlayArrow,
                                contentDescription = null
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "ចាប់ផ្តើមតេស្តឥឡូវនេះ",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun ModeSelectionCard(
    icon: ImageVector,
    title: String,
    description: String,
    selected: Boolean,
    testTagName: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag(testTagName),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (selected) {
                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
            } else {
                MaterialTheme.colorScheme.surface
            }
        ),
        border = BorderStroke(
            width = if (selected) 2.dp else 1.dp,
            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = if (selected) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.surfaceVariant
                }
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = if (selected) {
                        MaterialTheme.colorScheme.onPrimary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                    modifier = Modifier
                        .padding(10.dp)
                        .size(22.dp)
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )
                    if (selected) {
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = "បានជ្រើសរើស",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
