package com.gedion.soilintelligence.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.gedion.soilintelligence.domain.model.AgroZone
import com.gedion.soilintelligence.domain.model.SoilAnalysisInput
import com.gedion.soilintelligence.domain.model.SoilType
import com.gedion.soilintelligence.localization.LocalAppStrings
import com.gedion.soilintelligence.ui.components.AgriculturalCard
import com.gedion.soilintelligence.ui.components.GedionTopBar
import java.io.File

@Composable
fun SoilIdentificationScreen(
    imagePath: String?,
    defaultZone: AgroZone,
    onBack: () -> Unit,
    onSubmit: (SoilAnalysisInput) -> Unit
) {
    val strings = LocalAppStrings.current

    var selectedSoilType by remember { mutableStateOf(SoilType.RED_NITISOL_LOAM) }
    var selectedZone by remember { mutableStateOf(defaultZone) }
    var phText by remember { mutableStateOf("") }
    var moistureText by remember { mutableStateOf("") }
    var nitrogenText by remember { mutableStateOf("") }
    var phosphorusText by remember { mutableStateOf("") }
    var potassiumText by remember { mutableStateOf("") }
    var notesText by remember { mutableStateOf("") }
    var phError by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            GedionTopBar(
                title = strings.identifyTitle,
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
            if (imagePath != null) {
                item {
                    AgriculturalCard {
                        Text(
                            text = strings.capturedSampleLabel,
                            style = MaterialTheme.typography.titleMedium
                        )
                        AsyncImage(
                            model = File(imagePath),
                            contentDescription = strings.capturedSampleLabel,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp)
                                .clip(RoundedCornerShape(12.dp)),
                            contentScale = ContentScale.Crop
                        )
                    }
                }
            } else {
                item {
                    AgriculturalCard(containerColor = MaterialTheme.colorScheme.surfaceVariant) {
                        Text(
                            text = strings.noPhotoManualMode,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            item {
                AgriculturalCard {
                    Text(
                        text = strings.selectSoilTypeLabel,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = strings.visualHelperHint,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    SoilType.entries.forEach { soil ->
                        val isSelected = soil == selectedSoilType
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedSoilType = soil },
                            shape = RoundedCornerShape(12.dp),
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
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                RadioButton(
                                    selected = isSelected,
                                    onClick = { selectedSoilType = soil }
                                )
                                Column {
                                    Text(
                                        text = strings.soilTypeName(soil),
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text(
                                        text = strings.soilTypeCharacteristics(soil),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item {
                AgriculturalCard {
                    Text(
                        text = strings.agroZoneLabel,
                        style = MaterialTheme.typography.titleMedium
                    )
                    AgroZone.entries.forEach { zone ->
                        val isSelected = zone == selectedZone
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedZone = zone }
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = isSelected,
                                onClick = { selectedZone = zone }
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
                AgriculturalCard {
                    Text(
                        text = strings.optionalLabMeasurementsTitle,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = strings.optionalLabMeasurementsHint,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    OutlinedTextField(
                        value = phText,
                        onValueChange = {
                            phText = it
                            phError = null
                        },
                        label = { Text(strings.phLabel) },
                        isError = phError != null,
                        supportingText = phError?.let { msg -> { Text(msg) } },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = moistureText,
                        onValueChange = { moistureText = it },
                        label = { Text(strings.moistureLabel) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = nitrogenText,
                        onValueChange = { nitrogenText = it },
                        label = { Text(strings.nitrogenLabel) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = phosphorusText,
                        onValueChange = { phosphorusText = it },
                        label = { Text(strings.phosphorusLabel) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = potassiumText,
                        onValueChange = { potassiumText = it },
                        label = { Text(strings.potassiumLabel) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = notesText,
                        onValueChange = { notesText = it },
                        label = { Text(strings.notesLabel) },
                        minLines = 2,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            item {
                Button(
                    onClick = {
                        val parsedPh = phText.trim().takeIf { it.isNotEmpty() }?.toDoubleOrNull()
                        if (phText.trim().isNotEmpty() && (parsedPh == null || parsedPh < 3.0 || parsedPh > 10.0)) {
                            phError = strings.validationInvalidPh
                            return@Button
                        }
                        onSubmit(
                            SoilAnalysisInput(
                                imagePath = imagePath,
                                soilType = selectedSoilType,
                                agroZone = selectedZone,
                                ph = parsedPh,
                                moisturePercent = moistureText.trim().toDoubleOrNull(),
                                nitrogenPpm = nitrogenText.trim().toDoubleOrNull(),
                                phosphorusPpm = phosphorusText.trim().toDoubleOrNull(),
                                potassiumPpm = potassiumText.trim().toDoubleOrNull(),
                                notes = notesText.trim()
                            )
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        text = strings.runAnalysisButton,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}
