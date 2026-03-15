package com.lovelab.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.lovelab.app.ui.components.*
import com.lovelab.app.ui.theme.*
import com.lovelab.app.util.ScoringEngine

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CrushMeterScreen(onBack: () -> Unit) {
    var name1 by remember { mutableStateOf("") }
    var name2 by remember { mutableStateOf("") }
    var showAd by remember { mutableStateOf(false) }
    var showResult by remember { mutableStateOf(false) }
    var score by remember { mutableIntStateOf(0) }
    var message by remember { mutableStateOf("") }

    if (showAd) {
        AdPlaceholder(onAdComplete = { showAd = false; showResult = true })
        return
    }

    Scaffold(
        containerColor = DarkBg,
        topBar = {
            TopAppBar(
                title = { Text("💘 Crush Meter", color = TextWhite) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = TextWhite)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                text = "How intense is\nyour crush? 🔥",
                style = MaterialTheme.typography.headlineMedium,
                color = OrangeLight
            )

            NameInputCard(
                name1 = name1,
                name2 = name2,
                onName1Change = { name1 = it; showResult = false },
                onName2Change = { name2 = it; showResult = false },
                label1 = "Your Name",
                label2 = "Your Crush's Name",
                accentColor = OrangeMain
            )

            Button(
                onClick = {
                    if (name1.isNotBlank() && name2.isNotBlank()) {
                        score = ScoringEngine.calculateCrushScore(name1, name2)
                        message = ScoringEngine.getMessage(score, "crush")
                        showAd = true
                    }
                },
                enabled = name1.isNotBlank() && name2.isNotBlank(),
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = OrangeMain,
                    disabledContainerColor = OrangeMain.copy(alpha = 0.3f)
                )
            ) {
                Text("Measure Crush 💘", style = MaterialTheme.typography.titleMedium, color = Color.White)
            }

            if (showResult) {
                ResultCard(
                    score = score, message = message,
                    name1 = name1, name2 = name2,
                    gradientColors = GradientOrange
                )
                ShareButton(name1 = name1, name2 = name2, score = score, testName = "Crush Meter", accentColor = OrangeMain)
            }

            Spacer(Modifier.height(20.dp))
        }
    }
}
