package com.lovelab.app.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lovelab.app.ui.theme.*
import com.lovelab.app.util.ScoringEngine

@Composable
fun DetailedReportCard(
    report: ScoringEngine.CompatibilityReport,
    primaryColor: Color
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = DarkSurface),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            primaryColor.copy(alpha = 0.1f),
                            Color.Transparent
                        )
                    )
                )
                .padding(20.dp)
        ) {
            // Header
            Text(
                text = "📋 Compatibility Analysis",
                style = MaterialTheme.typography.titleLarge,
                color = TextWhite,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            Text(
                text = report.overallIndexTitle,
                style = MaterialTheme.typography.titleMedium,
                color = primaryColor,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            // Analysis Sections
            ReportSection("⚗️ Chemistry", report.chemistryScore)
            ReportSection("❤️ Emotional Sync", report.emotionalSync)
            ReportSection("🏡 Future Stability", report.futureStability)

            Divider(
                modifier = Modifier.padding(vertical = 16.dp),
                color = TextGray.copy(alpha = 0.2f)
            )

            // Strengths
            Text(
                text = "✨ Key Strengths",
                style = MaterialTheme.typography.titleMedium,
                color = Gold,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            report.strengthPoints.forEach { point ->
                BulletPoint(text = point, icon = "✓", color = GreenSuccess)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Risks
            Text(
                text = "⚠️ Risk Areas",
                style = MaterialTheme.typography.titleMedium,
                color = RedMain,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            report.riskAreas.forEach { point ->
                BulletPoint(text = point, icon = "!", color = RedMain)
            }

            Divider(
                modifier = Modifier.padding(vertical = 16.dp),
                color = TextGray.copy(alpha = 0.2f)
            )

            // Advice
            Text(
                text = "💡 Expert Advice",
                style = MaterialTheme.typography.titleMedium,
                color = TextWhite,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Text(
                text = report.personalizedAdvice,
                style = MaterialTheme.typography.bodyMedium,
                color = TextGray,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Fun Prediction Box
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = primaryColor.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(12.dp)
                    )
                    .border(1.dp, primaryColor.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                    .padding(16.dp)
            ) {
                Column {
                    Text(
                        text = "🔮 Future Prediction",
                        style = MaterialTheme.typography.labelMedium,
                        color = primaryColor,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = report.funPrediction,
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextWhite,
                        fontStyle = FontStyle.Italic
                    )
                }
            }
        }
    }
}

@Composable
fun ReportSection(title: String, content: String) {
    Column(modifier = Modifier.padding(bottom = 16.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            color = TextWhite,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Text(
            text = content,
            style = MaterialTheme.typography.bodySmall,
            color = TextGray,
            lineHeight = 18.sp
        )
    }
}

@Composable
fun BulletPoint(text: String, icon: String, color: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = icon,
            color = color,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(end = 8.dp)
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = TextGray
        )
    }
}
