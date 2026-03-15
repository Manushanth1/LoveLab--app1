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
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.lovelab.app.ui.components.*
import com.lovelab.app.ui.theme.*
import com.lovelab.app.util.ScoringEngine

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FutureTogetherScreen(onBack: () -> Unit) {
    var name1 by remember { mutableStateOf("") }
    var name2 by remember { mutableStateOf("") }
    var showAd by remember { mutableStateOf(false) }
    var showResult by remember { mutableStateOf(false) }
    var score by remember { mutableIntStateOf(0) }
    var message by remember { mutableStateOf("") }
    var predictions by remember { mutableStateOf(emptyList<String>()) }

    if (showAd) {
        AdPlaceholder(onAdComplete = { showAd = false; showResult = true })
        return
    }

    Scaffold(
        containerColor = DarkBg,
        topBar = {
            TopAppBar(
                title = { Text("🔮 Future Together", color = TextWhite) },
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
                text = "What does the future\nhold for you two? 🔮",
                style = MaterialTheme.typography.headlineMedium,
                color = BlueLight
            )

            NameInputCard(
                name1 = name1,
                name2 = name2,
                onName1Change = { name1 = it; showResult = false },
                onName2Change = { name2 = it; showResult = false },
                accentColor = BlueMain
            )

            Button(
                onClick = {
                    if (name1.isNotBlank() && name2.isNotBlank()) {
                        score = ScoringEngine.calculateFutureScore(name1, name2)
                        message = ScoringEngine.getMessage(score, "future")
                        predictions = ScoringEngine.getFuturePredictions(name1, name2, score)
                        showAd = true
                    }
                },
                enabled = name1.isNotBlank() && name2.isNotBlank(),
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = BlueMain,
                    disabledContainerColor = BlueMain.copy(alpha = 0.3f)
                )
            ) {
                Text("Predict Future 🔮", style = MaterialTheme.typography.titleMedium, color = Color.White)
            }

            if (showResult) {
                ResultCard(
                    score = score, message = message,
                    name1 = name1, name2 = name2,
                    gradientColors = GradientBlue
                ) {
                    // Custom Future Animation
                    Spacer(Modifier.height(16.dp))
                    AnimatedFutureIcon(score = score)
                    Spacer(Modifier.height(16.dp))

                    // Future predictions as extra content
                    Text(
                        "🌟 Your Future Timeline",
                        style = MaterialTheme.typography.titleMedium,
                        color = BlueLight
                    )
                    Spacer(Modifier.height(8.dp))
                    predictions.forEach { prediction ->
                        Card(
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = DarkCard.copy(alpha = 0.4f)
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            val parts = prediction.split("**")
                            val annotatedString = androidx.compose.ui.text.buildAnnotatedString {
                                parts.forEachIndexed { index, part ->
                                    if (index % 2 == 1) { // Between **
                                        withStyle(androidx.compose.ui.text.SpanStyle(fontWeight = androidx.compose.ui.text.font.FontWeight.Bold, color = com.lovelab.app.ui.theme.BlueMain)) {
                                            append(part)
                                        }
                                    } else {
                                        append(part)
                                    }
                                }
                            }

                            Text(
                                text = annotatedString,
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextWhite,
                                modifier = Modifier.padding(12.dp),
                                textAlign = TextAlign.Start
                            )
                        }
                        Spacer(Modifier.height(6.dp))
                    }
                }

                ShareButton(name1 = name1, name2 = name2, score = score, testName = "Future Together", accentColor = BlueMain)
            }

            Spacer(Modifier.height(20.dp))
        }
    }
}
