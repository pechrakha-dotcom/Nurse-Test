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
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import com.example.ui.components.SectionHeaderRow
import com.example.ui.components.khmerOptionLetter
import com.example.ui.components.toKhmerNumber
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.KhmerGold
import com.example.ui.theme.RoyalNavy
import com.example.ui.viewmodel.ExamPrepViewModel

private const val FILTER_ALL_VAULT = "FILTER_ALL"

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun QuestionBankVaultScreen(
    allQuestions: List<ExamQuestion>,
    bookmarkedIds: Set<String>,
    initialScopeId: String? = null,
    onToggleBookmark: (ExamQuestion) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    val resolvedInitialFilter = when (initialScopeId) {
        null -> FILTER_ALL_VAULT
        ExamPrepViewModel.VAULT_SCOPE_ALL_MOH_SPECIALTIES -> CambodiaMinistry.MOH.id
        else -> initialScopeId
    }
    var selectedFilterId by rememberSaveable(resolvedInitialFilter) {
        mutableStateOf(resolvedInitialFilter)
    }
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var expandedQuestionId by rememberSaveable { mutableStateOf<String?>(null) }
    var visibleLimit by rememberSaveable { mutableIntStateOf(40) }

    val totalCount = allQuestions.size
    val mcsCount = remember(allQuestions) { allQuestions.count { it.ministry == CambodiaMinistry.MCS } }
    val mohSpecCount = remember(allQuestions) { allQuestions.count { it.healthSpecialty != null } }
    val generalCultureCount = remember(allQuestions) {
        allQuestions.count { it.ministry == null && it.category == ExamCategory.GENERAL_KNOWLEDGE }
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
                            text = "ឃ្លាំងសំណួរ-ចម្លើយ (${totalCount.toKhmerNumber(withGrouping = true)})",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "មានស្រាប់ 100% ក្រៅអ៊ីនធឺណិត • មិនបាច់ប្រើ API",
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
                // 1. Offline Complete Question Vault Summary Hero Card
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
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.LibraryBooks,
                                        contentDescription = null,
                                        tint = KhmerGold,
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Text(
                                        text = "ឃ្លាំងសំណួរស្រាប់ក្រៅអ៊ីនធឺណិត",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = CorrectGreen.copy(alpha = 0.24f)
                                ) {
                                    Text(
                                        text = "100% រួចរាល់",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = Color(0xFFB7F5C6),
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }

                            Text(
                                text = "សរុប ${totalCount.toKhmerNumber(withGrouping = true)} សំណួរ-ចម្លើយជ្រើសរើស",
                                style = MaterialTheme.typography.titleLarge,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )

                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                VaultStatBadge("មុខងារសាធារណៈ: ${mcsCount.toKhmerNumber(withGrouping = true)}")
                                VaultStatBadge("សុខាភិបាល 7 ឯកទេស: ${mohSpecCount.toKhmerNumber(withGrouping = true)}")
                                VaultStatBadge("វប្បធម៌ទូទៅ: ${generalCultureCount.toKhmerNumber(withGrouping = true)}")
                            }

                            Text(
                                text = "សំណួរទាំងអស់ត្រូវបានបញ្ចូលស្រាប់ក្នុងកម្មវិធី មិនចាំបាច់ភ្ជាប់អ៊ីនធឺណិត ឬប្រើ API ឡើយ។ ចុចលើសំណួរនីមួយៗដើម្បីមើលចម្លើយត្រឹមត្រូវ និងការពន្យល់។",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.88f)
                            )
                        }
                    }
                }

                // 2. Search & Filter All Stored Q&As
                item {
                    SectionHeaderRow(
                        title = "អានសំណួរ-ចម្លើយក្នុងឃ្លាំង (${filteredQuestions.size.toKhmerNumber(withGrouping = true)})"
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
                                label = { Text("ទាំងអស់ (${totalCount.toKhmerNumber(withGrouping = true)})") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier.testTag("vault_filter_all")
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
                                label = { Text("${ministry.shortNameKh} (${count.toKhmerNumber(withGrouping = true)})") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier.testTag("vault_filter_${ministry.acronym.lowercase()}")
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
                                label = { Text("សុខាភិបាល•${specialty.shortNameKh} (${count.toKhmerNumber(withGrouping = true)})") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier.testTag("vault_filter_${specialty.code.lowercase()}")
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
                                label = { Text("${cat.shortTitleKh} (${count.toKhmerNumber(withGrouping = true)})") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier.testTag("vault_filter_${cat.id.lowercase()}")
                            )
                        }
                    }
                }

                // 3. Q&A Study Cards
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
                                text = "បង្ហាញបន្ថែម 50 សំណួរទៀត (${displayedQuestions.size.toKhmerNumber(withGrouping = true)} / ${filteredQuestions.size.toKhmerNumber(withGrouping = true)})",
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
private fun VaultStatBadge(label: String) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = Color.White.copy(alpha = 0.14f)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = KhmerGold,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
        )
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
                        text = "#${number.toKhmerNumber()} • ${question.effectiveShortLabelKh}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onToggleBookmark,
                        modifier = Modifier.size(48.dp)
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
