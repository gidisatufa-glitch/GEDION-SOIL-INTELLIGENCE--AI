package com.gedion.soilintelligence.localization

import com.gedion.soilintelligence.domain.model.AgroZone
import com.gedion.soilintelligence.domain.model.CropId
import com.gedion.soilintelligence.domain.model.SoilType

val StringsAm = AppStrings(
    appTitle = "GEDION SOIL INTELLIGENCE AI",
    appSubtitle = "ብልህ የአፈር ምርመራ እና የሰብል ምክር",
    welcomeTitle = "እንኳን ወደ ጌዲዮን የአፈር ኢንተለጀንስ AI በደህና መጡ",
    welcomeDescription = "የአፈርዎን ባህሪ ይረዱ፣ የማሳ ናሙናዎችን ይመዝግቡ፣ ተስማሚ ሰብሎችን ይለዩ እና ተግባራዊ የአፈር እንክብካቤ ምክር ያግኙ።",
    selectLanguagePrompt = "የሚጠቀሙበትን ቋንቋ ይምረጡ",
    continueAction = "ወደ መነሻ ገጽ ቀጥል",

    navHome = "መነሻ",
    navCapture = "ካሜራ",
    navHistory = "ታሪክ",
    navSettings = "ቅንብር",
    homeGreeting = "የማሳ አፈር የሥራ ቦታ",
    homeIntro = "የአፈር ምክር ለማግኘት የአፈር ናሙና ፎቶ ያንሱ ወይም የማሳና የላቦራቶሪ መለኪያዎችን በእጅ ያስገቡ።",
    quickCaptureTitle = "የአፈር ናሙና ፎቶ አንሳ",
    quickCaptureSubtitle = "በCameraX ፎቶ ያንሱ ወይም በእጅ ያስገቡ",
    manualEntryTitle = "የአፈር መረጃ በእጅ አስገባ",
    manualEntrySubtitle = "የአፈር ዓይነት፣ pH፣ እርጥበት እና N-P-K ያስገቡ",
    cropGuideTitle = "የሰብል ምክሮች",
    cropGuideSubtitle = "ለጤፍ፣ በቆሎ፣ ስንዴ እና ሌሎች ሰብሎች ተስማሚነትን ይመልከቱ",
    fertilizerGuideTitle = "ማዳበሪያ እና የአፈር ማሻሻያ",
    fertilizerGuideSubtitle = "ኮምፖስት፣ ኖራ፣ የእርጥበት እና የአፈር መሸርሸር መከላከያ",
    historyCardTitle = "የተቀመጡ ምርመራዎች",
    historyCardSubtitle = "በስልክዎ ላይ የተቀመጡ የአፈር መዝገቦችን ይመልከቱ",
    recentAnalysesTitle = "የቅርብ ጊዜ የአፈር መዝገቦች",
    noHistoryYet = "እስካሁን የተቀመጠ ምርመራ የለም። የአፈር ፎቶ በማንሳት ወይም መረጃ በማስገባት ይጀምሩ።",
    viewAll = "ሁሉንም ይመልከቱ",

    cameraTitle = "የአፈር ፎቶ ማንሻ",
    cameraPermissionRequired = "የካሜራ ፈቃድ ያስፈልጋል",
    cameraPermissionRationale = "የካሜራ ፈቃድ በማሳ ላይ የአፈር ናሙናዎችን ፎቶ ለማንሳት ይጠቅማል። ካልፈለጉ ካሜራውን አልፈው የአፈር መረጃ በእጅ ማስገባት ይችላሉ።",
    grantPermission = "ካሜራ ፍቀድ",
    capturePhoto = "የአፈር ፎቶ አንሳ",
    retakePhoto = "እንደገና አንሳ",
    confirmPhoto = "ይህን ፎቶ ተጠቀም",
    chooseFromGallery = "ከማህደር ፎቶ ምረጥ",
    useManualEntryInstead = "መረጃውን በእጅ አስገባ",
    cameraGuidance = "በተፈጥሮ የቀን ብርሃን ከላይኛው አፈር 20-30 ሴ.ሜ ከፍ አድርገው ያንሱ።",
    cameraUnavailableError = "በዚህ ስልክ ላይ ካሜራው መጀመር አልቻለም። እባክዎ ከታች በእጅ መረጃ ያስገቡ።",

    identifyTitle = "የአፈር ዓይነት መለያ እና መለኪያዎች",
    capturedSampleLabel = "የተነሳ የማሳ ናሙና",
    noPhotoManualMode = "በእጅ የማስገቢያ ሁነታ (ፎቶ አልተያያዘም)",
    selectSoilTypeLabel = "የታየ ወይም የተገመተ የአፈር ዓይነት",
    visualHelperHint = "በእጅዎ ካለው ወይም በፎቶው ላይ ካለው አፈር ጋር የሚመሳሰለውን ይምረጡ።",
    agroZoneLabel = "የግብርና ሥነ-ምህዳር ዞን",
    optionalLabMeasurementsTitle = "የላቦራቶሪ ወይም የማሳ መለኪያዎች (አማራጭ)",
    optionalLabMeasurementsHint = "በእርግጥ የለኩትን እሴት ብቻ ያስገቡ። ካልታወቀ ባዶ ይተዉት።",
    phLabel = "የአፈር pH (0.0 - 14.0)",
    moistureLabel = "የአፈር እርጥበት (%)",
    nitrogenLabel = "ናይትሮጅን N (mg/kg ወይም ppm)",
    phosphorusLabel = "ፎስፈረስ P (mg/kg ወይም ppm)",
    potassiumLabel = "ፖታሲየም K (mg/kg ወይም ppm)",
    notesLabel = "የማሳ ማስታወሻ (አማራጭ)",
    runAnalysisButton = "የአፈር ሪፖርት አዘጋጅ",
    validationInvalidPh = "እባክዎ ከ3.0 እስከ 10.0 ያለ ትክክለኛ pH ያስገቡ።",

    resultTitle = "የአፈር ምርመራ ውጤት",
    preliminaryDemoNoticeTitle = "የመጀመሪያ የእይታ ግምት / ማሳያ",
    preliminaryDemoNoticeBody = "በዚህ ስሪት ላይ ቀጥተኛ የAI እይታ ሞዴል ወይም የላቦራቶሪ መሣሪያ አልተገናኘም። ፎቶ ብቻ የአፈር pH፣ እርጥበት ወይም N-P-K ንጥረ ነገሮችን በትክክል መለካት አይችልም። በላቦራቶሪ እስኪረጋገጥ ድረስ እንደ መነሻ ግምት ይጠቀሙበት።",
    labSuppliedNoticeTitle = "በተጠቃሚ የገቡ መለኪያዎችን ያካትታል",
    labSuppliedNoticeBody = "ከታች የቀረቡት የኬሚካል እና የእርጥበት መለኪያዎች እርስዎ ከማሳ መሳሪያ ወይም ከላቦራቶሪ ሪፖርት ያስገቧቸውን እሴቶች ያንጸባርቃሉ።",
    identifiedSoilLabel = "የአፈር ዓይነት ምደባ",
    confidenceLabel = "የሞዴል እርግጠኝነት",
    confidenceNotSupportedLabel = "አይገኝም (የመጀመሪያ ደረጃ የስልክ ሁነታ፤ ቀጥተኛ AI ሞዴል አልተገናኘም)",
    measuredValuesTitle = "የገቡ የማሳ / የላቦራቶሪ መለኪያዎች",
    notMeasuredLabel = "አልተለካም",
    soilConditionTitle = "የአፈር ሁኔታ ማብራሪያ",
    practicalRecommendationsTitle = "ተግባራዊ የአፈር ማሻሻያ እርምጃዎች",
    viewCropRecommendations = "የሰብል ምክሮችን ይመልከቱ",
    viewFertilizerAdvice = "ማዳበሪያ እና የአፈር እንክብካቤ",
    savedToHistoryLabel = "በስልኩ ታሪክ ውስጥ ተቀምጧል",
    backToHome = "ወደ መነሻ ተመለስ",

    cropsTitle = "የሰብል ምክሮች",
    selectZonePrompt = "የግብርና ዞን ይምረጡ",
    cropDisclaimer = "ምክር ብቻ፡ የሰብል ተስማሚነት በወቅታዊ ዝናብ፣ በዘር ዝርያ፣ በከፍታ እና በአካባቢው የግብርና አሠራር ላይ የተመሠረተ ነው። የተረጋገጠ ምርት አይደለም።",
    suitabilityHigh = "በጣም ተስማሚ",
    suitabilityModerate = "በመጠኑ ተስማሚ",
    suitabilityConditional = "እንክብካቤ ይፈልጋል",
    whySuitableLabel = "የግብርና ምክንያት",

    fertilizerTitle = "ማዳበሪያ እና የአፈር ማሻሻያ",
    fertilizerSafetyBanner = "የተረጋገጠ የላቦራቶሪ NPK እና pH ምርመራ ከሌለ ትክክለኛ የማዳበሪያ መጠን (ኪ.ግ/ሄክታር) አይገለጽም። ሰው ሰራሽ ማዳበሪያ ከመጠቀምዎ በፊት የአካባቢውን የግብርና ባለሙያ ያማክሩ።",
    topicCompostTitle = "የተፈጥሮ ማዳበሪያ እና ኮምፖስት",
    topicCompostBody = "በደንብ የበሰበሰ ፍግ፣ አረንጓዴ ማዳበሪያ እና የሰብል ተረፈ ምርት ኮምፖስት የአፈር ኦርጋኒክ ቁስን ይጨምራሉ፣ የአፈር አወቃቀርን ያሻሽላሉ እንዲሁም ጠቃሚ ረቂቅ ተሕዋስያንን ያበረታታሉ።",
    topicAcidityTitle = "የአፈር አሲዳማነት እና የኖራ አጠቃቀም",
    topicAcidityBody = "የላቦራቶሪ ምርመራ አሲዳማ አፈር (pH ከ5.5 በታች) ሲያሳይ ሰብሎች ፎስፈረስን መውሰድ ይቸገራሉ። በምርመራው መሠረት የግብርና ኖራ መጨመር የንጥረ ነገር ተደራሽነትን ይመልሳል።",
    topicMoistureTitle = "የአፈር እርጥበት አስተዳደር",
    topicMoistureBody = "በገለባ ወይም በደረቅ ቅጠል አፈሩን መሸፈን (mulching) ትነትን ይቀንሳል፤ ኦርጋኒክ ቁስ መጨመር ደግሞ በሸክላ አፈር ውስጥ ውሃ እንዲገባ እና በአሸዋማ አፈር ውስጥ እንዲቆይ ይረዳል።",
    topicErosionTitle = "የአፈር መሸርሸርን መከላከል",
    topicErosionBody = "ተዳፋት መሬት ላይ አግድም ማረስን፣ የሳር ድንበሮችን፣ የድንጋይ እርከኖችን እና አፈር ሸፋኝ ሰብሎችን በማቀናጀት በከባድ ዝናብ ወቅት ለም አፈርን ይጠብቁ።",
    topicRotationTitle = "የሰብል ፈረቃ",
    topicRotationBody = "የብርዕና አገዳ ሰብሎችን (ጤፍ፣ በቆሎ፣ ስንዴ፣ ማሽላ፣ ገብስ) ናይትሮጅን ከሚያመርቱ ጥራጥሬዎች (ሽምብራ፣ ቦሎቄ) ጋር በየወቅቱ በማፈራረቅ የአፈር ናይትሮጅንን በተፈጥሮ ይመልሱ።",
    topicFertilityTitle = "የረጅም ጊዜ የአፈር ለምነት ማሻሻያ",
    topicFertilityBody = "ተገቢ የሆነ አነስተኛ እርሻን፣ የሰብል ተረፈ ምርትን ማሳ ላይ ማቆየትን፣ የጥራጥሬ ሰብሎችን ማቀላቀልን እና በየ2-3 ዓመቱ የላቦራቶሪ ምርመራ ማድረግን ያዋህዱ።",

    historyTitle = "የምርመራ ታሪክ",
    historyEmptyTitle = "የተቀመጠ መዝገብ የለም",
    historyEmptyBody = "የተቀመጡ የአፈር ፎቶዎች እና የማሳ ምርመራዎች ከመስመር ውጭ ለመመልከት እዚህ ይታያሉ።",
    openRecord = "ክፈት",
    deleteRecord = "ሰርዝ",
    deleteConfirmTitle = "የአፈር መዝገብ ይሰረዝ?",
    deleteConfirmBody = "ይህ የተቀመጠውን የምርመራ መዝገብ ከስልኩ ማህደረ ትውስታ ያስወግዳል።",
    cancel = "ተው",
    confirmDelete = "ሰርዝ",

    settingsTitle = "ቅንብሮች",
    languageSectionTitle = "የመተግበሪያው ቋንቋ",
    defaultZoneSectionTitle = "ነባሪ የግብርና ዞን",
    aboutAppItemTitle = "ስለ ጌዲዮን የአፈር ኢንተለጀንስ AI",
    versionItemTitle = "የመተግበሪያው ሥሪት",
    versionValue = "1.0.0 (ለAndroid 8.0+ / Galaxy A06 የተመቻቸ)",
    privacyTitle = "ግላዊነት እና የውሂብ አቀማመጥ",
    privacyBody = "ሁሉም የአፈር ፎቶዎች፣ መለኪያዎች እና የምርመራ ታሪክ በስልክዎ ላይ ብቻ ይቀመጣሉ። ያለእርስዎ ፈቃድ ወደ ውጭ አይላኩም።",

    aboutTitle = "ስለ መተግበሪያው",
    aboutMissionTitle = "ዓላማ እና የግብርና ትኩረት",
    aboutMissionBody = "GEDION SOIL INTELLIGENCE AI ገበሬዎችን እና የግብርና ባለሙያዎችን በተደራጀ የአፈር ምልከታ፣ በግልጽ የመጀመሪያ ደረጃ ግምት፣ በሰብል ምርጫ እና በዘላቂ የአፈር እንክብካቤ ያግዛል።",
    aboutDeviceNoteTitle = "የስልክ ተስማሚነት",
    aboutDeviceNoteBody = "ቀላል Jetpack Compose ገጾችን፣ በፀሐይ ብርሃን የሚነበብ ንፅፅርን እና ከመስመር ውጭ Room ማህደረ ትውስታን በመጠቀም ለSamsung Galaxy A06 እና Android 8.0+ የተመቻቸ ነው።",
    aboutHonestyTitle = "የሳይንሳዊ ታማኝነት መርህ",
    aboutHonestyBody = "የካሜራ ፎቶ ብቻ የአፈር pH፣ ናይትሮጅን፣ ፎስፈረስ ወይም ፖታሲየም መለካት አይችልም። መተግበሪያው የእይታ ግምቶችን ከትክክለኛ የላቦራቶሪ መለኪያዎች በግልጽ ይለያል።",

    soilTypeName = { type ->
        when (type) {
            SoilType.CLAY_VERTISOL -> "ጥቁር ሸክላ አፈር (Vertisol)"
            SoilType.RED_NITISOL_LOAM -> "ቀይ ለም አፈር (Nitisol)"
            SoilType.SANDY_LOAM -> "አሸዋማ ለም አፈር (Sandy Loam)"
            SoilType.SILTY_LOAM -> "ለስላሳ ደለል አፈር (Silty Loam)"
            SoilType.CLAY_LOAM -> "ሸክላማ ለም አፈር (Clay Loam)"
        }
    },
    soilTypeCharacteristics = { type ->
        when (type) {
            SoilType.CLAY_VERTISOL -> "ጥቁር፣ ሲርጥብ የሚያጣብቅ፣ ሲደርቅ የሚሰነጠቅ፤ ብዙ ውሃ ይይዛል ነገር ግን ማፋሰሻ ይፈልጋል።"
            SoilType.RED_NITISOL_LOAM -> "ጥልቅ ቀይ-ቡናማ፣ ፍርፍር ያለ፣ ውሃ በደንብ የሚያሳልፍ፤ ብዙ ጊዜ በመጠኑ አሲዳማ ሲሆን ለኮምፖስት ጥሩ ምላሽ ይሰጣል።"
            SoilType.SANDY_LOAM -> "አሸዋማ ቅንጣቶች ያሉት፣ ውሃ በፍጥነት የሚያሳልፍ፤ ቶሎ ስለሚደርቅ ኮምፖስት እና ሽፋን በእጅጉ ይፈልጋል።"
            SoilType.SILTY_LOAM -> "ለስላሳ እና ዱቄት መሰል፣ እርጥበት በደንብ ይይዛል ነገር ግን ተዳፋት ላይ ለውሃ መሸርሸር ተጋላጭ ነው።"
            SoilType.CLAY_LOAM -> "የሸክላ፣ የደለል እና የአሸዋ ሚዛናዊ ድብልቅ፤ ንጥረ ነገር በደንብ ይይዛል እና እርጥበቱ መካከለኛ ሲሆን ለማረስ ቀላል ነው።"
        }
    },
    agroZoneName = { zone ->
        when (zone) {
            AgroZone.HIGHLAND_DEGA -> "ደጋ (>2,300 ሜትር)"
            AgroZone.MIDLAND_WEYNA_DEGA -> "ወይና ደጋ (1,500–2,300 ሜትር)"
            AgroZone.LOWLAND_KOLLA -> "ቆላ (<1,500 ሜትር)"
        }
    },
    cropName = { crop ->
        when (crop) {
            CropId.TEFF -> "ጤፍ (Teff)"
            CropId.MAIZE -> "በቆሎ (Maize)"
            CropId.WHEAT -> "ስንዴ (Wheat)"
            CropId.BARLEY -> "ገብስ (Barley)"
            CropId.SORGHUM -> "ማሽላ (Sorghum)"
            CropId.CHICKPEA -> "ሽምብራ (Chickpea)"
            CropId.BEANS -> "ቦሎቄ / ባቄላ (Beans)"
        }
    },
    cropSummary = { crop ->
        when (crop) {
            CropId.TEFF -> "በጥቁር ሸክላ እና በለም አፈር ላይ የሚበቅል ተስማሚ ሰብል፤ ለስላሳ የዘር መሬት ዝግጅት ይፈልጋል።"
            CropId.MAIZE -> "ሙቀትን የሚወድ ሰብል፣ ጥልቅ፣ ለም እና ውሃ በደንብ በሚያሳልፍ ለም አፈር ውስጥ በጥሩ ሁኔታ ይበቅላል።"
            CropId.WHEAT -> "የደጋ እና የወይና ደጋ ሰብል፣ ውሃ በሚያሳልፍ ለም አፈር እና ሚዛናዊ pH ውስጥ ተስማሚ ነው።"
            CropId.BARLEY -> "ቅዝቃዜን እና መጠነኛ የእርጥበት እጥረትን የሚቋቋም ጠንካራ የደጋ ሰብል ነው።"
            CropId.SORGHUM -> "ድርቅን የሚቋቋም ሰብል፣ ለቆላ እና ለአሸዋማ-ለም አፈር በጣም ተስማሚ ነው።"
            CropId.CHICKPEA -> "ናይትሮጅን የሚጨምር የጥራጥሬ ሰብል፣ በጥቁር ሸክላ አፈር ውስጥ በቀሪ እርጥበት በደንብ ይበቅላል።"
            CropId.BEANS -> "በፍጥነት የሚደርስ የጥራጥሬ ሰብል፣ ለሰብል ፈረቃ እና የአፈር ናይትሮጅንን ለማሻሻል ተስማሚ ነው።"
        }
    }
)
