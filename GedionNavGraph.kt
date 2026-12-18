package com.gedion.soilintelligence.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.gedion.soilintelligence.localization.LocalAppStrings
import com.gedion.soilintelligence.ui.screens.AboutScreen
import com.gedion.soilintelligence.ui.screens.AnalysisHistoryScreen
import com.gedion.soilintelligence.ui.screens.CameraCaptureScreen
import com.gedion.soilintelligence.ui.screens.CropRecommendationsScreen
import com.gedion.soilintelligence.ui.screens.FertilizerAdviceScreen
import com.gedion.soilintelligence.ui.screens.HomeScreen
import com.gedion.soilintelligence.ui.screens.SettingsScreen
import com.gedion.soilintelligence.ui.screens.SoilAnalysisResultScreen
import com.gedion.soilintelligence.ui.screens.SoilIdentificationScreen
import com.gedion.soilintelligence.ui.screens.WelcomeLanguageScreen
import com.gedion.soilintelligence.ui.viewmodel.SoilViewModel

@Composable
fun GedionNavGraph(
    navController: NavHostController,
    viewModel: SoilViewModel,
    startDestination: String
) {
    val strings = LocalAppStrings.current
    val language by viewModel.language.collectAsStateWithLifecycle()
    val defaultZone by viewModel.defaultZone.collectAsStateWithLifecycle()
    val history by viewModel.history.collectAsStateWithLifecycle()
    val capturedImagePath by viewModel.capturedImagePath.collectAsStateWithLifecycle()
    val activeReport by viewModel.activeReport.collectAsStateWithLifecycle()
    val selectedCropZone by viewModel.selectedCropZone.collectAsStateWithLifecycle()

    val navigateBottom: (String) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(Screen.Home.route) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Welcome.route) {
            WelcomeLanguageScreen(
                selectedLanguage = language,
                onLanguageSelected = { viewModel.setLanguage(it) },
                onContinue = {
                    viewModel.completeWelcome()
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Welcome.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Home.route) {
            HomeScreen(
                recentRecords = history,
                onOpenCamera = { navController.navigate(Screen.Camera.route) },
                onOpenManualEntry = {
                    viewModel.setCapturedImagePath(null)
                    navController.navigate(Screen.Identification.route)
                },
                onOpenCrops = { navController.navigate(Screen.CropRecommendations.route) },
                onOpenFertilizer = { navController.navigate(Screen.FertilizerAdvice.route) },
                onOpenHistory = { navController.navigate(Screen.History.route) },
                onOpenAbout = { navController.navigate(Screen.About.route) },
                onOpenReport = { report ->
                    viewModel.openReport(report)
                    navController.navigate(Screen.Result.route)
                },
                onNavigateBottom = navigateBottom
            )
        }

        composable(Screen.Camera.route) {
            CameraCaptureScreen(
                onBack = { navController.popBackStack() },
                onPhotoConfirmed = { path ->
                    viewModel.setCapturedImagePath(path)
                    navController.navigate(Screen.Identification.route)
                },
                onUseManualEntry = {
                    viewModel.setCapturedImagePath(null)
                    navController.navigate(Screen.Identification.route)
                }
            )
        }

        composable(Screen.Identification.route) {
            SoilIdentificationScreen(
                imagePath = capturedImagePath,
                defaultZone = defaultZone,
                onBack = { navController.popBackStack() },
                onSubmit = { input ->
                    viewModel.runAndSaveAnalysis(input, strings) {
                        navController.navigate(Screen.Result.route) {
                            popUpTo(Screen.Home.route)
                        }
                    }
                }
            )
        }

        composable(Screen.Result.route) {
            SoilAnalysisResultScreen(
                report = activeReport,
                onBack = { navController.popBackStack() },
                onOpenCrops = { navController.navigate(Screen.CropRecommendations.route) },
                onOpenFertilizer = { navController.navigate(Screen.FertilizerAdvice.route) },
                onBackHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.CropRecommendations.route) {
            CropRecommendationsScreen(
                selectedZone = selectedCropZone,
                recommendations = viewModel.getCropRecommendations(strings),
                onZoneSelected = { viewModel.setCropZone(it) },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.FertilizerAdvice.route) {
            FertilizerAdviceScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.History.route) {
            AnalysisHistoryScreen(
                records = history,
                onOpenRecord = { report ->
                    viewModel.openReport(report)
                    navController.navigate(Screen.Result.route)
                },
                onDeleteRecord = { viewModel.deleteReport(it) },
                onBack = { navController.popBackStack() },
                onNavigateBottom = navigateBottom
            )
        }

        composable(Screen.Settings.route) {
            SettingsScreen(
                selectedLanguage = language,
                defaultZone = defaultZone,
                onLanguageSelected = { viewModel.setLanguage(it) },
                onDefaultZoneSelected = { viewModel.setDefaultZone(it) },
                onOpenAbout = { navController.navigate(Screen.About.route) },
                onBack = { navController.popBackStack() },
                onNavigateBottom = navigateBottom
            )
        }

        composable(Screen.About.route) {
            AboutScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
