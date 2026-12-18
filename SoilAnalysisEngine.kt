package com.gedion.soilintelligence.domain.analyzer

import com.gedion.soilintelligence.domain.model.AgroZone
import com.gedion.soilintelligence.domain.model.CropId
import com.gedion.soilintelligence.domain.model.CropRecommendation
import com.gedion.soilintelligence.domain.model.SoilAnalysisInput
import com.gedion.soilintelligence.domain.model.SoilAnalysisReport
import com.gedion.soilintelligence.domain.model.SoilType
import com.gedion.soilintelligence.domain.model.SuitabilityLevel
import com.gedion.soilintelligence.localization.AppStrings
import java.util.Locale

/**
 * Contract for soil analysis implementations.
 * Keeps architecture clean so a real on-device TFLite model or remote AI service
 * can replace or augment [LocalPreliminarySoilAnalyzer] without changing UI screens.
 */
interface SoilAnalyzerService {
    fun analyze(input: SoilAnalysisInput, strings: AppStrings): SoilAnalysisReport
    fun recommendCrops(
        soilType: SoilType,
        agroZone: AgroZone,
        ph: Double?,
        strings: AppStrings
    ): List<CropRecommendation>
}

class LocalPreliminarySoilAnalyzer : SoilAnalyzerService {

    override fun analyze(input: SoilAnalysisInput, strings: AppStrings): SoilAnalysisReport {
        val hasAnyLabMeasurement = listOf(
            input.ph,
            input.moisturePercent,
            input.nitrogenPpm,
            input.phosphorusPpm,
            input.potassiumPpm
        ).any { it != null }

        val explanationParts = mutableListOf(strings.soilTypeCharacteristics(input.soilType))
        val recommendations = mutableListOf<String>()

        when (input.soilType) {
            SoilType.CLAY_VERTISOL -> {
                recommendations += strings.topicErosionBody
                recommendations += "Prepare broad-bed and furrow drainage channels before heavy rains to prevent waterlogging."
            }
            SoilType.RED_NITISOL_LOAM -> {
                recommendations += strings.topicCompostBody
                recommendations += strings.topicAcidityBody
            }
            SoilType.SANDY_LOAM -> {
                recommendations += strings.topicMoistureBody
                recommendations += strings.topicCompostBody
            }
            SoilType.SILTY_LOAM -> {
                recommendations += strings.topicErosionBody
                recommendations += strings.topicRotationBody
            }
            SoilType.CLAY_LOAM -> {
                recommendations += strings.topicRotationBody
                recommendations += strings.topicFertilityBody
            }
        }

        input.ph?.let { ph ->
            when {
                ph < 5.5 -> {
                    explanationParts += "Measured pH (${String.format(Locale.US, "%.1f", ph)}) indicates acidic soil where phosphorus availability decreases."
                    recommendations += strings.topicAcidityBody
                }
                ph > 7.8 -> {
                    explanationParts += "Measured pH (${String.format(Locale.US, "%.1f", ph)}) indicates alkaline soil; micronutrients such as zinc and iron may become less available."
                    recommendations += "Incorporate well-rotted compost and organic matter gradually to buffer high soil pH."
                }
                else -> {
                    explanationParts += "Measured pH (${String.format(Locale.US, "%.1f", ph)}) falls within a favorable neutral-to-slightly-acidic range for most field crops."
                }
            }
        }

        input.moisturePercent?.let { moisture ->
            when {
                moisture < 15.0 -> {
                    explanationParts += "Measured moisture (${moisture.toInt()}%) is dry for active root uptake."
                    recommendations += strings.topicMoistureBody
                }
                moisture > 45.0 -> {
                    explanationParts += "Measured moisture (${moisture.toInt()}%) is high; ensure excess surface water can drain."
                }
                else -> {
                    explanationParts += "Measured moisture (${moisture.toInt()}%) is moderate for tillage and germination."
                }
            }
        }

        if (input.nitrogenPpm != null && input.nitrogenPpm < 20.0) {
            explanationParts += "Supplied nitrogen (${input.nitrogenPpm.toInt()} ppm) appears low."
            recommendations += strings.topicRotationBody
        }

        return SoilAnalysisReport(
            imagePath = input.imagePath,
            soilType = input.soilType,
            agroZone = input.agroZone,
            isVisualEstimateOnly = !hasAnyLabMeasurement,
            // No genuine ML inference model is connected yet, so confidenceScore stays null.
            confidenceScore = null,
            ph = input.ph,
            moisturePercent = input.moisturePercent,
            nitrogenPpm = input.nitrogenPpm,
            phosphorusPpm = input.phosphorusPpm,
            potassiumPpm = input.potassiumPpm,
            notes = input.notes,
            conditionExplanation = explanationParts.joinToString(" "),
            recommendations = recommendations.distinct()
        )
    }

    override fun recommendCrops(
        soilType: SoilType,
        agroZone: AgroZone,
        ph: Double?,
        strings: AppStrings
    ): List<CropRecommendation> {
        return CropId.entries.map { crop ->
            val suitability = evaluateSuitability(crop, soilType, agroZone, ph)
            val baseSummary = strings.cropSummary(crop)
            val zoneText = strings.agroZoneName(agroZone)
            val soilText = strings.soilTypeName(soilType)
            CropRecommendation(
                cropId = crop,
                suitability = suitability,
                reason = "$baseSummary ($zoneText · $soilText)"
            )
        }.sortedBy { it.suitability.ordinal }
    }

    private fun evaluateSuitability(
        crop: CropId,
        soilType: SoilType,
        agroZone: AgroZone,
        ph: Double?
    ): SuitabilityLevel {
        val acidicPenalty = ph != null && ph < 5.2
        return when (crop) {
            CropId.TEFF -> when {
                agroZone == AgroZone.MIDLAND_WEYNA_DEGA &&
                    (soilType == SoilType.CLAY_VERTISOL || soilType == SoilType.CLAY_LOAM || soilType == SoilType.RED_NITISOL_LOAM) ->
                    SuitabilityLevel.HIGH
                agroZone == AgroZone.HIGHLAND_DEGA && soilType != SoilType.SANDY_LOAM ->
                    SuitabilityLevel.MODERATE
                else -> SuitabilityLevel.CONDITIONAL
            }
            CropId.MAIZE -> when {
                agroZone != AgroZone.HIGHLAND_DEGA &&
                    (soilType == SoilType.RED_NITISOL_LOAM || soilType == SoilType.CLAY_LOAM || soilType == SoilType.SILTY_LOAM) &&
                    !acidicPenalty -> SuitabilityLevel.HIGH
                soilType == SoilType.SANDY_LOAM || acidicPenalty -> SuitabilityLevel.CONDITIONAL
                else -> SuitabilityLevel.MODERATE
            }
            CropId.WHEAT -> when {
                (agroZone == AgroZone.HIGHLAND_DEGA || agroZone == AgroZone.MIDLAND_WEYNA_DEGA) &&
                    (soilType == SoilType.CLAY_LOAM || soilType == SoilType.RED_NITISOL_LOAM) &&
                    !acidicPenalty -> SuitabilityLevel.HIGH
                agroZone == AgroZone.LOWLAND_KOLLA -> SuitabilityLevel.CONDITIONAL
                else -> SuitabilityLevel.MODERATE
            }
            CropId.BARLEY -> when {
                agroZone == AgroZone.HIGHLAND_DEGA -> SuitabilityLevel.HIGH
                agroZone == AgroZone.MIDLAND_WEYNA_DEGA -> SuitabilityLevel.MODERATE
                else -> SuitabilityLevel.CONDITIONAL
            }
            CropId.SORGHUM -> when {
                agroZone == AgroZone.LOWLAND_KOLLA -> SuitabilityLevel.HIGH
                agroZone == AgroZone.MIDLAND_WEYNA_DEGA -> SuitabilityLevel.MODERATE
                else -> SuitabilityLevel.CONDITIONAL
            }
            CropId.CHICKPEA -> when {
                (soilType == SoilType.CLAY_VERTISOL || soilType == SoilType.CLAY_LOAM) &&
                    agroZone != AgroZone.LOWLAND_KOLLA -> SuitabilityLevel.HIGH
                soilType == SoilType.SANDY_LOAM -> SuitabilityLevel.CONDITIONAL
                else -> SuitabilityLevel.MODERATE
            }
            CropId.BEANS -> when {
                agroZone != AgroZone.HIGHLAND_DEGA &&
                    (soilType == SoilType.RED_NITISOL_LOAM || soilType == SoilType.CLAY_LOAM || soilType == SoilType.SILTY_LOAM) ->
                    SuitabilityLevel.HIGH
                soilType == SoilType.CLAY_VERTISOL -> SuitabilityLevel.CONDITIONAL
                else -> SuitabilityLevel.MODERATE
            }
        }
    }
}
