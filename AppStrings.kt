package com.gedion.soilintelligence.localization

import androidx.compose.runtime.staticCompositionLocalOf
import com.gedion.soilintelligence.domain.model.AgroZone
import com.gedion.soilintelligence.domain.model.CropId
import com.gedion.soilintelligence.domain.model.SoilType

data class AppStrings(
    val appTitle: String,
    val appSubtitle: String,
    val welcomeTitle: String,
    val welcomeDescription: String,
    val selectLanguagePrompt: String,
    val continueAction: String,

    // Navigation & Home
    val navHome: String,
    val navCapture: String,
    val navHistory: String,
    val navSettings: String,
    val homeGreeting: String,
    val homeIntro: String,
    val quickCaptureTitle: String,
    val quickCaptureSubtitle: String,
    val manualEntryTitle: String,
    val manualEntrySubtitle: String,
    val cropGuideTitle: String,
    val cropGuideSubtitle: String,
    val fertilizerGuideTitle: String,
    val fertilizerGuideSubtitle: String,
    val historyCardTitle: String,
    val historyCardSubtitle: String,
    val recentAnalysesTitle: String,
    val noHistoryYet: String,
    val viewAll: String,

    // Camera Screen
    val cameraTitle: String,
    val cameraPermissionRequired: String,
    val cameraPermissionRationale: String,
    val grantPermission: String,
    val capturePhoto: String,
    val retakePhoto: String,
    val confirmPhoto: String,
    val chooseFromGallery: String,
    val useManualEntryInstead: String,
    val cameraGuidance: String,
    val cameraUnavailableError: String,

    // Soil Type Identification / Manual Entry Screen
    val identifyTitle: String,
    val capturedSampleLabel: String,
    val noPhotoManualMode: String,
    val selectSoilTypeLabel: String,
    val visualHelperHint: String,
    val agroZoneLabel: String,
    val optionalLabMeasurementsTitle: String,
    val optionalLabMeasurementsHint: String,
    val phLabel: String,
    val moistureLabel: String,
    val nitrogenLabel: String,
    val phosphorusLabel: String,
    val potassiumLabel: String,
    val notesLabel: String,
    val runAnalysisButton: String,
    val validationInvalidPh: String,

    // Results Screen
    val resultTitle: String,
    val preliminaryDemoNoticeTitle: String,
    val preliminaryDemoNoticeBody: String,
    val labSuppliedNoticeTitle: String,
    val labSuppliedNoticeBody: String,
    val identifiedSoilLabel: String,
    val confidenceLabel: String,
    val confidenceNotSupportedLabel: String,
    val measuredValuesTitle: String,
    val notMeasuredLabel: String,
    val soilConditionTitle: String,
    val practicalRecommendationsTitle: String,
    val viewCropRecommendations: String,
    val viewFertilizerAdvice: String,
    val savedToHistoryLabel: String,
    val backToHome: String,

    // Crop Recommendations Screen
    val cropsTitle: String,
    val selectZonePrompt: String,
    val cropDisclaimer: String,
    val suitabilityHigh: String,
    val suitabilityModerate: String,
    val suitabilityConditional: String,
    val whySuitableLabel: String,

    // Fertilizer & Soil Improvement Screen
    val fertilizerTitle: String,
    val fertilizerSafetyBanner: String,
    val topicCompostTitle: String,
    val topicCompostBody: String,
    val topicAcidityTitle: String,
    val topicAcidityBody: String,
    val topicMoistureTitle: String,
    val topicMoistureBody: String,
    val topicErosionTitle: String,
    val topicErosionBody: String,
    val topicRotationTitle: String,
    val topicRotationBody: String,
    val topicFertilityTitle: String,
    val topicFertilityBody: String,

    // History Screen
    val historyTitle: String,
    val historyEmptyTitle: String,
    val historyEmptyBody: String,
    val openRecord: String,
    val deleteRecord: String,
    val deleteConfirmTitle: String,
    val deleteConfirmBody: String,
    val cancel: String,
    val confirmDelete: String,

    // Settings & About
    val settingsTitle: String,
    val languageSectionTitle: String,
    val defaultZoneSectionTitle: String,
    val aboutAppItemTitle: String,
    val versionItemTitle: String,
    val versionValue: String,
    val privacyTitle: String,
    val privacyBody: String,
    val aboutTitle: String,
    val aboutMissionTitle: String,
    val aboutMissionBody: String,
    val aboutDeviceNoteTitle: String,
    val aboutDeviceNoteBody: String,
    val aboutHonestyTitle: String,
    val aboutHonestyBody: String,

    // Domain Translators
    val soilTypeName: (SoilType) -> String,
    val soilTypeCharacteristics: (SoilType) -> String,
    val agroZoneName: (AgroZone) -> String,
    val cropName: (CropId) -> String,
    val cropSummary: (CropId) -> String
)

val LocalAppStrings = staticCompositionLocalOf { StringsEn }

fun stringsForLanguage(language: AppLanguage): AppStrings = when (language) {
    AppLanguage.ENGLISH -> StringsEn
    AppLanguage.AFAAN_OROMOO -> StringsOm
    AppLanguage.AMHARIC -> StringsAm
}
