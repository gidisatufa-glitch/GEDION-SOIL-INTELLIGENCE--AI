package com.gedion.soilintelligence.localization

import com.gedion.soilintelligence.domain.model.AgroZone
import com.gedion.soilintelligence.domain.model.CropId
import com.gedion.soilintelligence.domain.model.SoilType

val StringsEn = AppStrings(
    appTitle = "GEDION SOIL INTELLIGENCE AI",
    appSubtitle = "Practical Soil Diagnostics & Crop Advisory",
    welcomeTitle = "Welcome to Gedion Soil Intelligence AI",
    welcomeDescription = "Understand your soil characteristics, document field samples, explore crop suitability, and apply sustainable soil care practices.",
    selectLanguagePrompt = "Choose your preferred language",
    continueAction = "Continue to Home",

    navHome = "Home",
    navCapture = "Capture",
    navHistory = "History",
    navSettings = "Settings",
    homeGreeting = "Field Soil Workspace",
    homeIntro = "Capture a soil sample photo or enter field and laboratory measurements to generate a structured soil advisory.",
    quickCaptureTitle = "Capture Soil Sample",
    quickCaptureSubtitle = "Use CameraX to photograph soil or enter manually",
    manualEntryTitle = "Manual Soil Entry",
    manualEntrySubtitle = "Enter soil type, pH, moisture, and N-P-K values",
    cropGuideTitle = "Crop Recommendations",
    cropGuideSubtitle = "Check suitability for Teff, Maize, Wheat, and more",
    fertilizerGuideTitle = "Fertilizer & Soil Care",
    fertilizerGuideSubtitle = "Compost, liming, moisture, and erosion guidance",
    historyCardTitle = "Saved Analyses",
    historyCardSubtitle = "Review or manage local soil records",
    recentAnalysesTitle = "Recent Soil Records",
    noHistoryYet = "No saved analyses yet. Start by capturing a soil sample or entering field observations.",
    viewAll = "View all",

    cameraTitle = "Soil Image Capture",
    cameraPermissionRequired = "Camera Access Needed",
    cameraPermissionRationale = "Camera access lets you photograph soil samples directly in the field. If you prefer, you can skip the camera and enter soil details manually.",
    grantPermission = "Allow Camera",
    capturePhoto = "Take Soil Photo",
    retakePhoto = "Retake",
    confirmPhoto = "Use This Photo",
    chooseFromGallery = "Choose Photo from Gallery",
    useManualEntryInstead = "Enter Soil Details Manually",
    cameraGuidance = "Hold the phone 20-30 cm above freshly exposed topsoil in natural daylight.",
    cameraUnavailableError = "Camera could not start on this device. Please use manual soil entry below.",

    identifyTitle = "Soil Identification & Measurements",
    capturedSampleLabel = "Captured Field Sample",
    noPhotoManualMode = "Manual Entry Mode (No photograph attached)",
    selectSoilTypeLabel = "Observed or Estimated Soil Type",
    visualHelperHint = "Select the soil texture that best matches the sample in hand or photo.",
    agroZoneLabel = "Agricultural Zone",
    optionalLabMeasurementsTitle = "Optional Laboratory or Field Kit Values",
    optionalLabMeasurementsHint = "Only enter values you actually measured. Leave blank if unknown—do not guess.",
    phLabel = "Soil pH (0.0 - 14.0)",
    moistureLabel = "Moisture (%)",
    nitrogenLabel = "Nitrogen N (mg/kg or ppm)",
    phosphorusLabel = "Phosphorus P (mg/kg or ppm)",
    potassiumLabel = "Potassium K (mg/kg or ppm)",
    notesLabel = "Field Notes (optional)",
    runAnalysisButton = "Generate Soil Report",
    validationInvalidPh = "Please enter a valid pH between 3.0 and 10.0.",

    resultTitle = "Soil Analysis Result",
    preliminaryDemoNoticeTitle = "Preliminary Visual / Demo Assessment",
    preliminaryDemoNoticeBody = "No live AI vision model or laboratory sensor is attached to this build. A photograph alone cannot accurately determine pH, moisture, or N-P-K nutrients. Treat visual classification as a preliminary reference until verified by a lab test.",
    labSuppliedNoticeTitle = "Includes User-Supplied Measurements",
    labSuppliedNoticeBody = "Chemical and moisture metrics shown below reflect values you entered from field kits or laboratory reports, combined with general soil management guidance.",
    identifiedSoilLabel = "Soil Classification",
    confidenceLabel = "Model Confidence",
    confidenceNotSupportedLabel = "N/A (On-device preliminary mode; no live AI vision model connected)",
    measuredValuesTitle = "Supplied Field / Lab Measurements",
    notMeasuredLabel = "Not measured",
    soilConditionTitle = "Soil Condition Explanation",
    practicalRecommendationsTitle = "Practical Soil Improvement Actions",
    viewCropRecommendations = "View Crop Recommendations",
    viewFertilizerAdvice = "Fertilizer & Soil Improvement",
    savedToHistoryLabel = "Saved locally to device history",
    backToHome = "Back to Home",

    cropsTitle = "Crop Recommendations",
    selectZonePrompt = "Select Agricultural Zone",
    cropDisclaimer = "Advisory only: suitability depends on seasonal rainfall, seed variety, elevation, and local agronomy practices. Results are not guaranteed yields.",
    suitabilityHigh = "Well Suited",
    suitabilityModerate = "Moderately Suited",
    suitabilityConditional = "Needs Management",
    whySuitableLabel = "Agronomic Rationale",

    fertilizerTitle = "Fertilizer & Soil Improvement",
    fertilizerSafetyBanner = "Without verified laboratory NPK and pH tests, exact fertilizer application rates (kg/ha) are intentionally omitted. Consult your local agricultural extension office before applying synthetic fertilizers.",
    topicCompostTitle = "Organic Fertilizers & Compost",
    topicCompostBody = "Well-decomposed farmyard manure, green manure, and crop-residue compost build soil organic matter, improve crumb structure, and support beneficial soil microbes across all soil types.",
    topicAcidityTitle = "Soil Acidity & Agricultural Liming",
    topicAcidityBody = "When lab testing confirms acidic soil (pH below 5.5), crops struggle to absorb phosphorus and root growth slows. Applying agricultural lime based on soil test buffer pH helps restore nutrient availability.",
    topicMoistureTitle = "Soil Moisture Management",
    topicMoistureBody = "Use surface mulching with straw or dry leaves to reduce evaporation, and incorporate organic matter to improve water infiltration in clay soils and water retention in sandy soils.",
    topicErosionTitle = "Erosion Prevention",
    topicErosionBody = "On sloped farmland, combine contour plowing, grass strips, stone bunds, and cover crops to keep fertile topsoil in place during heavy seasonal rains.",
    topicRotationTitle = "Crop Rotation",
    topicRotationBody = "Rotate cereals (Teff, Maize, Wheat, Sorghum, Barley) with nitrogen-fixing legumes (Chickpea, Common Beans) every season to interrupt pest cycles and replenish soil nitrogen naturally.",
    topicFertilityTitle = "Long-Term Soil Fertility Improvement",
    topicFertilityBody = "Combine minimum tillage where suitable, residue retention, legume intercropping, and periodic soil laboratory testing every 2 to 3 years to track real nutrient trends.",

    historyTitle = "Analysis History",
    historyEmptyTitle = "No Saved Records",
    historyEmptyBody = "Your saved soil photographs and field analyses will appear here for offline review.",
    openRecord = "Open",
    deleteRecord = "Delete",
    deleteConfirmTitle = "Delete Soil Record?",
    deleteConfirmBody = "This will remove the saved analysis record from local device storage.",
    cancel = "Cancel",
    confirmDelete = "Delete",

    settingsTitle = "Settings",
    languageSectionTitle = "Application Language",
    defaultZoneSectionTitle = "Default Agricultural Zone",
    aboutAppItemTitle = "About Gedion Soil Intelligence AI",
    versionItemTitle = "Application Version",
    versionValue = "1.0.0 (Android 8.0+ / Galaxy A06 Ready)",
    privacyTitle = "Privacy & Data Storage",
    privacyBody = "All soil photographs, measurements, and analysis history are stored locally on your device. Nothing is uploaded without your explicit action.",

    aboutTitle = "About the Application",
    aboutMissionTitle = "Purpose & Agricultural Focus",
    aboutMissionBody = "GEDION SOIL INTELLIGENCE AI assists farmers, extension workers, and agronomists with structured soil observation, honest preliminary diagnostics, crop matching, and sustainable soil stewardship.",
    aboutDeviceNoteTitle = "Device Optimization",
    aboutDeviceNoteBody = "Designed with lightweight Compose layouts, clean contrast for outdoor sunlight, and offline Room storage, optimized for Samsung Galaxy A06 and Android 8.0+ smartphones.",
    aboutHonestyTitle = "Scientific Honesty Standard",
    aboutHonestyBody = "Camera images alone cannot measure soil pH, nitrogen, phosphorus, or potassium. The app clearly separates preliminary visual observations from real laboratory measurements and leaves exact fertilizer dosages to certified soil testing.",

    soilTypeName = { type ->
        when (type) {
            SoilType.CLAY_VERTISOL -> "Black Clay (Vertisol)"
            SoilType.RED_NITISOL_LOAM -> "Reddish Loam (Nitisol)"
            SoilType.SANDY_LOAM -> "Sandy Loam"
            SoilType.SILTY_LOAM -> "Silty Loam"
            SoilType.CLAY_LOAM -> "Clay Loam"
        }
    },
    soilTypeCharacteristics = { type ->
        when (type) {
            SoilType.CLAY_VERTISOL -> "Dark, sticky when wet, forms deep cracks when dry; high water-holding capacity but needs drainage."
            SoilType.RED_NITISOL_LOAM -> "Deep reddish-brown, crumbly structure, good drainage; often mildly acidic and responsive to organic matter."
            SoilType.SANDY_LOAM -> "Gritty texture, drains rapidly, warms quickly; dries out fast and benefits strongly from compost and mulch."
            SoilType.SILTY_LOAM -> "Smooth, floury feel, holds moisture fairly well, prone to surface crusting and water erosion on slopes."
            SoilType.CLAY_LOAM -> "Balanced mix of clay, silt, and sand; strong nutrient retention and good workability when moisture is moderate."
        }
    },
    agroZoneName = { zone ->
        when (zone) {
            AgroZone.HIGHLAND_DEGA -> "Highland (Dega · >2,300m)"
            AgroZone.MIDLAND_WEYNA_DEGA -> "Mid-Altitude (Weyna Dega · 1,500–2,300m)"
            AgroZone.LOWLAND_KOLLA -> "Semi-Arid Lowland (Kolla · <1,500m)"
        }
    },
    cropName = { crop ->
        when (crop) {
            CropId.TEFF -> "Teff"
            CropId.MAIZE -> "Maize"
            CropId.WHEAT -> "Wheat"
            CropId.BARLEY -> "Barley"
            CropId.SORGHUM -> "Sorghum"
            CropId.CHICKPEA -> "Chickpea"
            CropId.BEANS -> "Common Beans"
        }
    },
    cropSummary = { crop ->
        when (crop) {
            CropId.TEFF -> "Adaptable cereal valued on both Vertisols and well-prepared loams; requires fine seedbed preparation."
            CropId.MAIZE -> "High-demand warm-season cereal thriving in deep, fertile, well-drained loam soils with steady moisture."
            CropId.WHEAT -> "Cool-to-moderate highland cereal suited to well-drained loams and clay loams with balanced pH."
            CropId.BARLEY -> "Hardy highland grain tolerant of cooler temperatures and moderate soil moisture stress."
            CropId.SORGHUM -> "Drought-resilient cereal suited to warmer lowlands and sandy-to-clay loam soils."
            CropId.CHICKPEA -> "Nitrogen-fixing legume often planted on residual moisture in black clay (Vertisol) or clay loam soils."
            CropId.BEANS -> "Fast-maturing legume ideal for crop rotation and improving soil nitrogen on well-drained loams."
        }
    }
)
