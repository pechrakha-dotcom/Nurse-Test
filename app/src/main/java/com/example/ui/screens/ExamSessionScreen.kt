package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.FastForward
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.ActiveExamSession
import com.example.data.model.ExamMode
import com.example.data.model.ExamQuestion
import com.example.ui.components.categoryAccentColor
import com.example.ui.components.formatTimerMmSs
import com.example.ui.components.khmerOptionLetter
import com.example.ui.components.ministryAccentColor
import com.example.ui.components.toKhmerNumber
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.CorrectGreenContainer
import com.example.ui.theme.KhmerGold
import com.example.ui.theme.OnCorrectGreenContainer
import com.example.ui.theme.OnWrongRedContainer
import com.example.ui.theme.WarningAmber
import com.example.ui.theme.WarningAmberContainer
import com.example.ui.theme.WrongRed
import com.example.ui.theme.WrongRedContainer

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExamSessionScreen(
    session: ActiveExamSession,
    bookmarkedIds: Set<String>,
    isSubmitting: Boolean,
    autoAdvanceEnabled: Boolean,
    onToggleAutoAdvance: () -> Unit,
    onSelectAnswer: (String, Int) -> Unit,
    onGoToQuestion: (Int) -> Unit,
    onPreviousQuestion: (Int) -> Unit,
    onNextQuestion: (Int) -> Unit,
    onToggleBookmark: (ExamQuestion) -> Unit,
    onSubmitExam: () -> Unit,
    onExitExam: () -> Unit
) {
    var showExitDialog by remember { mutableStateOf(false) }
    var showSubmitDialog by remember { mutableStateOf(false) }

    BackHandler {
        showExitDialog = true
    }

    val currentIndex = session.currentIndex
    val question = session.questions.getOrNull(currentIndex) ?: return
    val selectedOption = session.selectedAnswers[question.id]
    val isPractice = session.config.mode == ExamMode.PRACTICE
    val revealAnswer = isPractice && selectedOption != null
    val isBookmarked = question.id in bookmarkedIds
    val answeredCount = session.selectedAnswers.size
    val totalCount = session.questions.size

    val pillListState = rememberLazyListState()
    val bodyScrollState = rememberScrollState()
    LaunchedEffect(currentIndex) {
        bodyScrollState.scrollTo(0)
        pillListState.animateScrollToItem((currentIndex - 2).coerceAtLeast(0))
    }

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                navigationIcon = {
                    IconButton(
                        onClick = { showExitDialog = true },
                        modifier = Modifier.testTag("exam_close_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = "ចាកចេញពីការប្រឡង"
                        )
                    }
                },
                title = {
                    Column {
                        Text(
                            text = "សំណួរទី ${(session.currentIndex + 1).toKhmerNumber()} / ${totalCount.toKhmerNumber()}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "បានឆ្លើយ ${answeredCount.toKhmerNumber()} / ${totalCount.toKhmerNumber()}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                actions = {
                    if (session.config.mode == ExamMode.TIMED_EXAM) {
                        val isLowTime = session.remainingSeconds <= 60
                        val isWarnTime = session.remainingSeconds in 61..180
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = when {
                                isLowTime -> WrongRedContainer
                                isWarnTime -> WarningAmberContainer
                                else -> MaterialTheme.colorScheme.primaryContainer
                            },
                            modifier = Modifier.padding(end = 4.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Timer,
                                    contentDescription = "ម៉ោងនៅសល់",
                                    tint = when {
                                        isLowTime -> WrongRed
                                        isWarnTime -> WarningAmber
                                        else -> MaterialTheme.colorScheme.onPrimaryContainer
                                    },
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = formatTimerMmSs(session.remainingSeconds),
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = when {
                                        isLowTime -> WrongRed
                                        isWarnTime -> WarningAmber
                                        else -> MaterialTheme.colorScheme.onPrimaryContainer
                                    }
                                )
                            }
                        }
                    }
                    IconButton(
                        onClick = { onToggleBookmark(question) },
                        modifier = Modifier.testTag("bookmark_question_button")
                    ) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                            contentDescription = if (isBookmarked) "ដកចំណាំ" else "ចំណាំសំណួរ",
                            tint = if (isBookmarked) KhmerGold else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            )
        },
        bottomBar = {
            Surface(
                tonalElevation = 3.dp,
                shadowElevation = 6.dp,
                color = MaterialTheme.colorScheme.surface
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = { onPreviousQuestion(currentIndex) },
                        enabled = currentIndex > 0,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .height(50.dp)
                            .testTag("exam_previous_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "សំណួរមុន",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("មុន")
                    }

                    if (currentIndex < session.questions.lastIndex) {
                        Button(
                            onClick = { onNextQuestion(currentIndex) },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("exam_next_button")
                        ) {
                            Text(
                                text = "សំណួរបន្ទាប់",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    } else {
                        Button(
                            onClick = { showSubmitDialog = true },
                            enabled = !isSubmitting,
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = CorrectGreen,
                                contentColor = Color.White
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("exam_submit_button")
                        ) {
                            if (isSubmitting) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(20.dp),
                                    color = Color.White,
                                    strokeWidth = 2.dp
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Filled.DoneAll,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "បញ្ជូនចម្លើយ",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    if (session.currentIndex < session.questions.lastIndex) {
                        TextButton(
                            onClick = { showSubmitDialog = true },
                            enabled = !isSubmitting,
                            modifier = Modifier
                                .height(50.dp)
                                .testTag("exam_finish_early_button")
                        ) {
                            Text(
                                text = "បញ្ជូន",
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp)
            ) {
                LinearProgressIndicator(
                    progress = { (session.currentIndex + 1).toFloat() / totalCount.coerceAtLeast(1) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp),
                    color = MaterialTheme.colorScheme.secondary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )

                // Horizontal Question Number Strip
                LazyRow(
                    state = pillListState,
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    itemsIndexed(session.questions, key = { _, q -> q.id }) { idx, q ->
                        val isCurrent = idx == session.currentIndex
                        val ans = session.selectedAnswers[q.id]
                        val bgColor = when {
                            isCurrent -> MaterialTheme.colorScheme.primary
                            isPractice && ans != null && ans == q.correctIndex -> CorrectGreenContainer
                            isPractice && ans != null && ans != q.correctIndex -> WrongRedContainer
                            ans != null -> MaterialTheme.colorScheme.secondaryContainer
                            else -> MaterialTheme.colorScheme.surfaceVariant
                        }
                        val textColor = when {
                            isCurrent -> MaterialTheme.colorScheme.onPrimary
                            isPractice && ans != null && ans == q.correctIndex -> OnCorrectGreenContainer
                            isPractice && ans != null && ans != q.correctIndex -> OnWrongRedContainer
                            ans != null -> MaterialTheme.colorScheme.onSecondaryContainer
                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                        }
                        Surface(
                            shape = CircleShape,
                            color = bgColor,
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .clickable { onGoToQuestion(idx) }
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = (idx + 1).toKhmerNumber(),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = textColor,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                // Scrollable Question & Choices Body
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(bodyScrollState)
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Subject + Difficulty Tag Row + Auto-Advance Toggle
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            val accent = question.ministry?.let { ministryAccentColor(it) }
                                ?: categoryAccentColor(question.category)
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = accent.copy(alpha = 0.14f)
                            ) {
                                Text(
                                    text = question.effectiveShortLabelKh,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = accent,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant
                            ) {
                                Text(
                                    text = question.difficulty.labelKh,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                        FilterChip(
                            selected = autoAdvanceEnabled,
                            onClick = onToggleAutoAdvance,
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Filled.FastForward,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            label = {
                                Text(
                                    text = "ទៅអូតូ",
                                    style = MaterialTheme.typography.labelSmall
                                )
                            },
                            modifier = Modifier.testTag("toggle_auto_advance_chip")
                        )
                    }

                    // Question Card
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = question.question,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(18.dp)
                        )
                    }

                    // 4 Choice Cards
                    question.options.forEachIndexed { optionIndex, optionText ->
                        val isSelected = selectedOption == optionIndex
                        val isCorrectOption = optionIndex == question.correctIndex

                        val containerColor = when {
                            revealAnswer && isCorrectOption -> CorrectGreenContainer
                            revealAnswer && isSelected && !isCorrectOption -> WrongRedContainer
                            !revealAnswer && isSelected -> MaterialTheme.colorScheme.primaryContainer
                            else -> MaterialTheme.colorScheme.surface
                        }
                        val borderColor = when {
                            revealAnswer && isCorrectOption -> CorrectGreen
                            revealAnswer && isSelected && !isCorrectOption -> WrongRed
                            !revealAnswer && isSelected -> MaterialTheme.colorScheme.primary
                            else -> MaterialTheme.colorScheme.outlineVariant
                        }
                        val badgeBg = when {
                            revealAnswer && isCorrectOption -> CorrectGreen
                            revealAnswer && isSelected && !isCorrectOption -> WrongRed
                            !revealAnswer && isSelected -> MaterialTheme.colorScheme.primary
                            else -> MaterialTheme.colorScheme.surfaceVariant
                        }
                        val badgeText = when {
                            revealAnswer && (isCorrectOption || isSelected) -> Color.White
                            !revealAnswer && isSelected -> MaterialTheme.colorScheme.onPrimary
                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                        }

                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = containerColor),
                            border = BorderStroke(
                                width = if (isSelected || (revealAnswer && isCorrectOption)) 2.dp else 1.dp,
                                color = borderColor
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .clickable(enabled = !revealAnswer) {
                                    onSelectAnswer(question.id, optionIndex)
                                }
                                .testTag("exam_option_$optionIndex")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .clip(CircleShape)
                                        .background(badgeBg),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = khmerOptionLetter(optionIndex),
                                        style = MaterialTheme.typography.labelLarge,
                                        color = badgeText,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = optionText,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )
                                if (revealAnswer && isCorrectOption) {
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Icon(
                                        imageVector = Icons.Filled.CheckCircle,
                                        contentDescription = "ចម្លើយត្រឹមត្រូវ",
                                        tint = CorrectGreen
                                    )
                                } else if (revealAnswer && isSelected && !isCorrectOption) {
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Icon(
                                        imageVector = Icons.Filled.Cancel,
                                        contentDescription = "ចម្លើយមិនត្រឹមត្រូវ",
                                        tint = WrongRed
                                    )
                                }
                            }
                        }
                    }

                    // Animated Explanation Panel in Practice Mode
                    AnimatedVisibility(
                        visible = revealAnswer,
                        enter = fadeIn() + expandVertically()
                    ) {
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Filled.Lightbulb,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "ការបកស្រាយចម្លើយ",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Text(
                                    text = question.explanation,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                                Text(
                                    text = "ឯកសារយោង៖ ${question.reference}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }

    if (showExitDialog) {
        AlertDialog(
            onDismissRequest = { showExitDialog = false },
            title = { Text("ចាកចេញពីការធ្វើតេស្ត?") },
            text = {
                Text("ប្រសិនបើអ្នកចាកចេញឥឡូវនេះ លទ្ធផលនៃតេស្តកំពុងដំណើរការនេះនឹងមិនត្រូវបានរក្សាទុកទេ។")
            },
            confirmButton = {
                Button(
                    onClick = {
                        showExitDialog = false
                        onExitExam()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = WrongRed)
                ) {
                    Text("ចាកចេញ")
                }
            },
            dismissButton = {
                TextButton(onClick = { showExitDialog = false }) {
                    Text("បន្តធ្វើតេស្ត")
                }
            }
        )
    }

    if (showSubmitDialog) {
        val unanswered = (totalCount - answeredCount).coerceAtLeast(0)
        AlertDialog(
            onDismissRequest = { showSubmitDialog = false },
            title = { Text("បញ្ជូនវិញ្ញាសាឥឡូវនេះ?") },
            text = {
                Text(
                    if (unanswered > 0) {
                        "អ្នកបានឆ្លើយ ${answeredCount.toKhmerNumber()} / ${totalCount.toKhmerNumber()} សំណួរ (នៅសល់ ${unanswered.toKhmerNumber()} សំណួរមិនទាន់ឆ្លើយ)។ តើអ្នកពិតជាចង់បញ្ជូនចម្លើយមែនទេ?"
                    } else {
                        "អ្នកបានឆ្លើយគ្រប់ទាំង ${totalCount.toKhmerNumber()} សំណួរហើយ! ចុចយល់ព្រមដើម្បីមើលពិន្ទុ និងការបកស្រាយលម្អិត។"
                    }
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showSubmitDialog = false
                        onSubmitExam()
                    },
                    modifier = Modifier.testTag("confirm_submit_exam_button")
                ) {
                    Text("បញ្ជូនចម្លើយ")
                }
            },
            dismissButton = {
                TextButton(onClick = { showSubmitDialog = false }) {
                    Text("ពិនិត្យម្តងទៀត")
                }
            }
        )
    }
}
