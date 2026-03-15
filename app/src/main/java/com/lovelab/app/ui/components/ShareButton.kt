package com.lovelab.app.ui.components

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.lovelab.app.ui.theme.*

@Composable
fun ShareButton(
    name1: String,
    name2: String,
    score: Int,
    testName: String,
    accentColor: Color = PinkMain,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    Button(
        onClick = {
            shareResult(context, name1, name2, score, testName)
        },
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = accentColor.copy(alpha = 0.2f),
            contentColor = accentColor
        )
    ) {
        Icon(
            Icons.Default.Share,
            contentDescription = "Share",
            modifier = Modifier.size(20.dp)
        )
        Spacer(Modifier.width(8.dp))
        Text(
            "Share Result",
            style = MaterialTheme.typography.labelLarge
        )
    }
}

private fun shareResult(context: Context, name1: String, name2: String, score: Int, testName: String) {
    val emoji = when {
        score >= 80 -> "🔥💕"
        score >= 60 -> "😍💖"
        score >= 40 -> "😊💛"
        else -> "😅💔"
    }
    val text = """
        |$emoji Love Lab - $testName $emoji
        |
        |$name1 ❤️ $name2
        |Compatibility: $score%
        |
        |Try it yourself! Download Love Lab 💕
    """.trimMargin()

    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, text)
    }
    context.startActivity(Intent.createChooser(intent, "Share your result"))
}
