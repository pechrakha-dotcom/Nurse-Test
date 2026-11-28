package com.example.ui.screens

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.CambodiaMinistry
import com.example.data.model.ExamAttempt
import com.example.data.model.ExamCategory
import com.example.data.model.ExamMode
import com.example.data.model.SubjectProgressStat
import com.example.data.model.UiState
import com.example.data.model.UserProfile
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.ErrorNoticeCard
import com.example.ui.components.SectionHeaderRow
import com.example.ui.components.categoryAccentColor
import com.example.ui.components.formatDurationReadableKh
import com.example.ui.components.formatTimestampDate
import com.example.ui.components.toKhmerNumber
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.CorrectGreenContainer
import com.example.ui.theme.OnCorrectGreenContainer
import com.example.ui.theme.OnWrongRedContainer
import com.example.ui.theme.WrongRed
import com.example.ui.theme.WrongRedContainer
import kotlin.math.roundToInt

@Composable
fun HistoryScreen(
    userProfile: UserProfile?,
    fallbackDisplayName: String,
    userEmail: String?,
    isSignedIn: Boolean,
    attemptsState: UiState<List<ExamAttempt>>,
    subjectStats: List<SubjectProgressStat>,
    onDeleteAttempt: (String) -> Unit,
    onUpdateProfile: (String, String) -> Unit,
    onStartFirstExam: () -> Unit,
    onSignOut: () -> Unit,
    modifier: Modifier = Modifier
) {
    var pendingDeleteId by remember { mutableStateOf<String?>(null) }
    var showProfileDialog by remember { mutableStateOf(false) }

    val displayName = userProfile?.displayName?.takeIf { it.isNotBlank() }
        ?: fallbackDisplayName.ifBlank { "បេក្ខជនប្រឡងប្រជែង" }
    val targetPosition = userProfile?.targetPosition?.takeIf { it.isNotBlank() }
        ?: "មន្ត្រីកិច្ចព្រមព្រៀងការងារ"
    val targetMinistry = CambodiaMinistry.fromIdOrNull(userProfile?.targetMinistryId.orEmpty())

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
            // Candidate Profile & Account Card
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.primaryContainer
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Person,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier
                                        .padding(12.dp)
                                        .size(24.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = displayName,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "គោលដៅ៖ $targetPosition",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                if (targetMinistry != null) {
                                    Text(
                                        text = "ក្រសួងគោលដៅ៖ ${targetMinistry.nameKh}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                                if (!userEmail.isNullOrBlank()) {
                                    Text(
                                        text = userEmail,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            IconButton(
                                onClick = { showProfileDialog = true },
                                modifier = Modifier.testTag("edit_profile_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Edit,
                                    contentDescription = "កែសម្រួលព័ត៌មានបេក្ខជន"
                                )
                            }
                        }

                        if (isSignedIn) {
                            OutlinedButton(
                                onClick = onSignOut,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("sign_out_button")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.Logout,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("ចាកចេញពីគណនី Google")
                            }
                        } else {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "របៀបតេស្តកម្មវិធីផ្ទាល់ (មិនចាំបាច់ចូលគណនី • រក្សាទុកទិន្នន័យលើឧបករណ៍)",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                )
                            }
                        }
                    }
                }
            }

            when (attemptsState) {
                is UiState.Loading -> {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 32.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                }

                is UiState.Error -> {
                    item {
                        ErrorNoticeCard(message = attemptsState.message)
                    }
                }

                is UiState.Success -> {
                    val attempts = attemptsState.data
                    val total = attempts.size
                    val bestScore = attempts.maxOfOrNull { it.scorePercent } ?: 0
                    val avgScore = if (total > 0) attempts.map { it.scorePercent }.average().roundToInt() else 0
                    val passRate = if (total > 0) ((attempts.count { it.passed } * 100.0) / total).roundToInt() else 0

                    // Analytics Summary Row
                    item {
                        SectionHeaderRow(title = "ស្ថិតិលទ្ធផលសិក្សារបស់អ្នក")
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            AnalyticsBox(
                                label = "ពិន្ទុខ្ពស់បំផុត",
                                value = "${bestScore.toKhmerNumber()}%",
                                accent = CorrectGreen,
                                modifier = Modifier.weight(1f)
                            )
                            AnalyticsBox(
                                label = "មធ្យមភាគ",
                                value = "${avgScore.toKhmerNumber()}%",
                                accent = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.weight(1f)
                            )
                            AnalyticsBox(
                                label = "អត្រាជាប់",
                                value = "${passRate.toKhmerNumber()}%",
                                accent = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    // Subject Mastery Breakdown
                    if (attempts.isNotEmpty()) {
                        item {
                            Card(
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Text(
                                        text = "កម្រិតសមត្ថភាពតាមមុខវិជ្ជា",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                    subjectStats.forEach { stat ->
                                        val score = stat.averageScore ?: 0
                                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween
                                            ) {
                                                Text(
                                                    text = stat.category.shortTitleKh,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                                Text(
                                                    text = if (stat.averageScore != null) "${score.toKhmerNumber()}%" else "—",
                                                    style = MaterialTheme.typography.labelMedium,
                                                    fontWeight = FontWeight.Bold,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                            LinearProgressIndicator(
                                                progress = { (score / 100f).coerceIn(0f, 1f) },
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .height(6.dp)
                                                    .clip(RoundedCornerShape(3.dp)),
                                                color = categoryAccentColor(stat.category),
                                                trackColor = MaterialTheme.colorScheme.surfaceVariant
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Attempts History List
                    item {
                        SectionHeaderRow(title = "ប្រវត្តិប្រឡងសាកល្បង (${total.toKhmerNumber()})")
                    }

                    if (attempts.isEmpty()) {
                        item {
                            EmptyStateCard(
                                icon = Icons.Filled.History,
                                title = "មិនទាន់មានប្រវត្តិប្រឡងនៅឡើយទេ",
                                subtitle = "រាល់ពេលអ្នកបញ្ចប់ការប្រឡងសាកល្បង ឬហ្វឹកហាត់ ពិន្ទុ និងស្ថិតិនឹងត្រូវបានរក្សាទុកដោយស្វ័យប្រវត្តិនៅទីនេះ។",
                                actionLabel = "ចាប់ផ្តើមប្រឡងដំបូង",
                                onActionClick = onStartFirstExam
                            )
                        }
                    } else {
                        items(attempts, key = { it.id.ifBlank { "${it.createdAt?.seconds}_${it.scorePercent}" } }) { attempt ->
                            AttemptHistoryCard(
                                attempt = attempt,
                                onDeleteClick = {
                                    if (attempt.id.isNotBlank()) {
                                        pendingDeleteId = attempt.id
                                    }
                                }
                            )
                        }
                    }
                }
            }

            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                ) {
                    Text(
                        text = stringResource(id = R.string.created_by_credit),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = FontWeight.SemiBold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp, horizontal = 16.dp)
                            .testTag("history_creator_credit")
                    )
                }
            }
        }
    }

    if (pendingDeleteId != null) {
        AlertDialog(
            onDismissRequest = { pendingDeleteId = null },
            title = { Text("លុបកំណត់ត្រាប្រឡង?") },
            text = { Text("តើអ្នកពិតជាចង់លុបលទ្ធផលប្រឡងនេះចេញពីប្រវត្តិមែនទេ?") },
            confirmButton = {
                Button(
                    onClick = {
                        val idToDelete = pendingDeleteId
                        pendingDeleteId = null
                        if (idToDelete != null) onDeleteAttempt(idToDelete)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = WrongRed)
                ) {
                    Text("លុប")
                }
            },
            dismissButton = {
                TextButton(onClick = { pendingDeleteId = null }) {
                    Text("បោះបង់")
                }
            }
        )
    }

    if (showProfileDialog) {
        var nameInput by remember(displayName) { mutableStateOf(displayName) }
        var positionInput by remember(targetPosition) { mutableStateOf(targetPosition) }

        AlertDialog(
            onDismissRequest = { showProfileDialog = false },
            title = { Text("កែសម្រួលព័ត៌មានបេក្ខជន") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = nameInput,
                        onValueChange = { if (it.length <= 80) nameInput = it },
                        label = { Text("ឈ្មោះបេក្ខជន") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = positionInput,
                        onValueChange = { if (it.length <= 100) positionInput = it },
                        label = { Text("មុខតំណែងគោលដៅ (ឧ. មន្ត្រីកិច្ចព្រមព្រៀងការងារ)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onUpdateProfile(nameInput, positionInput)
                        showProfileDialog = false
                    }
                ) {
                    Text("រក្សាទុក")
                }
            },
            dismissButton = {
                TextButton(onClick = { showProfileDialog = false }) {
                    Text("បោះបង់")
                }
            }
        )
    }
}

@Composable
private fun AnalyticsBox(
    label: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = accent,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun AttemptHistoryCard(
    attempt: ExamAttempt,
    onDeleteClick: () -> Unit
) {
    val mode = ExamMode.fromId(attempt.mode)
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = if (attempt.passed) CorrectGreenContainer else WrongRedContainer,
                modifier = Modifier.size(56.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = "${attempt.scorePercent.toKhmerNumber()}%",
                        style = MaterialTheme.typography.titleSmall,
                        color = if (attempt.passed) OnCorrectGreenContainer else OnWrongRedContainer,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = ExamCategory.shortNameForId(attempt.categoryId),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "ត្រូវ ${attempt.correctCount.toKhmerNumber()}/${attempt.totalQuestions.toKhmerNumber()} • ${if (mode == ExamMode.TIMED_EXAM) "ប្រឡងកំណត់ម៉ោង" else "ហ្វឹកហាត់"} • ${formatDurationReadableKh(attempt.durationSeconds)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = formatTimestampDate(attempt.createdAt),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = onDeleteClick) {
                Icon(
                    imageVector = Icons.Filled.DeleteOutline,
                    contentDescription = "លុបកំណត់ត្រា",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
