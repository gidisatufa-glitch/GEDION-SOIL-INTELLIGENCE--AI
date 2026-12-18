# GEDION SOIL INTELLIGENCE AI (Android Native Project)

- **Package Name:** `com.gedion.soilintelligence`
- **Minimum SDK:** API 26 (Android 8.0 Oreo)
- **Target / Compile SDK:** API 35 (Android 15)
- **Target Device Optimization:** Samsung Galaxy A06 (720x1600 PLS LCD, portrait-locked, lightweight Compose layouts, offline Room + DataStore storage)

## Included Architecture & Libraries

1. **Jetpack Compose + Material 3:** Green agricultural theme (`ui/theme/`) with high outdoor contrast and large touch targets.
2. **Navigation Compose:** All 10 screens wired in `GedionNavGraph.kt`.
3. **CameraX:** `CameraCaptureScreen.kt` with runtime `CAMERA` permission handling, live preview, retake/confirm review, local `filesDir/soil_samples/` storage, and manual entry fallback.
4. **Localization (EN / OM / AM):** English, Afaan Oromoo, and Amharic persisted across restarts via DataStore (`UserPreferencesRepository.kt`).
5. **Local Storage (Room):** `SoilDatabase`, `SoilAnalysisDao`, and `SoilAnalysisEntity` persist analysis history offline.
6. **Pluggable Analyzer Interface:** `SoilAnalyzerService` separates visual preliminary estimates from user-supplied laboratory values and is ready for future on-device TFLite or remote AI vision integration.

## Opening in Android Studio

1. Open the `android-app/` folder in Android Studio (Ladybug or newer).
2. Let Gradle sync dependencies (JDK 17).
3. Connect a Samsung Galaxy A06 (or Android 8.0+ device/emulator) and click **Run**.
