package com.gedion.soilintelligence.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.gedion.soilintelligence.domain.model.AgroZone
import com.gedion.soilintelligence.domain.model.CropRecommendation
import com.gedion.soilintelligence.domain.model.SuitabilityLevel
import com.gedion.soilintelligence.localization.LocalAppStrings
import com.gedion.soilintelligence.ui.components.AgriculturalCard
import com.gedion.soilintelligence.ui.components.GedionTopBar
import com.gedion.soilintelligence.ui.components.NoticeCallout
import com.gedion.soilintelligence.ui.theme.WarningAmber

@Composable
fun CropRecommendationsScreen(
    selectedZone: AgroZone,
    recommendations: List<CropRecommendation>,
    onZoneSelected: (AgroZone) -> Unit,
    onBack: () -> Unit
) {
    val strings = LocalAppStrings.current

    Scaffold(
        topBar = {
            GedionTopBar(
                title = strings.cropsTitle,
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
                NoticeCallout(
                    icon = Icons.Filled.Info,
                    title = strings.cropsTitle,
                    body = strings.cropDisclaimer,
                    isWarning = false
                )
            }

            item {
                AgriculturalCard {
                    Text(
                        text = strings.selectZonePrompt,
                        style = MaterialTheme.typography.titleMedium
                    )
                    AgroZone.entries.forEach { zone ->
                        val isSelected = zone == selectedZone
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onZoneSelected(zone) },
                            shape = RoundedCornerShape(10.dp),
                            color = if (isSelected) {
                                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                            } else {
                                MaterialTheme.colorScheme.surface
                            },
                            border = BorderStroke(
                                1.dp,
                                if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                            )
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = isSelected,
                                    onClick = { onZoneSelected(zone) }
                                )
                                Text(
                                    text = strings.agroZoneName(zone),
                                    style = MaterialTheme.typography.bodyLarge
                                )
                            }
                        }
                    }
                }
            }

            items(recommendations, key = { it.cropId.name }) { item ->
                val suitabilityLabel = when (item.suitability) {
                    SuitabilityLevel.HIGH -> strings.suitabilityHigh
                    SuitabilityLevel.MODERATE -> strings.suitabilityModerate
                    SuitabilityLevel.CONDITIONAL -> strings.suitabilityConditional
                }
                val suitabilityColor = when (item.suitability) {
                    SuitabilityLevel.HIGH -> MaterialTheme.colorScheme.primary
                    SuitabilityLevel.MODERATE -> MaterialTheme.colorScheme.secondary
                    SuitabilityLevel.CONDITIONAL -> WarningAmber
                }

                AgriculturalCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = strings.cropName(item.cropId),
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = suitabilityLabel,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = suitabilityColor
                        )
                    }
                    Text(
                        text = strings.whySuitableLabel,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = item.reason,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}
