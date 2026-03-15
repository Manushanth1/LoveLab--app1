package com.lovelab.app.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.lovelab.app.model.getTestModeById
import com.lovelab.app.ui.components.*
import com.lovelab.app.ui.theme.*
import com.lovelab.app.util.ScoringEngine

@Composable
fun UniversalTestScreen(
    navController: NavController,
    testId: String,
    viewModel: ScoringEngine = ScoringEngine
) {
    val testMode = getTestModeById(testId)
    
    if (testMode == null) {
        // Fallback for invalid ID
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Test not found", color = TextWhite)
                androidx.compose.material3.TextButton(
                    onClick = { navController.popBackStack() }
                ) {
                    Text("Go Back", color = PinkMain)
                }
            }
        }
        return
    }

    var name1 by remember { mutableStateOf("") }
    var name2 by remember { mutableStateOf("") }
    var score by remember { mutableIntStateOf(0) }
    var showResult by remember { mutableStateOf(false) }
    var showAd by remember { mutableStateOf(false) }
    var showDetailedReport by remember { mutableStateOf(false) }

    // Dynamic Colors based on test mode
    val primaryColor = testMode.color
    val gradient = listOf(DarkBg, primaryColor.copy(alpha = 0.3f), DarkBg)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(gradient))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header
            Text(
                text = "${testMode.icon} ${testMode.title}",
                style = MaterialTheme.typography.headlineMedium,
                color = TextWhite,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 40.dp, bottom = 8.dp)
            )

            Text(
                text = testMode.description, 
                style = MaterialTheme.typography.bodyMedium,
                color = TextGray,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            // Input
            NameInputCard(
                name1 = name1,
                onName1Change = { name1 = it },
                name2 = name2,
                onName2Change = { name2 = it },
                label1 = "Name 1",
                label2 = "Name 2"
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Action Button
            if (!showResult) {
                Button(
                    onClick = {
                        if (name1.isNotEmpty() && name2.isNotEmpty()) {
                            showAd = true
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = primaryColor),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Text(
                        text = "Analyze ${testMode.title}",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Result Area
            AnimatedVisibility(
                visible = showResult,
                enter = fadeIn() + expandVertically()
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    val resultMessage = viewModel.getMessage(score, testMode.id)
                    val resGradient = listOf(primaryColor, primaryColor.copy(alpha = 0.6f))
                    
                    ResultCard(
                        score = score,
                        message = resultMessage,
                        name1 = name1,
                        name2 = name2,
                        gradientColors = resGradient
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    if (!showDetailedReport) {
                        Button(
                            onClick = { showDetailedReport = true },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.Transparent, 
                                contentColor = primaryColor
                            ),
                            border = androidx.compose.foundation.BorderStroke(1.dp, primaryColor),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("📄 View Detailed Analysis")
                        }
                    }

                    AnimatedVisibility(visible = showDetailedReport) {
                        val report = viewModel.generateDetailedReport(name1, name2, score, testMode.id)
                        DetailedReportCard(
                            report = report,
                            primaryColor = primaryColor
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    Button(
                        onClick = {
                            name1 = ""
                            name2 = ""
                            showResult = false
                            showDetailedReport = false
                            score = 0
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = DarkSurface),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Reset Test", color = TextGray)
                    }
                }
            }
        }

        // Ad Placeholder
        if (showAd) {
            AdPlaceholder(onAdComplete = {
                showAd = false
                // Use generic score for now
                score = viewModel.calculateLoveScore(name1, name2) 
                showResult = true
            })
        }
    }
}
