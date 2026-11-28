package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.LibraryBooks
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.CambodiaMinistry
import com.example.data.model.ExamAttempt
import com.example.data.model.ExamCategory
import com.example.data.model.ExamConfig
import com.example.data.model.ExamMode
import com.example.data.model.MinistryProgressStat
import com.example.data.model.SubjectProgressStat
import com.example.data.model.UserProfile
import com.example.ui.components.SectionHeaderRow
import com.example.ui.components.categoryAccentColor
import com.example.ui.components.categoryIcon
import com.example.ui.components.ministryAccentColor
import com.example.ui.components.ministryIcon
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.KhmerGold
import com.example.ui.theme.KhmerGoldBright
import com.example.ui.theme.RoyalNavy
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    userProfile: UserProfile?,
    fallbackDisplayName: String,
    attempts: List<ExamAttempt>,
    bookmarksCount: Int,
    wrongQuestionsCount: Int,
    totalQuestionsCount: Int,
    subjectStats: List<SubjectProgressStat>,
    ministryStats: List<MinistryProgressStat>,
    onStartExam: (ExamConfig) -> Unit,
    onSelectMinistry: (CambodiaMinistry) -> Unit,
    onOpenMinistries: () -> Unit,
    onOpenExamHub: () -> Unit,
    onOpenHistory: () -> Unit,
    onOpenQuestionVault: () -> Unit,
    onOpenGeneralCultureVault: () -> Unit,
    writtenNursingCount: Int = 36,
    onOpenWrittenNursing: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    // 0 = តាមក្រសួង (default so questions are cleanly organized by Ministry), 1 = មុខវិជ្ជាស្នូល
    var selectedSectionIndex by rememberSaveable { mutableIntStateOf(0) }

    val displayName = userProfile?.displayName?.takeIf { it.isNotBlank() }
        ?: fallbackDisplayName.ifBlank { "បេក្ខជន" }
    val targetMinistryId = userProfile?.targetMinistryId.orEmpty()
    val targetMinistry = CambodiaMinistry.fromIdOrNull(targetMinistryId)
    val targetMinistryStat = ministryStats.firstOrNull { it.ministry.id == targetMinistryId }
    val targetPosition = userProfile?.targetPosition?.takeIf { it.isNotBlank() }
        ?: "មន្ត្រីកិច្ចព្រមព្រៀងការងារ"
    val subtitleLine = if (targetMinistry != null) {
        "គោលដៅ៖ $targetPosition • ${targetMinistry.shortNameKh}"
    } else {
        "គោលដៅ៖ $targetPosition"
    }

    val avgScore = if (attempts.isNotEmpty()) {
        attempts.map { it.scorePercent }.average().roundToInt()
    } else {
        0
    }
    val passedCount = attempts.count { it.passed }

    val orderedMinistries = if (targetMinistry != null) {
        ministryStats.sortedByDescending { it.ministry.id == targetMinistry.id }
    } else {
        ministryStats
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Brand & Greeting Row
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.5.dp, KhmerGold.copy(alpha = 0.7f)),
                        shadowElevation = 2.dp,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("home_app_logo")
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_app_logo),
                            contentDescription = stringResource(id = R.string.app_name),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "សួស្តី $displayName",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = subtitleLine,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .clickable(onClick = onOpenHistory)
                            .testTag("home_profile_avatar_button")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = displayName.firstOrNull()?.uppercaseChar()?.toString() ?: "ប",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Hero Card (Ministry-focused)
            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_hero_exam_banner),
                            contentDescription = null,
                            modifier = Modifier.matchParentSize(),
                            contentScale = ContentScale.Crop
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(
                                    Brush.linearGradient(
                                        colors = listOf(
                                            RoyalNavy.copy(alpha = 0.92f),
                                            RoyalNavy.copy(alpha = 0.74f)
                                        )
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = KhmerGoldBright.copy(alpha = 0.22f)
                                ) {
                                    Text(
                                        text = if (targetMinistry != null) {
                                            "ក្រសួងគោលដៅ • ${targetMinistry.acronym}"
                                        } else {
                                            "បែងចែកដាច់តាមផ្នែកក្រសួង"
                                        },
                                        style = MaterialTheme.typography.labelMedium,
                                        color = KhmerGoldBright,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                                Text(
                                    text = if (attempts.isEmpty()) "ត្រៀមខ្លួនចាប់ផ្តើម" else "មធ្យមភាគ $avgScore%",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = Color.White
                                )
                            }

                            Text(
                                text = if (targetMinistry != null) {
                                    targetMinistry.nameKh
                                } else {
                                    "វិញ្ញាសាត្រៀមប្រឡងតាមផ្នែកក្រសួងទាំង ២"
                                },
                                style = MaterialTheme.typography.titleLarge,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                HeroStatChip(
                                    label = "ធ្លាប់ប្រឡង",
                                    value = "${attempts.size} ដង",
                                    modifier = Modifier.weight(1f)
                                )
                                HeroStatChip(
                                    label = "ប្រឡងជាប់",
                                    value = "$passedCount ដង",
                                    modifier = Modifier.weight(1f)
                                )
                                HeroStatChip(
                                    label = "សំណួរសរុប",
                                    value = "$totalQuestionsCount សំណួរ",
                                    modifier = Modifier.weight(1f)
                                )
                            }

                            if (targetMinistry != null && targetMinistryStat != null) {
                                val roundSize = 10
                                Button(
                                    onClick = {
                                        onStartExam(
                                            ExamConfig(
                                                mode = ExamMode.TIMED_EXAM,
                                                categoryId = targetMinistry.id,
                                                questionCount = roundSize,
                                                timeLimitSeconds = roundSize * 60
                                            )
                                        )
                                    },
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = KhmerGoldBright,
                                        contentColor = RoyalNavy
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(50.dp)
                                        .testTag("start_full_mock_exam_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.PlayArrow,
                                        contentDescription = null,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "ធ្វើតេស្ត${targetMinistry.shortNameKh} ($roundSize សំណួរថ្មី)",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            } else {
                                Button(
                                    onClick = onOpenMinistries,
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = KhmerGoldBright,
                                        contentColor = RoyalNavy
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(50.dp)
                                        .testTag("start_full_mock_exam_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.AccountBalance,
                                        contentDescription = null,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "ជ្រើសរើសក្រសួងគោលដៅរបស់អ្នក",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }

                            Text(
                                text = stringResource(id = R.string.created_by_credit),
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White.copy(alpha = 0.8f),
                                textAlign = TextAlign.Center,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("home_hero_creator_credit")
                            )
                        }
                    }
                }
            }

            // 5,000 Q&A Bank Vault & Stockpiler Quick Access Card
            item {
                val vaultProgress = (totalQuestionsCount / 5000f).coerceIn(0f, 1f)
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    border = BorderStroke(1.dp, KhmerGold.copy(alpha = 0.55f)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable(onClick = onOpenQuestionVault)
                        .testTag("home_open_vault_card")
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = KhmerGold.copy(alpha = 0.16f)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.LibraryBooks,
                                    contentDescription = "ឃ្លាំងសំណួរ ៥,០០០",
                                    tint = KhmerGold,
                                    modifier = Modifier
                                        .padding(10.dp)
                                        .size(22.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "ឃ្លាំងសំណួរ-ចម្លើយ ($totalQuestionsCount / ៥,០០០)",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "បង្កើតសំណួរស្តុកទុករហូតដល់ ៥,០០០ សំណួរ • អានសំណួរ-ចម្លើយទាំងអស់",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = "បើកឃ្លាំងសំណួរ",
                                tint = KhmerGold,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        LinearProgressIndicator(
                            progress = { vaultProgress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp)),
                            color = KhmerGold,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    }
                }
            }

            // Clean Section Switcher: By Ministry vs Core Subjects (Never Mixed!)
            item {
                SingleChoiceSegmentedButtonRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("home_section_switcher")
                ) {
                    SegmentedButton(
                        selected = selectedSectionIndex == 0,
                        onClick = { selectedSectionIndex = 0 },
                        shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                        modifier = Modifier.testTag("home_tab_ministries")
                    ) {
                        Text(
                            text = "តាមផ្នែកក្រសួង (២)",
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    SegmentedButton(
                        selected = selectedSectionIndex == 1,
                        onClick = { selectedSectionIndex = 1 },
                        shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                        modifier = Modifier.testTag("home_tab_core_subjects")
                    ) {
                        Text(
                            text = "មុខវិជ្ជាស្នូលទូទៅ (៦)",
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            if (selectedSectionIndex == 0) {
                // SECTION 1: Pure Ministry-by-Ministry Directory (Not mixed with general subjects)
                item {
                    SectionHeaderRow(
                        title = "សំណួរតាមផ្នែកក្រសួង (២ ក្រសួង)",
                        actionLabel = "ស្វែងរកក្រសួង",
                        onActionClick = onOpenMinistries
                    )
                }

                items(orderedMinistries, key = { it.ministry.id }) { stat ->
                    HomeMinistrySectionCard(
                        stat = stat,
                        isTarget = stat.ministry.id == targetMinistryId,
                        onOpenDetail = { onSelectMinistry(stat.ministry) },
                        onPracticeClick = {
                            onStartExam(
                                ExamConfig(
                                    mode = ExamMode.PRACTICE,
                                    categoryId = stat.ministry.id,
                                    questionCount = 10,
                                    timeLimitSeconds = 0
                                )
                            )
                        },
                        onTimedExamClick = {
                            onStartExam(
                                ExamConfig(
                                    mode = ExamMode.TIMED_EXAM,
                                    categoryId = stat.ministry.id,
                                    questionCount = 10,
                                    timeLimitSeconds = 10 * 60
                                )
                            )
                        }
                    )
                }

                item {
                    val nursingAccent = Color(0xFF0E6F6C)
                    val nursingProgress = (writtenNursingCount / 500f).coerceIn(0f, 1f)
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.2.dp, nursingAccent.copy(alpha = 0.55f)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(20.dp))
                            .clickable(onClick = onOpenWrittenNursing)
                            .testTag("home_written_nursing_card")
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = nursingAccent.copy(alpha = 0.14f)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.EditNote,
                                        contentDescription = "គិលានុបដ្ឋាកមធ្យម សរសេរបកស្រាយ",
                                        tint = nursingAccent,
                                        modifier = Modifier
                                            .padding(11.dp)
                                            .size(24.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = nursingAccent.copy(alpha = 0.12f)
                                    ) {
                                        Text(
                                            text = "សំណួរ-ចម្លើយសរសេរបកស្រាយ • ៥០០ សំណួរ",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = nursingAccent,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(3.dp))
                                    Text(
                                        text = "ជំនាញគិលានុបដ្ឋាកមធ្យម ($writtenNursingCount / ៥០០)",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = "បើកសំណួរគិលានុបដ្ឋាកមធ្យម",
                                    tint = nursingAccent,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Text(
                                text = "អានចម្លើយគំរូក្បោះក្បាយ ចំណុចស្នូល ហ្វឹកហាត់សរសេរឱ្យ AI ដាក់ពិន្ទុ និងបង្កើតស្តុកទុកគ្រប់ ៥០០ សំណួរ។",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            LinearProgressIndicator(
                                progress = { nursingProgress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(3.dp)),
                                color = nursingAccent,
                                trackColor = nursingAccent.copy(alpha = 0.15f)
                            )
                        }
                    }
                }

                val generalCultureStat = subjectStats.firstOrNull { it.category == ExamCategory.GENERAL_KNOWLEDGE }
                if (generalCultureStat != null) {
                    item {
                        SectionHeaderRow(
                            title = "វប្បធម៌ទូទៅ និងសង្គម (${generalCultureStat.totalQuestionsInBank}/១,០០០)",
                            actionLabel = "ស្តុកទុក ១,០០០",
                            onActionClick = onOpenGeneralCultureVault
                        )
                    }
                    item {
                        SubjectExamCard(
                            stat = generalCultureStat,
                            onPracticeClick = {
                                onStartExam(
                                    ExamConfig(
                                        mode = ExamMode.PRACTICE,
                                        categoryId = ExamCategory.GENERAL_KNOWLEDGE.id,
                                        questionCount = 10,
                                        timeLimitSeconds = 0
                                    )
                                )
                            },
                            onTimedExamClick = {
                                onStartExam(
                                    ExamConfig(
                                        mode = ExamMode.TIMED_EXAM,
                                        categoryId = ExamCategory.GENERAL_KNOWLEDGE.id,
                                        questionCount = 10,
                                        timeLimitSeconds = 10 * 60
                                    )
                                )
                            }
                        )
                    }
                }
            } else {
                // SECTION 2: Core General Subjects (Strictly separated from Ministries)
                item {
                    SectionHeaderRow(
                        title = "ហ្វឹកហាត់រហ័ស (មុខវិជ្ជាស្នូល)",
                        actionLabel = "កំណត់តេស្ត",
                        onActionClick = onOpenExamHub
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        item {
                            QuickModeCard(
                                icon = Icons.Filled.Bolt,
                                title = "ហ្វឹកហាត់ ២០ សំណួរ",
                                subtitle = "បង្ហាញការពន្យល់ភ្លាមៗ",
                                tint = Color(0xFFB5801D),
                                testTagName = "quick_practice_10_card",
                                onClick = {
                                    onStartExam(
                                        ExamConfig(
                                            mode = ExamMode.PRACTICE,
                                            categoryId = ExamCategory.CATEGORY_ALL,
                                            questionCount = 20,
                                            timeLimitSeconds = 0
                                        )
                                    )
                                }
                            )
                        }
                        item {
                            QuickModeCard(
                                icon = Icons.Filled.Bookmark,
                                title = "តេស្តសំណួរចំណាំ",
                                subtitle = "$bookmarksCount សំណួរបានរក្សាទុក",
                                tint = Color(0xFF1D4E89),
                                testTagName = "quick_bookmarks_quiz_card",
                                onClick = {
                                    onStartExam(
                                        ExamConfig(
                                            mode = ExamMode.PRACTICE,
                                            categoryId = ExamCategory.CATEGORY_BOOKMARKS,
                                            questionCount = 20,
                                            timeLimitSeconds = 0
                                        )
                                    )
                                }
                            )
                        }
                        item {
                            QuickModeCard(
                                icon = Icons.Filled.Replay,
                                title = "រំលឹកចម្លើយធ្លាប់ខុស",
                                subtitle = "$wrongQuestionsCount សំណួរត្រូវពង្រឹង",
                                tint = Color(0xFF8F2D2D),
                                testTagName = "quick_wrong_review_card",
                                onClick = {
                                    onStartExam(
                                        ExamConfig(
                                            mode = ExamMode.PRACTICE,
                                            categoryId = ExamCategory.CATEGORY_WRONG_REVIEW,
                                            questionCount = 20,
                                            timeLimitSeconds = 0
                                        )
                                    )
                                }
                            )
                        }
                    }
                }

                item {
                    SectionHeaderRow(title = "វិញ្ញាសាមុខវិជ្ជាស្នូល (៦ មុខវិជ្ជា)")
                }

                items(subjectStats, key = { it.category.id }) { stat ->
                    SubjectExamCard(
                        stat = stat,
                        onPracticeClick = {
                            onStartExam(
                                ExamConfig(
                                    mode = ExamMode.PRACTICE,
                                    categoryId = stat.category.id,
                                    questionCount = 10,
                                    timeLimitSeconds = 0
                                )
                            )
                        },
                        onTimedExamClick = {
                            onStartExam(
                                ExamConfig(
                                    mode = ExamMode.TIMED_EXAM,
                                    categoryId = stat.category.id,
                                    questionCount = 10,
                                    timeLimitSeconds = 10 * 60
                                )
                            )
                        }
                    )
                }
            }

            item {
                Text(
                    text = stringResource(id = R.string.created_by_credit),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp, bottom = 12.dp)
                        .testTag("home_footer_creator_credit")
                )
            }
        }
    }
}

@Composable
private fun HeroStatChip(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = Color.White.copy(alpha = 0.13f)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleSmall,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = Color.White.copy(alpha = 0.8f)
            )
        }
    }
}

@Composable
private fun HomeMinistrySectionCard(
    stat: MinistryProgressStat,
    isTarget: Boolean,
    onOpenDetail: () -> Unit,
    onPracticeClick: () -> Unit,
    onTimedExamClick: () -> Unit
) {
    val ministry = stat.ministry
    val accent = ministryAccentColor(ministry)

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = if (isTarget) BorderStroke(1.5.dp, KhmerGold) else null,
        elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onOpenDetail)
            .testTag("home_ministry_card_${ministry.acronym.lowercase()}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = accent.copy(alpha = 0.14f)
                ) {
                    Icon(
                        imageVector = ministryIcon(ministry),
                        contentDescription = ministry.nameKh,
                        tint = accent,
                        modifier = Modifier
                            .padding(12.dp)
                            .size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = accent.copy(alpha = 0.12f)
                        ) {
                            Text(
                                text = ministry.acronym,
                                style = MaterialTheme.typography.labelSmall,
                                color = accent,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            )
                        }
                        if (isTarget) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = MaterialTheme.colorScheme.secondaryContainer
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Star,
                                        contentDescription = null,
                                        tint = KhmerGold,
                                        modifier = Modifier.size(11.dp)
                                    )
                                    Text(
                                        text = "គោលដៅ",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = ministry.nameKh,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "សំណួរឯកទេសសុទ្ធ ${stat.specializedQuestionsCount} សំណួរ • ធ្លាប់ធ្វើ ${stat.attemptsCount} ដង",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = if (stat.averageScore != null) "មធ្យមភាគ ${stat.averageScore}%" else "មើលលម្អិត",
                    style = MaterialTheme.typography.labelMedium,
                    color = if ((stat.averageScore ?: 0) >= 50) CorrectGreen else accent,
                    fontWeight = FontWeight.SemiBold
                )
            }

            LinearProgressIndicator(
                progress = { ((stat.averageScore ?: 0) / 100f).coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = accent,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilledTonalButton(
                    onClick = onPracticeClick,
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("home_ministry_practice_${ministry.acronym.lowercase()}")
                ) {
                    Text(
                        text = "ហ្វឹកហាត់ (១០)",
                        style = MaterialTheme.typography.labelLarge,
                        maxLines = 1
                    )
                }
                OutlinedButton(
                    onClick = onTimedExamClick,
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("home_ministry_timed_${ministry.acronym.lowercase()}")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Timer,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "កំណត់ម៉ោង",
                        style = MaterialTheme.typography.labelLarge,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
private fun QuickModeCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    tint: Color,
    testTagName: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(196.dp)
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag(testTagName),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = tint.copy(alpha = 0.14f)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = tint,
                    modifier = Modifier
                        .padding(8.dp)
                        .size(20.dp)
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun SubjectExamCard(
    stat: SubjectProgressStat,
    onPracticeClick: () -> Unit,
    onTimedExamClick: () -> Unit
) {
    val accent = categoryAccentColor(stat.category)
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("subject_card_${stat.category.id.lowercase()}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = accent.copy(alpha = 0.14f)
                ) {
                    Icon(
                        imageVector = categoryIcon(stat.category),
                        contentDescription = stat.category.titleKh,
                        tint = accent,
                        modifier = Modifier
                            .padding(12.dp)
                            .size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stat.category.titleKh,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = stat.category.subtitleKh,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${stat.totalQuestionsInBank} សំណួរ • ធ្លាប់ធ្វើ ${stat.attemptsCount} ដង",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = if (stat.averageScore != null) "មធ្យមភាគ ${stat.averageScore}%" else "មិនទាន់ធ្វើតេស្ត",
                    style = MaterialTheme.typography.labelMedium,
                    color = if ((stat.averageScore ?: 0) >= 50) CorrectGreen else MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.SemiBold
                )
            }

            LinearProgressIndicator(
                progress = { ((stat.averageScore ?: 0) / 100f).coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = accent,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                FilledTonalButton(
                    onClick = onPracticeClick,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("practice_${stat.category.id.lowercase()}_button")
                ) {
                    Text(
                        text = "ហ្វឹកហាត់រៀន",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
                OutlinedButton(
                    onClick = onTimedExamClick,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("timed_${stat.category.id.lowercase()}_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Timer,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "ប្រឡងកំណត់ម៉ោង",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}
