package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.ExamCategory
import com.example.data.model.ExamQuestion
import com.example.data.model.ExamResultSummary
import com.example.ui.components.ScoreRingGauge
import com.example.ui.components.formatDurationReadableKh
import com.example.ui.components.khmerOptionLetter
import com.example.ui.components.toKhmerNumber
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.CorrectGreenContainer
import com.example.ui.theme.KhmerGold
import com.example.ui.theme.OnCorrectGreenContainer
import com.example.ui.theme.OnWrongRedContainer
import com.example.ui.theme.WrongRed
import com.example.ui.theme.WrongRedContainer

private enum class ReviewFilter(val labelKh: String) {
    ALL("ទាំងអស់"),
    WRONG("ឆ្លើយខុស/រំលង"),
    CORRECT("ឆ្លើយត្រូវ")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExamResultScreen(
    result: ExamResultSummary,
    bookmarkedIds: Set<String>,
    onToggleBookmark: (ExamQuestion) -> Unit,
    onRetakeExam: () -> Unit,
    onDone: () -> Unit
) {
    BackHandler { onDone() }

    var selectedFilterName by rememberSaveable { mutableStateOf(ReviewFilter.ALL.name) }
    val selectedFilter = ReviewFilter.entries.firstOrNull { it.name == selectedFilterName } ?: ReviewFilter.ALL

    val filteredQuestions = result.questions.filter { q ->
        val selected = result.selectedAnswers[q.id]
        when (selectedFilter) {
            ReviewFilter.ALL -> true
            ReviewFilter.CORRECT -> selected == q.correctIndex
            ReviewFilter.WRONG -> selected != q.correctIndex
        }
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
                        onClick = onDone,
                        modifier = Modifier.testTag("result_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "ត្រឡប់ក្រោយ"
                        )
                    }
                },
                title = {
                    Text(
                        text = "លទ្ធផលប្រឡងសាកល្បង",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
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
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Score Summary Hero Card
                item {
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Text(
                                text = ExamCategory.displayNameForId(result.config.categoryId),
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Bold
                            )

                            ScoreRingGauge(
                                scorePercent = result.scorePercent,
                                passed = result.passed
                            )

                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (result.savedToCloud) {
                                    CorrectGreenContainer
                                } else {
                                    WrongRedContainer
                                }
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = if (result.savedToCloud) Icons.Filled.CloudDone else Icons.Filled.CloudOff,
                                        contentDescription = null,
                                        tint = if (result.savedToCloud) OnCorrectGreenContainer else OnWrongRedContainer,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = if (result.savedToCloud) {
                                            "បានរក្សាទុកលទ្ធផលលើ Cloud រួចរាល់"
                                        } else {
                                            "មិនទាន់បានរក្សាទុកលើ Cloud ទេ"
                                        },
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (result.savedToCloud) OnCorrectGreenContainer else OnWrongRedContainer
                                    )
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                ResultMetricTile(
                                    label = "ឆ្លើយត្រូវ",
                                    value = result.correctCount.toKhmerNumber(),
                                    color = CorrectGreen,
                                    modifier = Modifier.weight(1f)
                                )
                                ResultMetricTile(
                                    label = "ឆ្លើយខុស",
                                    value = result.wrongCount.toKhmerNumber(),
                                    color = WrongRed,
                                    modifier = Modifier.weight(1f)
                                )
                                ResultMetricTile(
                                    label = "រំលង",
                                    value = result.unansweredCount.toKhmerNumber(),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.weight(1f)
                                )
                            }

                            Text(
                                text = "រយៈពេលប្រើប្រាស់៖ ${formatDurationReadableKh(result.durationSeconds)}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                OutlinedButton(
                                    onClick = onRetakeExam,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("result_retake_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Replay,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("ធ្វើម្តងទៀត")
                                }
                                Button(
                                    onClick = onDone,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("result_home_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Home,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("ទំព័រដើម")
                                }
                            }
                        }
                    }
                }

                // Review Filter Bar
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "ពិនិត្យចម្លើយ និងការបកស្រាយលម្អិត",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            ReviewFilter.entries.forEach { filter ->
                                FilterChip(
                                    selected = selectedFilter == filter,
                                    onClick = { selectedFilterName = filter.name },
                                    label = { Text(filter.labelKh) }
                                )
                            }
                        }
                    }
                }

                itemsIndexed(filteredQuestions, key = { _, q -> q.id }) { idx, question ->
                    val userSelection = result.selectedAnswers[question.id]
                    val isCorrect = userSelection == question.correctIndex
                    val isBookmarked = question.id in bookmarkedIds

                    ReviewQuestionCard(
                        number = idx + 1,
                        question = question,
                        userSelection = userSelection,
                        isCorrect = isCorrect,
                        isBookmarked = isBookmarked,
                        onToggleBookmark = { onToggleBookmark(question) }
                    )
                }

                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}

@Composable
private fun ResultMetricTile(
    label: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = color,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ReviewQuestionCard(
    number: Int,
    question: ExamQuestion,
    userSelection: Int?,
    isCorrect: Boolean,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit
) {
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
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = if (isCorrect) CorrectGreenContainer else WrongRedContainer
                ) {
                    val numberKh = number.toKhmerNumber()
                    Text(
                        text = if (isCorrect) {
                            "#$numberKh • ឆ្លើយត្រូវ"
                        } else if (userSelection == null) {
                            "#$numberKh • មិនបានឆ្លើយ"
                        } else {
                            "#$numberKh • ឆ្លើយខុស"
                        },
                        style = MaterialTheme.typography.labelMedium,
                        color = if (isCorrect) OnCorrectGreenContainer else OnWrongRedContainer,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                IconButton(onClick = onToggleBookmark) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                        contentDescription = if (isBookmarked) "ដកចំណាំ" else "ចំណាំសំណួរ",
                        tint = if (isBookmarked) KhmerGold else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Text(
                text = question.question,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.SemiBold
            )

            if (userSelection != null && !isCorrect) {
                Text(
                    text = "ចម្លើយរបស់អ្នក៖ (${khmerOptionLetter(userSelection)}) ${question.options.getOrNull(userSelection).orEmpty()}",
                    style = MaterialTheme.typography.bodySmall,
                    color = WrongRed
                )
            }

            Row(verticalAlignment = Alignment.Top) {
                Icon(
                    imageVector = Icons.Filled.CheckCircle,
                    contentDescription = null,
                    tint = CorrectGreen,
                    modifier = Modifier
                        .padding(top = 2.dp)
                        .size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "ចម្លើយត្រឹមត្រូវ៖ (${khmerOptionLetter(question.correctIndex)}) ${question.options.getOrNull(question.correctIndex).orEmpty()}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = CorrectGreen,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = question.explanation,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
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
