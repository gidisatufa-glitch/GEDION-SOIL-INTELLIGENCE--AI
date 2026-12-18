package com.gedion.soilintelligence.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.gedion.soilintelligence.localization.LocalAppStrings
import com.gedion.soilintelligence.ui.components.AgriculturalCard
import com.gedion.soilintelligence.ui.components.GedionTopBar
import com.gedion.soilintelligence.ui.components.NoticeCallout

@Composable
fun FertilizerAdviceScreen(
    onBack: () -> Unit
) {
    val strings = LocalAppStrings.current

    val topics = listOf(
        strings.topicCompostTitle to strings.topicCompostBody,
        strings.topicAcidityTitle to strings.topicAcidityBody,
        strings.topicMoistureTitle to strings.topicMoistureBody,
        strings.topicErosionTitle to strings.topicErosionBody,
        strings.topicRotationTitle to strings.topicRotationBody,
        strings.topicFertilityTitle to strings.topicFertilityBody
    )

    Scaffold(
        topBar = {
            GedionTopBar(
                title = strings.fertilizerTitle,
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
                    icon = Icons.Filled.WarningAmber,
                    title = strings.fertilizerTitle,
                    body = strings.fertilizerSafetyBanner,
                    isWarning = true
                )
            }

            items(topics) { (title, body) ->
                AgriculturalCard {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = body,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}
