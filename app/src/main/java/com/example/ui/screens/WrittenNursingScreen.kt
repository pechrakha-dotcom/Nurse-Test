package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.NursingEssayTopic
import com.example.data.model.WrittenEssayEvaluation
import com.example.data.model.WrittenNursingQuestion
import com.example.ui.components.WrittenNursingQuestionCard
import com.example.ui.theme.KhmerGoldBright
import com.example.ui.theme.RoyalNavy

private val NursingTeal = Color(0xFF0E6F6C)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WrittenNursingScreen(
    questions: List<WrittenNursingQuestion>,
    masteredIds: Set<String>,
    evaluatingQuestionId: String?,
    evaluations: Map<String, WrittenEssayEvaluation>,
    snackbarMessage: String?,
    onToggleMastered: (String) -> Unit,
    onEvaluateAnswer: (WrittenNursingQuestion, String) -> Unit,
    onClearSnackbar: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(snackbarMessage) {
        if (snackbarMessage != null) {
            snackbarHostState.showSnackbar(snackbarMessage)
            onClearSnackbar()
        }
    }

    var searchQuery by rememberSaveable { mutableStateOf("") }
    var selectedTopicId by rememberSaveable { mutableStateOf<String?>(null) }
    var masteryFilter by rememberSaveable { mutableIntStateOf(0) } // 0 = All, 1 = Unmastered, 2 = Mastered
    var visibleLimit by rememberSaveable { mutableIntStateOf(30) }

    val selectedTopic = selectedTopicId?.let { NursingEssayTopic.fromIdOrNull(it) }
    val totalCount = questions.size

    val topicCounts = remember(questions) {
        NursingEssayTopic.entries.associateWith { topic -> questions.count { it.topic == topic } }
    }

    val filteredQuestions = remember(questions, searchQuery, selectedTopic, masteryFilter, masteredIds) {
        val qLower = searchQuery.trim().lowercase()
        questions.filter { item ->
            val matchesTopic = selectedTopic == null || item.topic == selectedTopic
            val matchesMastery = when (masteryFilter) {
                1 -> item.id !in masteredIds
                2 -> item.id in masteredIds
                else -> true
            }
            val matchesSearch = qLower.isBlank() ||
                item.question.lowercase().contains(qLower) ||
                item.modelAnswer.lowercase().contains(qLower) ||
                item.topic.titleKh.lowercase().contains(qLower)
            matchesTopic && matchesMastery && matchesSearch
        }
    }

    val displayedQuestions = remember(filteredQuestions, visibleLimit) {
        filteredQuestions.take(visibleLimit)
    }

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("written_nursing_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "ត្រឡប់ក្រោយ"
                        )
                    }
                },
                title = {
                    Column {
                        Text(
                            text = "គិលានុបដ្ឋាកមធ្យម (សរសេរបកស្រាយ)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "$totalCount សំណួរស្រាប់ក្រៅអ៊ីនធឺណិត • ស្ទាត់ ${masteredIds.size}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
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
                    .widthIn(max = 760.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Hero 500-Question Offline Summary Card
                item {
                    val masteryProgress = if (totalCount > 0) {
                        (masteredIds.size.toFloat() / totalCount.toFloat()).coerceIn(0f, 1f)
                    } else {
                        0f
                    }
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("written_nursing_hero_card")
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.linearGradient(
                                        colors = listOf(RoyalNavy, NursingTeal)
                                    )
                                )
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = Color.White.copy(alpha = 0.16f)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.LocalHospital,
                                            contentDescription = "គិលានុបដ្ឋាកមធ្យម",
                                            tint = KhmerGoldBright,
                                            modifier = Modifier
                                                .padding(10.dp)
                                                .size(26.dp)
                                        )
                                    }
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "សំណួរសរសេរបកស្រាយ • $totalCount / ១០០ (១០០% ក្រៅអ៊ីនធឺណិត)",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = KhmerGoldBright,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = "ជំនាញគិលានុបដ្ឋាកមធ្យម (ADN)",
                                            style = MaterialTheme.typography.titleLarge,
                                            color = Color.White,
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
                                        text = "វឌ្ឍនភាពស្ទាត់ជំនាញ៖ ${masteredIds.size} / $totalCount សំណួរ",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "${(masteryProgress * 100f).toInt()}%",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = KhmerGoldBright,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                LinearProgressIndicator(
                                    progress = { masteryProgress },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(8.dp)
                                        .clip(RoundedCornerShape(4.dp)),
                                    color = KhmerGoldBright,
                                    trackColor = Color.White.copy(alpha = 0.22f)
                                )

                                Text(
                                    text = "គ្រប់ ១០០ សំណួរ-ចម្លើយបកស្រាយមានស្រាប់ក្នុងកម្មវិធីទាំងអស់ ដោយមិនចាំបាច់ប្រើ API ឡើយ។ អាចអានចម្លើយគំរូ និងហ្វឹកហាត់សរសេរផ្ទៀងផ្ទាត់ពិន្ទុ (/១០) ក្រៅអ៊ីនធឺណិតបានភ្លាមៗ។",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.9f)
                                )
                            }
                        }
                    }
                }

                // Search Bar
                item {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = {
                            searchQuery = it
                            visibleLimit = 30
                        },
                        placeholder = { Text("ស្វែងរកសំណួរ ឬចម្លើយគិលានុបដ្ឋាកមធ្យម...") },
                        leadingIcon = {
                            Icon(imageVector = Icons.Filled.Search, contentDescription = "ស្វែងរក")
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { searchQuery = "" }) {
                                    Icon(imageVector = Icons.Filled.Clear, contentDescription = "លុបការស្វែងរក")
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("written_nursing_search_input")
                    )
                }

                // Topic Filter Chips
                item {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        item {
                            FilterChip(
                                selected = selectedTopic == null,
                                onClick = {
                                    selectedTopicId = null
                                    visibleLimit = 30
                                },
                                label = { Text("គ្រប់ផ្នែក ៦ ($totalCount)") },
                                modifier = Modifier.testTag("written_topic_all")
                            )
                        }
                        items(NursingEssayTopic.entries, key = { it.id }) { topic ->
                            val count = topicCounts[topic] ?: 0
                            FilterChip(
                                selected = selectedTopic == topic,
                                onClick = {
                                    selectedTopicId = if (selectedTopic == topic) null else topic.id
                                    visibleLimit = 30
                                },
                                label = { Text("${topic.shortTitleKh} ($count)") },
                                modifier = Modifier.testTag("written_topic_${topic.id.lowercase()}")
                            )
                        }
                    }
                }

                // Mastery Filter Row
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val tabs = listOf(
                            0 to "ទាំងអស់ (${filteredQuestions.size})",
                            1 to "មិនទាន់ស្ទាត់",
                            2 to "ស្ទាត់ហើយ (${masteredIds.size})"
                        )
                        tabs.forEach { (idx, label) ->
                            FilterChip(
                                selected = masteryFilter == idx,
                                onClick = {
                                    masteryFilter = idx
                                    visibleLimit = 30
                                },
                                label = { Text(label, maxLines = 1) },
                                modifier = Modifier.testTag("written_mastery_filter_$idx")
                            )
                        }
                    }
                }

                // Empty State
                if (displayedQuestions.isEmpty()) {
                    item {
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "មិនមានសំណួរត្រូវតាមលក្ខខណ្ឌស្វែងរកទេ",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "សូមសាកល្បងជ្រើសផ្នែកផ្សេង ឬលុបពាក្យស្វែងរក។",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                } else {
                    itemsIndexed(
                        items = displayedQuestions,
                        key = { _, q -> q.id }
                    ) { index, question ->
                        WrittenNursingQuestionCard(
                            indexNumber = index + 1,
                            question = question,
                            isMastered = question.id in masteredIds,
                            isEvaluating = evaluatingQuestionId == question.id,
                            evaluation = evaluations[question.id],
                            onToggleMastered = { onToggleMastered(question.id) },
                            onEvaluateAnswer = { draft -> onEvaluateAnswer(question, draft) }
                        )
                    }

                    if (filteredQuestions.size > displayedQuestions.size) {
                        item {
                            OutlinedButton(
                                onClick = { visibleLimit += 30 },
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("written_load_more_button")
                            ) {
                                Text(
                                    text = "បង្ហាញបន្ថែម (${displayedQuestions.size} / ${filteredQuestions.size} សំណួរ)",
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}
