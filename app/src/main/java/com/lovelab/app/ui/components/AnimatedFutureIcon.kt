package com.lovelab.app.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AnimatedFutureIcon(score: Int, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.size(80.dp),
        contentAlignment = Alignment.Center
    ) {
        when {
            score >= 90 -> FloatingRocket()
            score >= 75 -> PulsingPizza()
            score >= 50 -> WobblingMasks()
            else -> ShakingRollercoaster()
        }
    }
}

@Composable
private fun FloatingRocket() {
    val infiniteTransition = rememberInfiniteTransition(label = "rocket")
    
    val ty by infiniteTransition.animateFloat(
        initialValue = -10f,
        targetValue = 10f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ),
        label = "rocket_y"
    )

    Text(
        text = "🚀",
        fontSize = 60.sp,
        modifier = Modifier.graphicsLayer {
            translationY = ty
        }
    )
}

@Composable
private fun PulsingPizza() {
    val infiniteTransition = rememberInfiniteTransition(label = "pizza")
    
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.9f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pizza_scale"
    )

    Text(
        text = "🍕",
        fontSize = 60.sp,
        modifier = Modifier.graphicsLayer {
            scaleX = scale
            scaleY = scale
        }
    )
}

@Composable
private fun WobblingMasks() {
    val infiniteTransition = rememberInfiniteTransition(label = "masks")
    
    val rotation by infiniteTransition.animateFloat(
        initialValue = -15f,
        targetValue = 15f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "masks_rotation"
    )

    Text(
        text = "🎭",
        fontSize = 60.sp,
        modifier = Modifier.graphicsLayer {
            rotationZ = rotation
        }
    )
}

@Composable
private fun ShakingRollercoaster() {
    val infiniteTransition = rememberInfiniteTransition(label = "coaster")
    
    val tx by infiniteTransition.animateFloat(
        initialValue = -8f,
        targetValue = 8f,
        animationSpec = infiniteRepeatable(
            animation = tween(100, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "coaster_x"
    )

    Text(
        text = "🎢",
        fontSize = 60.sp,
        modifier = Modifier.graphicsLayer {
            translationX = tx
        }
    )
}
