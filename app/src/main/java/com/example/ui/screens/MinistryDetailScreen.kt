package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.WorkOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.CambodiaMinistry
import com.example.data.model.ExamAttempt
import com.example.data.model.ExamCategory
import com.example.data.model.ExamConfig
import com.example.data.model.ExamMode
import com.example.data.model.HealthSpecialty
import com.example.data.model.HealthSpecialtyProgressStat
import com.example.ui.components.SectionHeaderRow
import com.example.ui.components.formatTimestampDate
import com.example.ui.components.healthSpecialtyAccentColor
import com.example.ui.components.healthSpecialtyIcon
import com.example.ui.components.ministryAccentColor
import com.example.ui.components.ministryIcon
import com.example.ui.components.toKhmerNumber
import com.example.ui.theme.CorrectGreenContainer
import com.example.ui.theme.KhmerGold
import com.example.ui.theme.OnCorrectGreenContainer
import com.example.ui.theme.OnWrongRedContainer
import com.example.ui.theme.WrongRedContainer

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun MinistryDetailScreen(
    ministry: CambodiaMinistry,
    isTargetMinistry: Boolean,
    specializedQuestionsCount: Int,
    ministryAttempts: List<ExamAttempt>,
    healthSpecialtyStats: List<HealthSpecialtyProgressStat> = emptyList(),
    writtenNursingCount: Int = 36,
    onOpenWrittenNursing: () -> Unit = {},
    onSetAsTargetMinistry: () -> Unit,
    onStartExam: (ExamConfig) -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    val accent = ministryAccentColor(ministry)
    val specializedCount = specializedQuestionsCount

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("ministry_detail_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "ត្រឡប់ក្រោយ"
                        )
                    }
                },
                title = {
                    Text(
                        text = ministry.shortNameKh,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    IconButton(
                        onClick = onSetAsTargetMinistry,
                        modifier = Modifier.testTag("set_target_ministry_icon_button")
                    ) {
                        Icon(
                            imageVector = if (isTargetMinistry) Icons.Filled.Star else Icons.Filled.StarBorder,
                            contentDescription = "កំណត់ជាក្រសួងគោលដៅ",
                            tint = if (isTargetMinistry) KhmerGold else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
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
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Ministry Hero Overview Card
                item {
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = accent),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = Color.White.copy(alpha = 0.18f)
                                ) {
                                    Icon(
                                        imageVector = ministryIcon(ministry),
                                        contentDescription = ministry.nameKh,
                                        tint = Color.White,
                                        modifier = Modifier
                                            .padding(12.dp)
                                            .size(28.dp)
                                    )
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = ministry.acronym,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = Color.White.copy(alpha = 0.85f),
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = ministry.nameKh,
                                        style = MaterialTheme.typography.titleLarge,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }

                            Text(
                                text = ministry.missionKh,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.94f)
                            )

                            OutlinedButton(
                                onClick = onSetAsTargetMinistry,
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = Color.White
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("set_target_ministry_button")
                            ) {
                                Icon(
                                    imageVector = if (isTargetMinistry) Icons.Filled.Star else Icons.Filled.StarBorder,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (isTargetMinistry) {
                                        "បានកំណត់ជាក្រសួងគោលដៅរបស់អ្នក"
                                    } else {
                                        "កំណត់ជាក្រសួងគោលដៅរបស់ខ្ញុំ"
                                    },
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                // Associate Nurse (គិលានុបដ្ឋាកមធ្យម) 200 Written Essay Q&A Featured Card
                if (ministry == CambodiaMinistry.MOH) {
                    item {
                        val writtenAccent = Color(0xFF0E6F6C)
                        val writtenRatio = (writtenNursingCount / 200f).coerceIn(0f, 1f)
                        Card(
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.2.dp, writtenAccent.copy(alpha = 0.55f)),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(20.dp))
                                .clickable(onClick = onOpenWrittenNursing)
                                .testTag("moh_written_nursing_card")
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = writtenAccent.copy(alpha = 0.14f)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.EditNote,
                                            contentDescription = "គិលានុបដ្ឋាកមធ្យម សរសេរបកស្រាយ",
                                            tint = writtenAccent,
                                            modifier = Modifier
                                                .padding(10.dp)
                                                .size(24.dp)
                                        )
                                    }
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "សំណួរ-ចម្លើយសរសេរបកស្រាយ (200 សំណួរ)",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = writtenAccent,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = "ជំនាញគិលានុបដ្ឋាកមធ្យម (${writtenNursingCount.toKhmerNumber()} / 200)",
                                            style = MaterialTheme.typography.titleSmall,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                        contentDescription = "បើក",
                                        tint = writtenAccent,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                                Text(
                                    text = "មានស្រាប់គ្រប់ 200 សំណួរសរសេរបកស្រាយគិលានុបដ្ឋាកមធ្យម 6 ផ្នែក មានចម្លើយគំរូ ចំណុចស្នូល និងពិនិត្យពិន្ទុ (/10) ក្រៅអ៊ីនធឺណិត។",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                LinearProgressIndicator(
                                    progress = { writtenRatio },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(6.dp)
                                        .clip(RoundedCornerShape(3.dp)),
                                    color = writtenAccent,
                                    trackColor = writtenAccent.copy(alpha = 0.15f)
                                )
                            }
                        }
                    }
                }

                // Ministry of Health (MoH) 7 Specialized Tracks (1,000 questions/specialty)
                if (ministry == CambodiaMinistry.MOH && healthSpecialtyStats.isNotEmpty()) {
                    val totalMohSpecCount = healthSpecialtyStats.sumOf { it.questionsInBankCount }
                    val totalMohSpecGoal = healthSpecialtyStats.sumOf { it.specialty.targetQuestionsCount }
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            SectionHeaderRow(title = "ផ្នែកឯកទេសក្រសួងសុខាភិបាល (${healthSpecialtyStats.size.toKhmerNumber()} ឯកទេស)")
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = accent.copy(alpha = 0.12f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "រៀបចំដាច់ដោយឡែកតាមជំនាញនីមួយៗ មិនលាយឡំ — គោលដៅ 1,000 សំណួរ/ឯកទេស (សរុបបច្ចុប្បន្ន ${totalMohSpecCount.toKhmerNumber(withGrouping = true)} / ${totalMohSpecGoal.toKhmerNumber(withGrouping = true)} សំណួរ)។",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = accent,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                                )
                            }
                        }
                    }

                    items(
                        items = healthSpecialtyStats,
                        key = { it.specialty.id }
                    ) { stat ->
                        HealthSpecialtyTrackCard(
                            stat = stat,
                            onStartExam = onStartExam
                        )
                    }
                }

                // Exam Launch Actions Card
                item {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "វិញ្ញាសាឯកទេសសុទ្ធរបស់${ministry.shortNameKh}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "សំណួរឯកទេសសុទ្ធរបស់${ministry.shortNameKh} មានស្រាប់ ${specializedCount.toKhmerNumber(withGrouping = true)} សំណួរក្រៅអ៊ីនធឺណិត (មិនលាយឡំជាមួយក្រសួងផ្សេង និងមិនបាច់ប្រើ API ឡើយ)។ រាល់ពេលចូលឆ្លើយ កម្មវិធីនឹងជ្រើសតែសំណួរថ្មីមិនទាន់ធ្លាប់ឆ្លើយជាមុន។",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Button(
                                onClick = {
                                    onStartExam(
                                        ExamConfig(
                                            mode = ExamMode.TIMED_EXAM,
                                            categoryId = ministry.id,
                                            questionCount = 10,
                                            timeLimitSeconds = 10 * 60
                                        )
                                    )
                                },
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("start_full_ministry_exam_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.PlayArrow,
                                    contentDescription = null
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "ប្រឡងកំណត់ម៉ោងសំណួរថ្មី (10 សំណួរ • 10 នាទី)",
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                FilledTonalButton(
                                    onClick = {
                                        onStartExam(
                                            ExamConfig(
                                                mode = ExamMode.PRACTICE,
                                                categoryId = ministry.id,
                                                questionCount = 10,
                                                timeLimitSeconds = 0
                                            )
                                        )
                                    },
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("start_ministry_specialized_practice_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.MenuBook,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("ហ្វឹកហាត់ថ្មី (10)")
                                }
                                OutlinedButton(
                                    onClick = {
                                        onStartExam(
                                            ExamConfig(
                                                mode = ExamMode.TIMED_EXAM,
                                                categoryId = ministry.id,
                                                questionCount = 20,
                                                timeLimitSeconds = 20 * 60
                                            )
                                        )
                                    },
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("start_ministry_specialized_timed_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Timer,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("ប្រឡងវែង (20)")
                                }
                            }
                        }
                    }
                }

                // Contract Officer Roles Section
                item {
                    SectionHeaderRow(title = "មុខតំណែងមន្ត្រីកិច្ចព្រមព្រៀងការងារពេញនិយម")
                    Spacer(modifier = Modifier.height(10.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ministry.contractRolesKh.forEach { role ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.WorkOutline,
                                        contentDescription = null,
                                        tint = accent,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = role,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }

                // Study Guide / Key Topics Section
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "ប្រធានបទ និងច្បាប់គោលគួររំលឹក",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            ministry.examTopicsKh.forEach { topic ->
                                Row(
                                    verticalAlignment = Alignment.Top,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.CheckCircle,
                                        contentDescription = null,
                                        tint = accent,
                                        modifier = Modifier
                                            .padding(top = 3.dp)
                                            .size(16.dp)
                                    )
                                    Text(
                                        text = topic,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = accent.copy(alpha = 0.10f)
                            ) {
                                Text(
                                    text = "ឯកសារស្នូល៖ ${ministry.legalRefKh}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = accent,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                )
                            }
                        }
                    }
                }

                // Recent Attempts for this Ministry
                if (ministryAttempts.isNotEmpty()) {
                    item {
                        SectionHeaderRow(title = "ប្រវត្តិតេស្តរបស់អ្នកសម្រាប់ក្រសួងនេះ (${ministryAttempts.size.toKhmerNumber()})")
                        Spacer(modifier = Modifier.height(8.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            ministryAttempts.take(5).forEach { attempt ->
                                Card(
                                    shape = RoundedCornerShape(14.dp),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(12.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = "ត្រូវ ${attempt.correctCount.toKhmerNumber()}/${attempt.totalQuestions.toKhmerNumber()} សំណួរ • ${ExamCategory.shortNameForId(attempt.categoryId)}",
                                                style = MaterialTheme.typography.titleSmall,
                                                fontWeight = FontWeight.Bold,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Text(
                                                text = formatTimestampDate(attempt.createdAt),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        Surface(
                                            shape = RoundedCornerShape(10.dp),
                                            color = if (attempt.passed) CorrectGreenContainer else WrongRedContainer
                                        ) {
                                            Text(
                                                text = "${attempt.scorePercent.toKhmerNumber()}%",
                                                style = MaterialTheme.typography.labelLarge,
                                                color = if (attempt.passed) OnCorrectGreenContainer else OnWrongRedContainer,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}

@Composable
private fun HealthSpecialtyTrackCard(
    stat: HealthSpecialtyProgressStat,
    onStartExam: (ExamConfig) -> Unit
) {
    val specialty = stat.specialty
    val specAccent = healthSpecialtyAccentColor(specialty)
    val goal = specialty.targetQuestionsCount
    val ratio = (stat.questionsInBankCount.toFloat() / goal.toFloat()).coerceIn(0f, 1f)

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("moh_specialty_card_${specialty.code.lowercase()}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = specAccent.copy(alpha = 0.14f)
                ) {
                    Icon(
                        imageVector = healthSpecialtyIcon(specialty),
                        contentDescription = specialty.nameKh,
                        tint = specAccent,
                        modifier = Modifier
                            .padding(10.dp)
                            .size(24.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = specAccent.copy(alpha = 0.14f)
                        ) {
                            Text(
                                text = specialty.code,
                                style = MaterialTheme.typography.labelSmall,
                                color = specAccent,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                        if (stat.attemptsCount > 0 && stat.averageScore != null) {
                            Text(
                                text = "មធ្យម ${stat.averageScore.toKhmerNumber()}% (${stat.attemptsCount.toKhmerNumber()} ដង)",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = specialty.nameKh,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Text(
                text = specialty.descriptionKh,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "ឃ្លាំងសំណួរឯកទេស៖ ${stat.questionsInBankCount.toKhmerNumber(withGrouping = true)} / 1,000 សំណួរ",
                        style = MaterialTheme.typography.labelMedium,
                        color = specAccent,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${(ratio * 100f).toInt().toKhmerNumber()}%",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = FontWeight.Bold
                    )
                }
                LinearProgressIndicator(
                    progress = { ratio },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = specAccent,
                    trackColor = specAccent.copy(alpha = 0.15f)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                FilledTonalButton(
                    onClick = {
                        onStartExam(
                            ExamConfig(
                                mode = ExamMode.PRACTICE,
                                categoryId = specialty.id,
                                questionCount = 10,
                                timeLimitSeconds = 0
                            )
                        )
                    },
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("moh_spec_practice_${specialty.code.lowercase()}")
                ) {
                    Text(
                        text = "ហ្វឹកហាត់ (10)",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                }

                Button(
                    onClick = {
                        onStartExam(
                            ExamConfig(
                                mode = ExamMode.TIMED_EXAM,
                                categoryId = specialty.id,
                                questionCount = 10,
                                timeLimitSeconds = 10 * 60
                            )
                        )
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = specAccent),
                    contentPadding = PaddingValues(horizontal = 12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("moh_spec_timed_${specialty.code.lowercase()}")
                ) {
                    Text(
                        text = "ប្រឡង (10)",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
