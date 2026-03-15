package com.lovelab.app.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lovelab.app.ui.theme.*
import com.lovelab.app.navigation.Routes

@Composable
fun HomeScreen(navController: androidx.navigation.NavController) {
    val scrollState = rememberScrollState()
    
    // Animation for the heart logo
    val heartBeat by rememberInfiniteTransition(label = "heartBeat").animateFloat(
        initialValue = 1f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "heartBeatScale"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // App Title
        Spacer(modifier = Modifier.height(32.dp))
        Text(
            text = "💝",
            style = MaterialTheme.typography.displayLarge,
            modifier = Modifier.scale(heartBeat)
        )
        Text(
            text = "Love Lab",
            style = MaterialTheme.typography.displayMedium,
            color = PinkMain,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 8.dp, bottom = 8.dp)
        )
        Text(
            text = "25+ Ways to Test Your Bond",
            style = MaterialTheme.typography.bodyMedium,
            color = TextGray,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        // Existing Special Modes (Zodiac, Future)
        SectionTitle("Standard Tests")
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            TestCard(
                title = "Zodiac Match",
                icon = "♈",
                color = PurpleMain,
                onClick = { navController.navigate("zodiac") }
            )
            TestCard(
                title = "Future Together",
                icon = "🔮",
                color = BlueMain,
                onClick = { navController.navigate("future_together") }
            )
             TestCard(
                title = "Kiss Chemistry",
                icon = "💋",
                color = RedMain,
                onClick = { navController.navigate("kiss_chemistry") }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // LOVE & CRUSH
        SectionTitle("💘 Love & Crush")
        @OptIn(ExperimentalLayoutApi::class)
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            com.lovelab.app.model.AllTestModes.filter { it.category == com.lovelab.app.model.TestCategory.LOVE_CRUSH }.forEach { mode ->
                TestCard(
                    title = mode.title,
                    icon = mode.icon,
                    color = mode.color,
                    onClick = { navController.navigate("test/${mode.id}") }
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // FUN & VIRAL
        SectionTitle("😂 Fun & Viral")
        @OptIn(ExperimentalLayoutApi::class)
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            com.lovelab.app.model.AllTestModes.filter { it.category == com.lovelab.app.model.TestCategory.FUN_VIRAL }.forEach { mode ->
                TestCard(
                    title = mode.title,
                    icon = mode.icon,
                    color = mode.color,
                    onClick = { navController.navigate("test/${mode.id}") }
                )
            }
        }
        
        Spacer(modifier = Modifier.height(40.dp))
        
        // Footer
        Text(
            text = "Made with ❤️ for fun",
            style = MaterialTheme.typography.labelMedium,
            color = TextMuted,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Text(
            text = "v1.0.0",
            style = MaterialTheme.typography.labelSmall,
            color = TextMuted,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = "Privacy Policy",
            style = MaterialTheme.typography.labelSmall,
            color = PinkMain.copy(alpha = 0.7f),
            modifier = Modifier
                .clickable { navController.navigate(Routes.PRIVACY_POLICY) }
                .padding(bottom = 16.dp)
        )
    }
}

@Composable
fun SectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        color = TextGray,
        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
        textAlign = TextAlign.Start
    )
}

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun TestCard(
    title: String,
    icon: String,
    color: Color,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .width(105.dp) // Compact for grid
            .height(110.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.15f)),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, color.copy(alpha = 0.3f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = icon, style = MaterialTheme.typography.displaySmall)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall,
                color = TextWhite,
                fontWeight = FontWeight.Bold,
                maxLines = 2,
                textAlign = TextAlign.Center,
                lineHeight = 12.sp
            )
        }
    }
}
