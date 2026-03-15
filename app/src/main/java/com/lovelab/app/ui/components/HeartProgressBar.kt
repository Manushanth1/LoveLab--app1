package com.lovelab.app.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.*
import androidx.compose.ui.unit.dp
import com.lovelab.app.ui.theme.*
import kotlin.math.*

@Composable
fun HeartProgressBar(
    targetProgress: Float,
    modifier: Modifier = Modifier,
    animate: Boolean = true,
    accentColor: Color = PinkMain
) {
    val progress by animateFloatAsState(
        targetValue = if (animate) targetProgress else 0f,
        animationSpec = tween(durationMillis = 2000, easing = FastOutSlowInEasing),
        label = "heartProgress"
    )

    val pulseScale by rememberInfiniteTransition(label = "pulse").animateFloat(
        initialValue = 1f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseScale"
    )

    val glowAlpha by rememberInfiniteTransition(label = "glow").animateFloat(
        initialValue = 0.3f,
        targetValue = 0.7f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glowAlpha"
    )

    val currentScale = if (progress >= targetProgress && animate) pulseScale else 1f
    val percentage = (progress * 100).toInt()

    Box(
        modifier = modifier.size(200.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val scale = currentScale

            // Glow effect
            if (progress > 0.5f) {
                drawHeartShape(
                    width = w, height = h,
                    scale = scale * 1.15f,
                    color = accentColor.copy(alpha = glowAlpha * 0.3f)
                )
            }

            // Background heart (dark outline)
            drawHeartShape(
                width = w, height = h,
                scale = scale,
                color = DarkCardLight
            )

            // Filled heart with clipping
            clipRect(
                top = h * (1f - progress),
                bottom = h
            ) {
                drawHeartShape(
                    width = w, height = h,
                    scale = scale,
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            accentColor.copy(alpha = 0.7f),
                            accentColor,
                            accentColor.copy(red = accentColor.red * 0.8f)
                        )
                    )
                )
            }
        }

        // Percentage text
        Text(
            text = "$percentage%",
            style = MaterialTheme.typography.displayMedium,
            color = if (progress > 0.4f) Color.White else TextGray
        )
    }
}

private fun DrawScope.drawHeartShape(
    width: Float,
    height: Float,
    scale: Float,
    color: Color? = null,
    brush: Brush? = null
) {
    val path = Path().apply {
        val cx = width / 2
        val cy = height / 2
        val s = scale * 0.42f

        moveTo(cx, cy + height * s * 0.4f)

        // Left curve
        cubicTo(
            cx - width * s * 0.6f, cy + height * s * 0.1f,
            cx - width * s * 0.6f, cy - height * s * 0.35f,
            cx, cy - height * s * 0.15f
        )

        // Right curve
        cubicTo(
            cx + width * s * 0.6f, cy - height * s * 0.35f,
            cx + width * s * 0.6f, cy + height * s * 0.1f,
            cx, cy + height * s * 0.4f
        )

        close()
    }

    if (brush != null) {
        drawPath(path, brush = brush)
    } else if (color != null) {
        drawPath(path, color = color)
    }
}
