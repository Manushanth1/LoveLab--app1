package com.lovelab.app.ui.components

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.lovelab.app.ui.theme.*

@Composable
fun ResultCard(
    score: Int,
    message: String,
    name1: String,
    name2: String,
    gradientColors: List<Color> = GradientPink,
    modifier: Modifier = Modifier,
    extraContent: @Composable ColumnScope.() -> Unit = {}
) {
    val visible = remember { mutableStateOf(false) }
    LaunchedEffect(score) { visible.value = true }

    AnimatedVisibility(
        visible = visible.value,
        enter = fadeIn(tween(600)) + slideInVertically(tween(600)) { it / 3 }
    ) {
        Card(
            modifier = modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.Transparent)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        brush = Brush.linearGradient(
                            colors = gradientColors.map { it.copy(alpha = 0.15f) }
                        )
                    )
                    .clip(RoundedCornerShape(24.dp))
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Names
                    Text(
                        text = "$name1 💕 $name2",
                        style = MaterialTheme.typography.titleMedium,
                        color = TextWhite,
                        textAlign = TextAlign.Center
                    )

                    // Heart Progress
                    HeartProgressBar(
                        targetProgress = score / 100f,
                        accentColor = gradientColors[1],
                        modifier = Modifier.padding(vertical = 8.dp)
                    )

                    // Funny message
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = DarkCard.copy(alpha = 0.6f)
                        )
                    ) {
                        val parts = message.split("**")
                        val annotatedString = androidx.compose.ui.text.buildAnnotatedString {
                            parts.forEachIndexed { index, part ->
                                if (index % 2 == 1) { // Between **
                                    withStyle(androidx.compose.ui.text.SpanStyle(fontWeight = androidx.compose.ui.text.font.FontWeight.Bold, color = com.lovelab.app.ui.theme.PinkLight)) {
                                        append(part)
                                    }
                                } else {
                                    append(part)
                                }
                            }
                        }
                        
                        Text(
                            text = annotatedString,
                            style = MaterialTheme.typography.bodyLarge,
                            color = TextWhite,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(16.dp)
                        )
                    }

                    extraContent()
                }
            }
        }
    }
}
