package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.BookmarkedQuestion
import com.example.data.model.CambodiaMinistry
import com.example.data.model.ExamCategory
import com.example.data.model.ExamConfig
import com.example.data.model.ExamMode
import com.example.data.model.ExamQuestion
import com.example.data.model.UiState
import com.example.data.questionbank.KhmerExamQuestionBank
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.ErrorNoticeCard
import com.example.ui.components.categoryAccentColor
import com.example.ui.components.khmerOptionLetter
import com.example.ui.components.ministryAccentColor
import com.example.ui.components.toKhmerNumber
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.KhmerGold

@Composable
fun BookmarksScreen(
    bookmarksState: UiState<List<BookmarkedQuestion>>,
    onRemoveBookmark: (ExamQuestion) -> Unit,
    onSaveNote: (String, String) -> Unit,
    onStartBookmarksQuiz: (ExamConfig) -> Unit,
    onExploreExamHub: () -> Unit,
    modifier: Modifier = Modifier
) {
    var filterCategoryId by rememberSaveable { mutableStateOf(ExamCategory.CATEGORY_ALL) }
    var editingBookmark by remember { mutableStateOf<BookmarkedQuestion?>(null) }
    var noteDraft by remember { mutableStateOf("") }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        when (bookmarksState) {
            is UiState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            is UiState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 720.dp)
                        .padding(16.dp)
                ) {
                    ErrorNoticeCard(message = bookmarksState.message)
                }
            }

            is UiState.Success -> {
                val bookmarks = bookmarksState.data
                val filtered = bookmarks.filter {
                    filterCategoryId == ExamCategory.CATEGORY_ALL || it.categoryId == filterCategoryId
                }

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .widthIn(max = 720.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "សំណួរដែលបានចំណាំ",
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "រក្សាទុក ${bookmarks.size.toKhmerNumber()} សំណួរសម្រាប់រំលឹកឡើងវិញ",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            if (bookmarks.isNotEmpty()) {
                                Button(
                                    onClick = {
                                        onStartBookmarksQuiz(
                                            ExamConfig(
                                                mode = ExamMode.PRACTICE,
                                                categoryId = ExamCategory.CATEGORY_BOOKMARKS,
                                                questionCount = bookmarks.size.coerceAtMost(30),
                                                timeLimitSeconds = 0
                                            )
                                        )
                                    },
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.testTag("start_bookmarks_quiz_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.PlayArrow,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("តេស្តរំលឹក")
                                }
                            }
                        }
                    }

                    if (bookmarks.isNotEmpty()) {
                        item {
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                item {
                                    FilterChip(
                                        selected = filterCategoryId == ExamCategory.CATEGORY_ALL,
                                        onClick = { filterCategoryId = ExamCategory.CATEGORY_ALL },
                                        label = { Text("ទាំងអស់ (${bookmarks.size.toKhmerNumber()})") }
                                    )
                                }
                                items(ExamCategory.entries) { cat ->
                                    val count = bookmarks.count { it.categoryId == cat.id }
                                    if (count > 0) {
                                        FilterChip(
                                            selected = filterCategoryId == cat.id,
                                            onClick = { filterCategoryId = cat.id },
                                            label = { Text("${cat.shortTitleKh} (${count.toKhmerNumber()})") }
                                        )
                                    }
                                }
                                items(CambodiaMinistry.entries) { ministry ->
                                    val count = bookmarks.count { it.categoryId == ministry.id }
                                    if (count > 0) {
                                        FilterChip(
                                            selected = filterCategoryId == ministry.id,
                                            onClick = { filterCategoryId = ministry.id },
                                            label = { Text("${ministry.shortNameKh} (${count.toKhmerNumber()})") }
                                        )
                                    }
                                }
                            }
                        }
                    }

                    if (bookmarks.isEmpty()) {
                        item {
                            EmptyStateCard(
                                icon = Icons.Filled.BookmarkBorder,
                                title = "មិនទាន់មានសំណួរចំណាំនៅឡើយទេ",
                                subtitle = "ពេលកំពុងធ្វើតេស្ត ឬពិនិត្យចម្លើយ អ្នកអាចចុចរូបសញ្ញា «ចំណាំ» ដើម្បីរក្សាទុកសំណួរសំខាន់ៗមករំលឹកនៅទីនេះ។",
                                actionLabel = "ចាប់ផ្តើមហ្វឹកហាត់",
                                onActionClick = onExploreExamHub
                            )
                        }
                    } else {
                        items(filtered, key = { it.questionId }) { bookmark ->
                            val question = KhmerExamQuestionBank.getQuestionById(bookmark.questionId)
                            if (question != null) {
                                BookmarkedQuestionCard(
                                    bookmark = bookmark,
                                    question = question,
                                    onRemove = { onRemoveBookmark(question) },
                                    onEditNote = {
                                        editingBookmark = bookmark
                                        noteDraft = bookmark.note
                                    }
                                )
                            }
                        }
                    }

                    item { Spacer(modifier = Modifier.height(12.dp)) }
                }
            }
        }
    }

    val activeEdit = editingBookmark
    if (activeEdit != null) {
        AlertDialog(
            onDismissRequest = { editingBookmark = null },
            title = { Text("កំណត់ចំណាំផ្ទាល់ខ្លួន") },
            text = {
                OutlinedTextField(
                    value = noteDraft,
                    onValueChange = { if (it.length <= 300) noteDraft = it },
                    label = { Text("សរសេរចំណុចគន្លឹះត្រូវចងចាំ (អតិបរមា 300 តួអក្សរ)") },
                    minLines = 3,
                    maxLines = 5,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onSaveNote(activeEdit.questionId, noteDraft)
                        editingBookmark = null
                    }
                ) {
                    Text("រក្សាទុក")
                }
            },
            dismissButton = {
                TextButton(onClick = { editingBookmark = null }) {
                    Text("បោះបង់")
                }
            }
        )
    }
}

@Composable
private fun BookmarkedQuestionCard(
    bookmark: BookmarkedQuestion,
    question: ExamQuestion,
    onRemove: () -> Unit,
    onEditNote: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val accent = question.ministry?.let { ministryAccentColor(it) }
        ?: categoryAccentColor(question.category)

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded }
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
                    color = accent.copy(alpha = 0.14f)
                ) {
                    Text(
                        text = question.effectiveShortLabelKh,
                        style = MaterialTheme.typography.labelSmall,
                        color = accent,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onEditNote) {
                        Icon(
                            imageVector = Icons.Filled.EditNote,
                            contentDescription = "កែសម្រួលកំណត់ចំណាំ",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    IconButton(onClick = onRemove) {
                        Icon(
                            imageVector = Icons.Filled.Bookmark,
                            contentDescription = "ដកចំណាំ",
                            tint = KhmerGold
                        )
                    }
                    Icon(
                        imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                        contentDescription = if (expanded) "បិទចម្លើយ" else "មើលចម្លើយ",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Text(
                text = question.question,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.SemiBold
            )

            if (bookmark.note.isNotBlank()) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)
                ) {
                    Text(
                        text = "កំណត់ចំណាំ៖ ${bookmark.note}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }

            AnimatedVisibility(visible = expanded) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.padding(top = 4.dp)
                ) {
                    Text(
                        text = "ចម្លើយត្រឹមត្រូវ៖ (${khmerOptionLetter(question.correctIndex)}) ${question.options.getOrNull(question.correctIndex).orEmpty()}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = CorrectGreen,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = question.explanation,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "ឯកសារយោង៖ ${question.reference}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
