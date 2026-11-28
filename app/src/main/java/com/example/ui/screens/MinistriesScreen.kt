package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.CambodiaMinistry
import com.example.data.model.ExamConfig
import com.example.data.model.ExamMode
import com.example.data.model.MinistryProgressStat
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.SectionHeaderRow
import com.example.ui.components.ministryAccentColor
import com.example.ui.components.ministryIcon
import com.example.ui.components.toKhmerNumber
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.KhmerGold

@Composable
fun MinistriesScreen(
    targetMinistryId: String,
    ministryStats: List<MinistryProgressStat>,
    onSelectMinistry: (CambodiaMinistry) -> Unit,
    onStartMinistryExam: (ExamConfig) -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by rememberSaveable { mutableStateOf("") }
    val targetMinistry = CambodiaMinistry.fromIdOrNull(targetMinistryId)

    val filteredStats = ministryStats.filter { stat ->
        val q = searchQuery.trim()
        if (q.isEmpty()) {
            true
        } else {
            val m = stat.ministry
            m.nameKh.contains(q, ignoreCase = true) ||
                m.shortNameKh.contains(q, ignoreCase = true) ||
                m.acronym.contains(q, ignoreCase = true) ||
                m.contractRolesKh.any { it.contains(q, ignoreCase = true) }
        }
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
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "ត្រៀមប្រឡងតាមក្រសួងទាំង 2",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "ជ្រើសរើសក្រសួងគោលដៅ ដើម្បីស្វែងយល់ពីមុខតំណែង ប្រធានបទគួររំលឹក និងធ្វើតេស្តវិញ្ញាសាឯកទេសតាមក្រសួងនីមួយៗ។",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Search Input
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("ស្វែងរកតាមឈ្មោះក្រសួង (ឧ. មុខងារសាធារណៈ, សុខាភិបាល, MCS, MoH)...") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = "ស្វែងរកក្រសួង"
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(
                                    imageVector = Icons.Filled.Clear,
                                    contentDescription = "សម្អាត"
                                )
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("ministry_search_input")
                )
            }

            // Target Ministry Spotlight Card (if selected)
            if (targetMinistry != null && searchQuery.isBlank()) {
                item {
                    val accent = ministryAccentColor(targetMinistry)
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = accent.copy(alpha = 0.10f)
                        ),
                        border = BorderStroke(1.5.dp, accent.copy(alpha = 0.5f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Star,
                                    contentDescription = null,
                                    tint = KhmerGold,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = "ក្រសួងគោលដៅរបស់អ្នក",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = accent,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text(
                                text = targetMinistry.nameKh,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = targetMinistry.missionKh,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            val roundSize = 10
                            Button(
                                onClick = {
                                    onStartMinistryExam(
                                        ExamConfig(
                                            mode = ExamMode.TIMED_EXAM,
                                            categoryId = targetMinistry.id,
                                            questionCount = roundSize,
                                            timeLimitSeconds = roundSize * 60
                                        )
                                    )
                                },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("start_target_ministry_mock_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.PlayArrow,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("តេស្តសំណួរថ្មី (${roundSize.toKhmerNumber()} សំណួរ)")
                            }
                        }
                    }
                }
            }

            item {
                SectionHeaderRow(title = "បញ្ជីក្រសួង (${filteredStats.size.toKhmerNumber()})")
            }

            if (filteredStats.isEmpty()) {
                item {
                    EmptyStateCard(
                        icon = Icons.Filled.AccountBalance,
                        title = "រកមិនឃើញក្រសួងដែលត្រូវនឹងពាក្យស្វែងរក",
                        subtitle = "សូមសាកល្បងពាក្យគន្លឹះផ្សេង ដូចជា សេដ្ឋកិច្ច អប់រំ សុខាភិបាល កសិកម្ម ឬពាណិជ្ជកម្ម។",
                        actionLabel = "បង្ហាញក្រសួងទាំងអស់",
                        onActionClick = { searchQuery = "" }
                    )
                }
            } else {
                items(filteredStats, key = { it.ministry.id }) { stat ->
                    MinistryDirectoryCard(
                        stat = stat,
                        isTarget = stat.ministry.id == targetMinistryId,
                        onClick = { onSelectMinistry(stat.ministry) }
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun MinistryDirectoryCard(
    stat: MinistryProgressStat,
    isTarget: Boolean,
    onClick: () -> Unit
) {
    val ministry = stat.ministry
    val accent = ministryAccentColor(ministry)

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp),
        border = if (isTarget) BorderStroke(1.5.dp, KhmerGold) else null,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .testTag("ministry_card_${ministry.acronym.lowercase()}")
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
                    color = accent.copy(alpha = 0.14f)
                ) {
                    Icon(
                        imageVector = ministryIcon(ministry),
                        contentDescription = ministry.nameKh,
                        tint = accent,
                        modifier = Modifier
                            .padding(12.dp)
                            .size(26.dp)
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
                                Text(
                                    text = "គោលដៅ",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                )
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
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "មើលព័ត៌មានលម្អិត",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(20.dp)
                )
            }

            Text(
                text = ministry.missionKh,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "វិញ្ញាសាឯកទេស ${stat.specializedQuestionsCount.toKhmerNumber(withGrouping = true)} សំណួរ • ធ្លាប់ធ្វើ ${stat.attemptsCount.toKhmerNumber()} ដង",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = if (stat.averageScore != null) "មធ្យមភាគ ${stat.averageScore.toKhmerNumber()}%" else "ចូលមើល និងធ្វើតេស្ត",
                    style = MaterialTheme.typography.labelMedium,
                    color = if ((stat.averageScore ?: 0) >= 50) CorrectGreen else accent,
                    fontWeight = FontWeight.SemiBold
                )
            }

            if (stat.attemptsCount > 0) {
                LinearProgressIndicator(
                    progress = { ((stat.averageScore ?: 0) / 100f).coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = accent,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
            }
        }
    }
}
