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
fun ZodiacScreen(onBack: () -> Unit) {
    var name1 by remember { mutableStateOf("") }
    var name2 by remember { mutableStateOf("") }
    var sign1 by remember { mutableStateOf("Aries") }
    var sign2 by remember { mutableStateOf("Aries") }
    var expanded1 by remember { mutableStateOf(false) }
    var expanded2 by remember { mutableStateOf(false) }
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
                title = { Text("♈ Zodiac Match", color = TextWhite) },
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
                text = "Are the stars\non your side? ✨",
                style = MaterialTheme.typography.headlineMedium,
                color = PurpleLight
            )

            NameInputCard(
                name1 = name1,
                name2 = name2,
                onName1Change = { name1 = it; showResult = false },
                onName2Change = { name2 = it; showResult = false },
                accentColor = PurpleMain
            )

            // Zodiac selectors
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = DarkCard)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("Select Zodiac Signs", style = MaterialTheme.typography.titleMedium, color = PurpleLight)

                    // Sign 1
                    ExposedDropdownMenuBox(
                        expanded = expanded1,
                        onExpandedChange = { expanded1 = it }
                    ) {
                        OutlinedTextField(
                            value = sign1,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Your Sign") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded1) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = PurpleMain,
                                unfocusedBorderColor = TextMuted,
                                focusedLabelColor = PurpleMain,
                                focusedTextColor = TextWhite,
                                unfocusedTextColor = TextWhite
                            ),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth().menuAnchor()
                        )
                        ExposedDropdownMenu(expanded = expanded1, onDismissRequest = { expanded1 = false }) {
                            ScoringEngine.zodiacSigns.forEach { sign ->
                                DropdownMenuItem(
                                    text = { Text(sign) },
                                    onClick = { sign1 = sign; expanded1 = false; showResult = false }
                                )
                            }
                        }
                    }

                    // Sign 2
                    ExposedDropdownMenuBox(
                        expanded = expanded2,
                        onExpandedChange = { expanded2 = it }
                    ) {
                        OutlinedTextField(
                            value = sign2,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Partner's Sign") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded2) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = PurpleMain,
                                unfocusedBorderColor = TextMuted,
                                focusedLabelColor = PurpleMain,
                                focusedTextColor = TextWhite,
                                unfocusedTextColor = TextWhite
                            ),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth().menuAnchor()
                        )
                        ExposedDropdownMenu(expanded = expanded2, onDismissRequest = { expanded2 = false }) {
                            ScoringEngine.zodiacSigns.forEach { sign ->
                                DropdownMenuItem(
                                    text = { Text(sign) },
                                    onClick = { sign2 = sign; expanded2 = false; showResult = false }
                                )
                            }
                        }
                    }
                }
            }

            Button(
                onClick = {
                    if (name1.isNotBlank() && name2.isNotBlank()) {
                        score = ScoringEngine.calculateZodiacScore(name1, name2, sign1, sign2)
                        message = ScoringEngine.getMessage(score, "zodiac")
                        showAd = true
                    }
                },
                enabled = name1.isNotBlank() && name2.isNotBlank(),
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PurpleMain,
                    disabledContainerColor = PurpleMain.copy(alpha = 0.3f)
                )
            ) {
                Text("Check Stars ✨", style = MaterialTheme.typography.titleMedium, color = Color.White)
            }

            if (showResult) {
                ResultCard(
                    score = score, message = message,
                    name1 = "$name1 ($sign1)", name2 = "$name2 ($sign2)",
                    gradientColors = GradientPurple
                )
                ShareButton(name1 = name1, name2 = name2, score = score, testName = "Zodiac Match", accentColor = PurpleMain)
            }

            Spacer(Modifier.height(20.dp))
        }
    }
}
