package com.gedion.soilintelligence.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.gedion.soilintelligence.localization.LocalAppStrings
import com.gedion.soilintelligence.ui.components.AgriculturalCard
import com.gedion.soilintelligence.ui.components.GedionTopBar

@Composable
fun AboutScreen(
    onBack: () -> Unit
) {
    val strings = LocalAppStrings.current

    Scaffold(
        topBar = {
            GedionTopBar(
                title = strings.aboutTitle,
                canNavigateBack = true,
                onNavigateBack = onBack
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                AgriculturalCard(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)) {
                    Text(
                        text = strings.appTitle,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = strings.versionValue,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item {
                AgriculturalCard {
                    Text(
                        text = strings.aboutMissionTitle,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = strings.aboutMissionBody,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            item {
                AgriculturalCard {
                    Text(
                        text = strings.aboutHonestyTitle,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = strings.aboutHonestyBody,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            item {
                AgriculturalCard {
                    Text(
                        text = strings.aboutDeviceNoteTitle,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = strings.aboutDeviceNoteBody,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}
