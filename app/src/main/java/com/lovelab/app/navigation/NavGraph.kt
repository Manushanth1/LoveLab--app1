package com.lovelab.app.navigation

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.lovelab.app.ui.screens.*

object Routes {
    const val HOME = "home"
    const val LOVE_CALCULATOR = "love_calculator"
    const val ZODIAC = "zodiac"
    const val CRUSH_METER = "crush_meter"
    const val KISS_CHEMISTRY = "kiss_chemistry"
    const val FUTURE_TOGETHER = "future_together"
    const val PRIVACY_POLICY = "privacy_policy"
}

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME,
        enterTransition = {
            slideInHorizontally(tween(350)) { it } + fadeIn(tween(350))
        },
        exitTransition = {
            slideOutHorizontally(tween(350)) { -it / 3 } + fadeOut(tween(200))
        },
        popEnterTransition = {
            slideInHorizontally(tween(350)) { -it / 3 } + fadeIn(tween(350))
        },
        popExitTransition = {
            slideOutHorizontally(tween(350)) { it } + fadeOut(tween(200))
        }
    ) {
        composable(Routes.HOME) {
            HomeScreen(navController)
        }
        
        composable(
            route = "test/{testId}",
            arguments = listOf(androidx.navigation.navArgument("testId") { type = androidx.navigation.NavType.StringType })
        ) { backStackEntry ->
            val testId = backStackEntry.arguments?.getString("testId") ?: return@composable
            UniversalTestScreen(navController, testId)
        }

        composable(Routes.LOVE_CALCULATOR) {
            LoveCalculatorScreen(onBack = { navController.popBackStack() })
        }

        composable(Routes.ZODIAC) {
            ZodiacScreen(onBack = { navController.popBackStack() })
        }

        composable(Routes.CRUSH_METER) {
            CrushMeterScreen(onBack = { navController.popBackStack() })
        }

        composable(Routes.KISS_CHEMISTRY) {
            KissChemistryScreen(onBack = { navController.popBackStack() })
        }

        composable(Routes.FUTURE_TOGETHER) {
            FutureTogetherScreen(onBack = { navController.popBackStack() })
        }

        composable(Routes.PRIVACY_POLICY) {
            PrivacyPolicyScreen(onBack = { navController.popBackStack() })
        }
    }
}
