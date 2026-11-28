package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Biotech
import androidx.compose.material.icons.filled.ChildCare
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Dns
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Medication
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.model.CambodiaMinistry
import com.example.data.model.ExamCategory
import com.example.data.model.HealthSpecialty
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.KhmerGold
import com.example.ui.theme.WrongRed
import com.google.firebase.Timestamp
import java.text.SimpleDateFormat
import java.util.Locale

fun categoryIcon(category: ExamCategory): ImageVector = when (category) {
    ExamCategory.GENERAL_KNOWLEDGE -> Icons.Filled.AccountBalance
    ExamCategory.CIVIL_SERVICE_LAW -> Icons.Filled.Gavel
    ExamCategory.ADMINISTRATION -> Icons.Filled.Description
    ExamCategory.LOGIC_IQ -> Icons.Filled.Psychology
    ExamCategory.DIGITAL_GOV -> Icons.Filled.Dns
    ExamCategory.ENGLISH -> Icons.Filled.Translate
}

fun categoryAccentColor(category: ExamCategory): Color = when (category) {
    ExamCategory.GENERAL_KNOWLEDGE -> Color(0xFF1D4E89)
    ExamCategory.CIVIL_SERVICE_LAW -> Color(0xFF8F2D2D)
    ExamCategory.ADMINISTRATION -> Color(0xFFB5801D)
    ExamCategory.LOGIC_IQ -> Color(0xFF5B3A8C)
    ExamCategory.DIGITAL_GOV -> Color(0xFF0E6F73)
    ExamCategory.ENGLISH -> Color(0xFF236B43)
}

fun ministryIcon(ministry: CambodiaMinistry): ImageVector = when (ministry) {
    CambodiaMinistry.MCS -> Icons.Filled.Badge
    CambodiaMinistry.MOH -> Icons.Filled.LocalHospital
}

fun ministryAccentColor(ministry: CambodiaMinistry): Color = when (ministry) {
    CambodiaMinistry.MCS -> Color(0xFF1A3A6B)
    CambodiaMinistry.MOH -> Color(0xFF0E7C66)
}

fun healthSpecialtyIcon(specialty: HealthSpecialty): ImageVector = when (specialty) {
    HealthSpecialty.MEDICINE -> Icons.Filled.MedicalServices
    HealthSpecialty.NURSING -> Icons.Filled.HealthAndSafety
    HealthSpecialty.MIDWIFERY -> Icons.Filled.ChildCare
    HealthSpecialty.PHARMACY -> Icons.Filled.Medication
    HealthSpecialty.LABORATORY -> Icons.Filled.Biotech
    HealthSpecialty.PUBLIC_HEALTH -> Icons.Filled.Public
    HealthSpecialty.PROFESSIONAL_ETHICS -> Icons.Filled.VerifiedUser
}

fun healthSpecialtyAccentColor(specialty: HealthSpecialty): Color = when (specialty) {
    HealthSpecialty.MEDICINE -> Color(0xFF0E7C66)
    HealthSpecialty.NURSING -> Color(0xFF1565C0)
    HealthSpecialty.MIDWIFERY -> Color(0xFFAD1457)
    HealthSpecialty.PHARMACY -> Color(0xFF6A1B9A)
    HealthSpecialty.LABORATORY -> Color(0xFF00838F)
    HealthSpecialty.PUBLIC_HEALTH -> Color(0xFF2E7D32)
    HealthSpecialty.PROFESSIONAL_ETHICS -> Color(0xFFC27803)
}

fun String.toEnglishDigits(): String {
    var hasKhmerDigit = false
    for (ch in this) {
        if (ch in '០'..'៩') {
            hasKhmerDigit = true
            break
        }
    }
    if (!hasKhmerDigit) return this
    val sb = StringBuilder(length)
    for (ch in this) {
        if (ch in '០'..'៩') {
            sb.append(('0'.code + (ch.code - '០'.code)).toChar())
        } else {
            sb.append(ch)
        }
    }
    return sb.toString()
}

fun String.toKhmerDigits(): String = toEnglishDigits()

fun Int.toKhmerNumber(withGrouping: Boolean = false): String = if (withGrouping) {
    String.format(Locale.US, "%,d", this)
} else {
    this.toString()
}

fun khmerOptionLetter(index: Int): String = when (index) {
    0 -> "ក"
    1 -> "ខ"
    2 -> "គ"
    3 -> "ឃ"
    else -> (index + 1).toString()
}

fun formatTimerMmSs(totalSeconds: Int): String {
    val safe = totalSeconds.coerceAtLeast(0)
    val mins = safe / 60
    val secs = safe % 60
    return String.format(Locale.US, "%02d:%02d", mins, secs)
}

fun formatDurationReadableKh(totalSeconds: Int): String {
    val safe = totalSeconds.coerceAtLeast(0)
    val mins = safe / 60
    val secs = safe % 60
    return when {
        mins == 0 -> "$secs វិនាទី"
        secs == 0 -> "$mins នាទី"
        else -> "$mins នាទី $secs វិនាទី"
    }
}

fun formatTimestampDate(timestamp: Timestamp?): String {
    val date = (timestamp ?: Timestamp.now()).toDate()
    val formatter = SimpleDateFormat("dd MMM yyyy • HH:mm", Locale.getDefault())
    return formatter.format(date).toEnglishDigits()
}

@Composable
fun ScoreRingGauge(
    scorePercent: Int,
    passed: Boolean,
    modifier: Modifier = Modifier
) {
    val animatedSweep by animateFloatAsState(
        targetValue = (scorePercent.coerceIn(0, 100) / 100f) * 360f,
        animationSpec = tween(durationMillis = 850),
        label = "score_ring_sweep"
    )
    val trackColor = MaterialTheme.colorScheme.surfaceVariant
    val progressColor = if (passed) CorrectGreen else WrongRed

    Box(
        modifier = modifier.size(164.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokePx = 14.dp.toPx()
            val inset = strokePx / 2f
            val arcSize = Size(size.width - strokePx, size.height - strokePx)
            val topLeft = Offset(inset, inset)
            drawArc(
                color = trackColor,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = strokePx, cap = StrokeCap.Round)
            )
            drawArc(
                color = progressColor,
                startAngle = -90f,
                sweepAngle = animatedSweep,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = strokePx, cap = StrokeCap.Round)
            )
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "${scorePercent.toKhmerNumber()}%",
                style = MaterialTheme.typography.displaySmall,
                color = progressColor,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = if (passed) "ជាប់ស្តង់ដារ" else "ត្រូវហ្វឹកហាត់បន្ថែម",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun SectionHeaderRow(
    title: String,
    actionLabel: String? = null,
    onActionClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
            fontWeight = FontWeight.Bold
        )
        if (actionLabel != null && onActionClick != null) {
            TextButton(onClick = onActionClick) {
                Text(
                    text = actionLabel,
                    style = MaterialTheme.typography.labelLarge,
                    color = KhmerGold
                )
            }
        }
    }
}

@Composable
fun EmptyStateCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    actionLabel: String? = null,
    onActionClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .padding(14.dp)
                        .size(32.dp)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            if (actionLabel != null && onActionClick != null) {
                Spacer(modifier = Modifier.height(18.dp))
                Button(onClick = onActionClick) {
                    Text(actionLabel)
                }
            }
        }
    }
}

@Composable
fun ErrorNoticeCard(
    message: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.ErrorOutline,
                contentDescription = "កំហុស",
                tint = MaterialTheme.colorScheme.onErrorContainer
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onErrorContainer
            )
        }
    }
}
