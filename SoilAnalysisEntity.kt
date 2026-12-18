package com.gedion.soilintelligence.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.gedion.soilintelligence.domain.model.AgroZone
import com.gedion.soilintelligence.domain.model.SoilAnalysisReport
import com.gedion.soilintelligence.domain.model.SoilType

@Entity(tableName = "soil_analyses")
data class SoilAnalysisEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val timestampMillis: Long,
    val imagePath: String?,
    val soilTypeName: String,
    val agroZoneName: String,
    val isVisualEstimateOnly: Boolean,
    val confidenceScore: Float?,
    val ph: Double?,
    val moisturePercent: Double?,
    val nitrogenPpm: Double?,
    val phosphorusPpm: Double?,
    val potassiumPpm: Double?,
    val notes: String,
    val conditionExplanation: String,
    val recommendationsJoined: String
) {
    fun toDomain(): SoilAnalysisReport = SoilAnalysisReport(
        id = id,
        timestampMillis = timestampMillis,
        imagePath = imagePath,
        soilType = runCatching { SoilType.valueOf(soilTypeName) }.getOrDefault(SoilType.RED_NITISOL_LOAM),
        agroZone = runCatching { AgroZone.valueOf(agroZoneName) }.getOrDefault(AgroZone.MIDLAND_WEYNA_DEGA),
        isVisualEstimateOnly = isVisualEstimateOnly,
        confidenceScore = confidenceScore,
        ph = ph,
        moisturePercent = moisturePercent,
        nitrogenPpm = nitrogenPpm,
        phosphorusPpm = phosphorusPpm,
        potassiumPpm = potassiumPpm,
        notes = notes,
        conditionExplanation = conditionExplanation,
        recommendations = recommendationsJoined
            .split("\n")
            .map { it.trim() }
            .filter { it.isNotEmpty() }
    )

    companion object {
        fun fromDomain(report: SoilAnalysisReport): SoilAnalysisEntity = SoilAnalysisEntity(
            id = report.id,
            timestampMillis = report.timestampMillis,
            imagePath = report.imagePath,
            soilTypeName = report.soilType.name,
            agroZoneName = report.agroZone.name,
            isVisualEstimateOnly = report.isVisualEstimateOnly,
            confidenceScore = report.confidenceScore,
            ph = report.ph,
            moisturePercent = report.moisturePercent,
            nitrogenPpm = report.nitrogenPpm,
            phosphorusPpm = report.phosphorusPpm,
            potassiumPpm = report.potassiumPpm,
            notes = report.notes,
            conditionExplanation = report.conditionExplanation,
            recommendationsJoined = report.recommendations.joinToString("\n")
        )
    }
}
