package com.gedion.soilintelligence

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.gedion.soilintelligence.localization.LocalAppStrings
import com.gedion.soilintelligence.localization.stringsForLanguage
import com.gedion.soilintelligence.ui.navigation.GedionNavGraph
import com.gedion.soilintelligence.ui.navigation.Screen
import com.gedion.soilintelligence.ui.theme.GedionSoilTheme
import com.gedion.soilintelligence.ui.viewmodel.SoilViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: SoilViewModel = viewModel()
            val language by viewModel.language.collectAsStateWithLifecycle()
            val onboardingDone by viewModel.onboardingDone.collectAsStateWithLifecycle()
            val strings = stringsForLanguage(language)

            CompositionLocalProvider(LocalAppStrings provides strings) {
                GedionSoilTheme {
                    onboardingDone?.let { isDone ->
                        val navController = rememberNavController()
                        GedionNavGraph(
                            navController = navController,
                            viewModel = viewModel,
                            startDestination = if (isDone) Screen.Home.route else Screen.Welcome.route
                        )
                    }
                }
            }
        }
    }
}
