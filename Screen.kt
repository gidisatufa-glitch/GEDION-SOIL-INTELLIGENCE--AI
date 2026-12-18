package com.gedion.soilintelligence.ui.navigation

sealed class Screen(val route: String) {
    data object Welcome : Screen("welcome")
    data object Home : Screen("home")
    data object Camera : Screen("camera")
    data object Identification : Screen("identification")
    data object Result : Screen("result")
    data object CropRecommendations : Screen("crops")
    data object FertilizerAdvice : Screen("fertilizer")
    data object History : Screen("history")
    data object Settings : Screen("settings")
    data object About : Screen("about")
}
