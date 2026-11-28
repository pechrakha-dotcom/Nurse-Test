package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.FactCheck
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.NursingEssayTopic
import com.example.data.model.QuestionDifficulty
import com.example.data.model.WrittenEssayEvaluation
import com.example.data.model.WrittenNursingQuestion
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.CorrectGreenContainer
import com.example.ui.theme.KhmerGold
import com.example.ui.theme.OnCorrectGreenContainer
import com.example.ui.theme.OnWrongRedContainer
import com.example.ui.theme.RoyalNavy
import com.example.ui.theme.WarningAmber
import com.example.ui.theme.WrongRedContainer

fun nursingTopicAccentColor(topic: NursingEssayTopic): Color = when (topic) {
    NursingEssayTopic.FUNDAMENTALS -> Color(0xFF0E6F6C)
    NursingEssayTopic.MEDICAL_SURGICAL -> Color(0xFF1D4E89)
    NursingEssayTopic.MATERNAL_PEDIATRIC -> Color(0xFFB43F6E)
    NursingEssayTopic.EMERGENCY_IPC -> Color(0xFFB83227)
    NursingEssayTopic.PHARMACOLOGY -> Color(0xFF6B3FA0)
    NursingEssayTopic.ETHICS_ADMIN -> Color(0xFFB5801D)
}

@Composable
fun WrittenNursingQuestionCard(
    indexNumber: Int,
    question: WrittenNursingQuestion,
    isMastered: Boolean,
    isEvaluating: Boolean,
    evaluation: WrittenEssayEvaluation?,
    onToggleMastered: () -> Unit,
    onEvaluateAnswer: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by rememberSaveable(question.id) { mutableStateOf(false) }
    var showPracticeBox by rememberSaveable(question.id) { mutableStateOf(false) }
    var draftAnswer by rememberSaveable(question.id) { mutableStateOf("") }

    val topicColor = nursingTopicAccentColor(question.topic)
    val difficultyLabel = when (question.difficulty) {
        QuestionDifficulty.EASY -> "ងាយ"
        QuestionDifficulty.MEDIUM -> "មធ្យម"
        QuestionDifficulty.HARD -> "ស៊ីជម្រៅ"
    }

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            width = if (isMastered) 1.5.dp else 1.dp,
            color = if (isMastered) CorrectGreen.copy(alpha = 0.6f) else MaterialTheme.colorScheme.outlineVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp),
        modifier = modifier
            .fillMaxWidth()
            .testTag("written_nursing_card_${question.id}")
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Header + Question Body (clickable to expand/collapse model essay)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = !expanded }
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = RoyalNavy.copy(alpha = 0.12f)
                    ) {
                        Text(
                            text = "សំណួរ #${indexNumber.toKhmerNumber()}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = topicColor.copy(alpha = 0.14f)
                    ) {
                        Text(
                            text = question.topic.shortTitleKh,
                            style = MaterialTheme.typography.labelSmall,
                            color = topicColor,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Text(
                            text = difficultyLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                        )
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    IconButton(
                        onClick = onToggleMastered,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("written_master_btn_${question.id}")
                    ) {
                        Icon(
                            imageVector = if (isMastered) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                            contentDescription = if (isMastered) "បានស្ទាត់ហើយ" else "ចំណាំថាស្ទាត់",
                            tint = if (isMastered) CorrectGreen else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Text(
                    text = question.question,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = if (expanded) "បិទចម្លើយសរសេរបកស្រាយ" else "ចុចមើលចម្លើយសរសេរបកស្រាយគំរូ",
                        style = MaterialTheme.typography.labelMedium,
                        color = topicColor,
                        fontWeight = FontWeight.SemiBold
                    )
                    Icon(
                        imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                        contentDescription = if (expanded) "បិទ" else "បើក",
                        tint = topicColor
                    )
                }
            }

            AnimatedVisibility(
                visible = expanded,
                enter = expandVertically(),
                exit = shrinkVertically()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    // Key Grading Points
                    if (question.keyPoints.isNotEmpty()) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = KhmerGold.copy(alpha = 0.10f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "ចំណុចស្នូលដែលត្រូវមាន (ដើម្បីបានពិន្ទុពេញ)៖",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = KhmerGold,
                                    fontWeight = FontWeight.Bold
                                )
                                question.keyPoints.forEach { point ->
                                    Row(
                                        verticalAlignment = Alignment.Top,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = "•",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = KhmerGold,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = point,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Full Model Essay Answer
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "ចម្លើយសរសេរបកស្រាយគំរូ៖",
                            style = MaterialTheme.typography.labelLarge,
                            color = topicColor,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = question.modelAnswer,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    // Reference Pill
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
                    ) {
                        Text(
                            text = "ឯកសារយោង៖ ${question.reference}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }

                    // Optional Interactive Self-Writing + AI Grading Section
                    TextButton(
                        onClick = { showPracticeBox = !showPracticeBox },
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("written_toggle_practice_${question.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.EditNote,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (showPracticeBox) {
                                "បិទប្រអប់ហ្វឹកហាត់សរសេរ"
                            } else {
                                "ហ្វឹកហាត់សរសេរចម្លើយខ្លួនឯង និងពិនិត្យពិន្ទុ (/10)"
                            },
                            fontWeight = FontWeight.Bold
                        )
                    }

                    AnimatedVisibility(visible = showPracticeBox) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            OutlinedTextField(
                                value = draftAnswer,
                                onValueChange = { draftAnswer = it },
                                label = { Text("សរសេរចម្លើយបកស្រាយរបស់អ្នកនៅទីនេះ...") },
                                minLines = 3,
                                maxLines = 7,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("written_draft_input_${question.id}")
                            )
                            Button(
                                onClick = { onEvaluateAnswer(draftAnswer) },
                                enabled = !isEvaluating && draftAnswer.trim().length >= 5,
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = topicColor),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("written_evaluate_btn_${question.id}")
                            ) {
                                if (isEvaluating) {
                                    CircularProgressIndicator(
                                        strokeWidth = 2.dp,
                                        color = Color.White,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("កំពុងពិនិត្យ និងដាក់ពិន្ទុ...", fontWeight = FontWeight.Bold)
                                } else {
                                    Icon(
                                        imageVector = Icons.Filled.FactCheck,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("ពិនិត្យចម្លើយ និងដាក់ពិន្ទុ (/10 • ក្រៅអ៊ីនធឺណិត)", fontWeight = FontWeight.Bold)
                                }
                            }

                            if (evaluation != null) {
                                val passed = evaluation.scoreOutOf10 >= 6
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = if (passed) CorrectGreenContainer else WrongRedContainer,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = "លទ្ធផលពិនិត្យចម្លើយ៖ ${evaluation.scoreOutOf10.toKhmerNumber()} / 10 ពិន្ទុ",
                                            style = MaterialTheme.typography.titleSmall,
                                            color = if (passed) OnCorrectGreenContainer else OnWrongRedContainer,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = "ចំណុចល្អ៖ ${evaluation.strengthsKh}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = if (passed) OnCorrectGreenContainer else OnWrongRedContainer
                                        )
                                        Text(
                                            text = "ចំណុចខ្វះខាត៖ ${evaluation.missingPointsKh}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = if (passed) OnCorrectGreenContainer else OnWrongRedContainer
                                        )
                                        Text(
                                            text = "ដំបូន្មាន៖ ${evaluation.suggestionKh}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = if (passed) OnCorrectGreenContainer else WarningAmber,
                                            fontWeight = FontWeight.SemiBold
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
}
