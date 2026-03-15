package com.lovelab.app.model

import androidx.compose.ui.graphics.Color
import com.lovelab.app.ui.theme.*

enum class TestCategory {
    LOVE_CRUSH,
    FUN_VIRAL,
    SPECIAL // For existing specialized tests like Zodiac
}

data class TestMode(
    val id: String,
    val title: String,
    val icon: String,
    val color: Color,
    val category: TestCategory,
    val isHighScoreGood: Boolean = true, // True = 100% is best, False = 100% is worst (e.g. Toxic)
    val description: String = "Enter two names to detect compatibility!"
)

val AllTestModes = listOf(
    // 💘 LOVE / CRUSH STYLE
    TestMode("love_calc", "Love Calculator", "💘", PinkMain, TestCategory.LOVE_CRUSH),
    TestMode("crush_calc", "Crush Calculator", "🥰", PinkLight, TestCategory.LOVE_CRUSH),
    TestMode("secret_crush", "Secret Crush Detector", "🤫", PurpleMain, TestCategory.LOVE_CRUSH),
    TestMode("onesided", "One-Sided Love Meter", "💔", OrangeMain, TestCategory.LOVE_CRUSH, isHighScoreGood = false),
    TestMode("first_sight", "Love at First Sight", "👀", RedMain, TestCategory.LOVE_CRUSH),
    TestMode("best_couple", "Best Couple Match %", "👩‍❤️‍👨", BlueMain, TestCategory.LOVE_CRUSH),
    TestMode("soulmate", "Soulmate Probability", "🧘", PurpleDark, TestCategory.LOVE_CRUSH),
    TestMode("husband_wife", "Future Spouse Predictor", "💍", PinkDark, TestCategory.LOVE_CRUSH),
    TestMode("truelove_timepass", "True Love or Timepass?", "⏳", OrangeDark, TestCategory.LOVE_CRUSH),
    TestMode("friendzone", "Friend Zone Risk Meter", "🛑", RedDark, TestCategory.LOVE_CRUSH, isHighScoreGood = false),
    TestMode("marriage", "Marriage Compatibility", "💒", BlueMain, TestCategory.LOVE_CRUSH),

    // 😂 FUN / VIRAL STYLE
    TestMode("breakup", "Breakup Probability", "💔", RedMain, TestCategory.FUN_VIRAL, isHighScoreGood = false),
    TestMode("cheating", "Cheating Risk Analyzer", "🤥", OrangeMain, TestCategory.FUN_VIRAL, isHighScoreGood = false),
    TestMode("toxic", "Toxic Relationship Checker", "☢️", PurpleMain, TestCategory.FUN_VIRAL, isHighScoreGood = false),
    TestMode("loyalty", "Loyalty Score Test", "🐕", BlueMain, TestCategory.FUN_VIRAL),
    TestMode("wholovesmore", "Who Loves More?", "⚖️", PinkMain, TestCategory.FUN_VIRAL),
    TestMode("jealousy", "Jealousy Level Detector", "😒", OrangeDark, TestCategory.FUN_VIRAL, isHighScoreGood = false),
    TestMode("drama", "Drama Level Meter", "🎭", PinkDark, TestCategory.FUN_VIRAL, isHighScoreGood = false),
    TestMode("proposal", "Proposal Success Rate", "💎", BlueDark, TestCategory.FUN_VIRAL),
    TestMode("ex_back", "Ex Comeback Chance", "🔙", PurpleDark, TestCategory.FUN_VIRAL, isHighScoreGood = false),
    TestMode("college", "College Love Analyzer", "🎓", PinkLight, TestCategory.FUN_VIRAL)
)

fun getTestModeById(id: String): TestMode? {
    return AllTestModes.find { it.id == id }
}
