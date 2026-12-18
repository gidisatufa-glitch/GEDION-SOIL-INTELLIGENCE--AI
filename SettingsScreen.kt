package com.gedion.soilintelligence.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.gedion.soilintelligence.domain.model.AgroZone
import com.gedion.soilintelligence.localization.AppLanguage
import com.gedion.soilintelligence.localization.LocalAppStrings
import com.gedion.soilintelligence.ui.components.AgriculturalCard
import com.gedion.soilintelligence.ui.components.GedionBottomBar
import com.gedion.soilintelligence.ui.components.GedionTopBar
import com.gedion.soilintelligence.ui.navigation.Screen

@Composable
fun SettingsScreen(
    selectedLanguage: AppLanguage,
    defaultZone: AgroZone,
    onLanguageSelected: (AppLanguage) -> Unit,
    onDefaultZoneSelected: (AgroZone) -> Unit,
    onOpenAbout: () -> Unit,
    onBack: () -> Unit,
    onNavigateBottom: (String) -> Unit
) {
    val strings = LocalAppStrings.current

    Scaffold(
        topBar = {
            GedionTopBar(
                title = strings.settingsTitle,
                canNavigateBack = true,
                onNavigateBack = onBack
            )
        },
        bottomBar = {
            GedionBottomBar(
                currentRoute = Screen.Settings.route,
                onNavigate = onNavigateBottom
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
                AgriculturalCard {
                    Text(
                        text = strings.languageSectionTitle,
                        style = MaterialTheme.typography.titleMedium
                    )
                    AppLanguage.entries.forEach { lang ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onLanguageSelected(lang) }
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = lang == selectedLanguage,
                                onClick = { onLanguageSelected(lang) }
                            )
                            Text(
                                text = lang.nativeName,
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    }
                }
            }

            item {
                AgriculturalCard {
                    Text(
                        text = strings.defaultZoneSectionTitle,
                        style = MaterialTheme.typography.titleMedium
                    )
                    AgroZone.entries.forEach { zone ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onDefaultZoneSelected(zone) }
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = zone == defaultZone,
                                onClick = { onDefaultZoneSelected(zone) }
                            )
                            Text(
                                text = strings.agroZoneName(zone),
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    }
                }
            }

            item {
                AgriculturalCard(
                    modifier = Modifier.clickable(onClick = onOpenAbout)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = strings.aboutAppItemTitle,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = null
                        )
                    }
                }
            }

            item {
                AgriculturalCard {
                    Text(
                        text = strings.versionItemTitle,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = strings.versionValue,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item {
                AgriculturalCard {
                    Text(
                        text = strings.privacyTitle,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = strings.privacyBody,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
