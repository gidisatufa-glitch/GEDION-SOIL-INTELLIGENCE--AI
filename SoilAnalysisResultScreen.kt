package com.gedion.soilintelligence.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.gedion.soilintelligence.domain.model.SoilAnalysisReport
import com.gedion.soilintelligence.localization.LocalAppStrings
import com.gedion.soilintelligence.ui.components.AgriculturalCard
import com.gedion.soilintelligence.ui.components.GedionTopBar
import com.gedion.soilintelligence.ui.components.NoticeCallout
import com.gedion.soilintelligence.ui.components.formatTimestamp
import java.io.File
import java.util.Locale

@Composable
fun SoilAnalysisResultScreen(
    report: SoilAnalysisReport?,
    onBack: () -> Unit,
    onOpenCrops: () -> Unit,
    onOpenFertilizer: () -> Unit,
    onBackHome: () -> Unit
) {
    val strings = LocalAppStrings.current

    Scaffold(
        topBar = {
            GedionTopBar(
                title = strings.resultTitle,
                canNavigateBack = true,
                onNavigateBack = onBack
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        if (report == null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(strings.noHistoryYet, style = MaterialTheme.typography.bodyLarge)
                Button(onClick = onBackHome) { Text(strings.backToHome) }
            }
            return@Scaffold
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                if (report.isVisualEstimateOnly) {
                    NoticeCallout(
                        icon = Icons.Filled.WarningAmber,
                        title = strings.preliminaryDemoNoticeTitle,
                        body = strings.preliminaryDemoNoticeBody,
                        isWarning = true
                    )
                } else {
                    NoticeCallout(
                        icon = Icons.Filled.Science,
                        title = strings.labSuppliedNoticeTitle,
                        body = strings.labSuppliedNoticeBody,
                        isWarning = false
                    )
                }
            }

            if (report.imagePath != null) {
                item {
                    AsyncImage(
                        model = File(report.imagePath),
                        contentDescription = strings.capturedSampleLabel,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                            .clip(RoundedCornerShape(16.dp)),
                        contentScale = ContentScale.Crop
                    )
                }
            }

            item {
                AgriculturalCard {
                    Text(
                        text = strings.identifiedSoilLabel,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = strings.soilTypeName(report.soilType),
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "${strings.agroZoneName(report.agroZone)} · ${formatTimestamp(report.timestampMillis)}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                    Text(
                        text = strings.confidenceLabel,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = report.confidenceScore?.let { "${(it * 100).toInt()}%" }
                            ?: strings.confidenceNotSupportedLabel,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            item {
                AgriculturalCard {
                    Text(
                        text = strings.measuredValuesTitle,
                        style = MaterialTheme.typography.titleMedium
                    )
                    MetricRow(strings.phLabel, report.ph?.let { String.format(Locale.US, "%.1f", it) } ?: strings.notMeasuredLabel)
                    MetricRow(strings.moistureLabel, report.moisturePercent?.let { "${it.toInt()}%" } ?: strings.notMeasuredLabel)
                    MetricRow(strings.nitrogenLabel, report.nitrogenPpm?.let { "${it.toInt()} ppm" } ?: strings.notMeasuredLabel)
                    MetricRow(strings.phosphorusLabel, report.phosphorusPpm?.let { "${it.toInt()} ppm" } ?: strings.notMeasuredLabel)
                    MetricRow(strings.potassiumLabel, report.potassiumPpm?.let { "${it.toInt()} ppm" } ?: strings.notMeasuredLabel)
                }
            }

            item {
                AgriculturalCard {
                    Text(
                        text = strings.soilConditionTitle,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = report.conditionExplanation,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            item {
                AgriculturalCard {
                    Text(
                        text = strings.practicalRecommendationsTitle,
                        style = MaterialTheme.typography.titleMedium
                    )
                    report.recommendations.forEachIndexed { idx, rec ->
                        Text(
                            text = "${idx + 1}. $rec",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                    Text(
                        text = strings.savedToHistoryLabel,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            item {
                Button(
                    onClick = onOpenCrops,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(strings.viewCropRecommendations)
                }
            }

            item {
                OutlinedButton(
                    onClick = onOpenFertilizer,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(strings.viewFertilizerAdvice)
                }
            }

            item {
                TextButton(
                    onClick = onBackHome,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(strings.backToHome)
                }
            }
        }
    }
}

@Composable
private fun MetricRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
