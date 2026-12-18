package com.gedion.soilintelligence.domain.model

enum class SoilType {
    CLAY_VERTISOL,
    RED_NITISOL_LOAM,
    SANDY_LOAM,
    SILTY_LOAM,
    CLAY_LOAM
}

enum class AgroZone {
    HIGHLAND_DEGA,
    MIDLAND_WEYNA_DEGA,
    LOWLAND_KOLLA
}

enum class CropId {
    TEFF,
    MAIZE,
    WHEAT,
    BARLEY,
    SORGHUM,
    CHICKPEA,
    BEANS
}

enum class SuitabilityLevel {
    HIGH,
    MODERATE,
    CONDITIONAL
}

data class SoilAnalysisInput(
    val imagePath: String? = null,
    val soilType: SoilType = SoilType.RED_NITISOL_LOAM,
    val agroZone: AgroZone = AgroZone.MIDLAND_WEYNA_DEGA,
    val ph: Double? = null,
    val moisturePercent: Double? = null,
    val nitrogenPpm: Double? = null,
    val phosphorusPpm: Double? = null,
    val potassiumPpm: Double? = null,
    val notes: String = ""
)

data class SoilAnalysisReport(
    val id: Long = 0L,
    val timestampMillis: Long = System.currentTimeMillis(),
    val imagePath: String? = null,
    val soilType: SoilType,
    val agroZone: AgroZone,
    val isVisualEstimateOnly: Boolean,
    val confidenceScore: Float?, // Null unless a real AI inference model produced it
    val ph: Double?,
    val moisturePercent: Double?,
    val nitrogenPpm: Double?,
    val phosphorusPpm: Double?,
    val potassiumPpm: Double?,
    val notes: String,
    val conditionExplanation: String,
    val recommendations: List<String>
)

data class CropRecommendation(
    val cropId: CropId,
    val suitability: SuitabilityLevel,
    val reason: String
)
