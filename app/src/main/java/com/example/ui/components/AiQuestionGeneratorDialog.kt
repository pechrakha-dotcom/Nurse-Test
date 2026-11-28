package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.ui.theme.KhmerGold
import com.example.ui.viewmodel.AiGenerationState

@Composable
fun AutoFreshQuestionsDialog(
    generationState: AiGenerationState,
    onRetry: () -> Unit,
    onUseExistingQuestions: () -> Unit,
    onCancel: () -> Unit
) {
    if (generationState is AiGenerationState.Idle) return
    val isGenerating = generationState is AiGenerationState.Generating

    Dialog(
        onDismissRequest = {
            if (!isGenerating) onCancel()
        },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .widthIn(max = 460.dp),
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 6.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = KhmerGold.copy(alpha = 0.16f)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.AutoAwesome,
                            contentDescription = "កំពុងរៀបចំសំណួរថ្មី",
                            tint = KhmerGold,
                            modifier = Modifier
                                .padding(10.dp)
                                .size(24.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "កំពុងរៀបចំសំណួរថ្មីកុំឱ្យជាន់គ្នា",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (generationState is AiGenerationState.Generating) {
                            Text(
                                text = "${generationState.labelKh} • ${generationState.generatedCount.toKhmerNumber()}/${generationState.targetCount.toKhmerNumber()} សំណួរថ្មី",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                when (generationState) {
                    is AiGenerationState.Generating -> {
                        if (generationState.generatedCount > 0 && generationState.targetCount > 0) {
                            LinearProgressIndicator(
                                progress = {
                                    (generationState.generatedCount.toFloat() / generationState.targetCount)
                                        .coerceIn(0f, 1f)
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(4.dp))
                            )
                        } else {
                            LinearProgressIndicator(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(4.dp))
                            )
                        }
                        Text(
                            text = "ប្រព័ន្ធកំពុងរៀបចំសំណួរថ្មីស្រឡាងដោយស្វ័យប្រវត្តិដើម្បីឱ្យតេស្តលើកនេះមិនជាន់សំណួរដដែលៗ។",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        TextButton(
                            onClick = onCancel,
                            modifier = Modifier
                                .align(Alignment.End)
                                .testTag("auto_fresh_cancel_button")
                        ) {
                            Text("បោះបង់")
                        }
                    }

                    is AiGenerationState.Error -> {
                        ErrorNoticeCard(message = generationState.message)
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = onRetry,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("auto_fresh_retry_button")
                            ) {
                                Text("សាកល្បងរៀបចំសំណួរថ្មីម្តងទៀត", fontWeight = FontWeight.Bold)
                            }
                            OutlinedButton(
                                onClick = onUseExistingQuestions,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("auto_fresh_use_existing_button")
                            ) {
                                Text("ធ្វើតេស្តសំណួរមានស្រាប់សិន")
                            }
                        }
                    }

                    AiGenerationState.Idle -> Unit
                }
            }
        }
    }
}
