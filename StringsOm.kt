package com.gedion.soilintelligence.localization

import com.gedion.soilintelligence.domain.model.AgroZone
import com.gedion.soilintelligence.domain.model.CropId
import com.gedion.soilintelligence.domain.model.SoilType

val StringsOm = AppStrings(
    appTitle = "GEDION SOIL INTELLIGENCE AI",
    appSubtitle = "Sakattaa Biyyee fi Gorsa Qonnaa",
    welcomeTitle = "Baga Nagaan Dhuftan — Gedion Soil Intelligence AI",
    welcomeDescription = "Amaloota biyyee keessanii hubadhaa, saamuda maasii galmeessaa, midhaan biyyee keessaniif mijatu ilaalaa, akkasumas gorsa kunuunsa biyyee argadhaa.",
    selectLanguagePrompt = "Afaan itti fayyadamtan filadhaa",
    continueAction = "Gara Fuula Duraatti Itti Fufi",

    navHome = "Mana",
    navCapture = "Kaasi",
    navHistory = "Seenaa",
    navSettings = "Qindaa'ina",
    homeGreeting = "Iddoo Hojii Biyyee Maasii",
    homeIntro = "Gorsa biyyee qindaawaa argachuuf suuraa saamuda biyyee kaasaa yookaan safartuu maasii fi laaboraatoorii galchaa.",
    quickCaptureTitle = "Suuraa Biyyee Kaasi",
    quickCaptureSubtitle = "CameraX fayyadamuun biyyee kaasaa ykn harkaan galchaa",
    manualEntryTitle = "Odeeffannoo Biyyee Harkaan Galchi",
    manualEntrySubtitle = "Gosa biyyee, pH, jiidhaa fi safartuu N-P-K galchaa",
    cropGuideTitle = "Gorsa Filannoo Midhaanii",
    cropGuideSubtitle = "Mijaa'ina Xaafii, Boqqolloo, Qamadii fi midhaan biroo ilaali",
    fertilizerGuideTitle = "Xaa'oo fi Fooyya'insa Biyyee",
    fertilizerGuideSubtitle = "Qajeelfama kompoostii, nooraa, jiidhaa fi dhiqama biyyee",
    historyCardTitle = "Sakattaawwan Kuufaman",
    historyCardSubtitle = "Galmee biyyee naannoo bilbilaatti kuufame ilaali",
    recentAnalysesTitle = "Galmeewwan Biyyee Dhiyoo",
    noHistoryYet = "Hanga ammaatti galmeen kuufame hin jiru. Suuraa biyyee kaasuun ykn odeeffannoo galchuun jalqabaa.",
    viewAll = "Hunda ilaali",

    cameraTitle = "Suuraa Biyyee Kaasuu",
    cameraPermissionRequired = "Hayyamni Kaameraa Barbaachisa",
    cameraPermissionRationale = "Hayyamni kaameraa saamuda biyyee maasii keessatti kallattiin suuraa kaasuuf isin gargaara. Yoo barbaaddan kaameraa bira darbuun odeeffannoo biyyee harkaan galchuu dandeessu.",
    grantPermission = "Kaameraa Hayyami",
    capturePhoto = "Suuraa Biyyee Kaasi",
    retakePhoto = "Irra Deebi'ii Kaasi",
    confirmPhoto = "Suuraa Kana Fayyadami",
    chooseFromGallery = "Suuraa Gaalerii Irraa Filadhu",
    useManualEntryInstead = "Odeeffannoo Biyyee Harkaan Galchi",
    cameraGuidance = "Bilbila ifa guyyaa uumamaa keessatti biyyee gubbaa irraa seentimeetira 20-30 ol qabaa.",
    cameraUnavailableError = "Kaameraan meeshaa kana irratti jalqabuu hin dandeenye. Maaloo odeeffannoo biyyee harkaan galchaa.",

    identifyTitle = "Adda Baasuu Biyyee fi Safartuu",
    capturedSampleLabel = "Saamuda Maasii Kaafame",
    noPhotoManualMode = "Haala Harkaan Galchuu (Suuraan hin hidhamne)",
    selectSoilTypeLabel = "Gosa Biyyee Mul'atu ykn Tilmaamame",
    visualHelperHint = "Qabiyyee biyyee harkaa ykn suuraa wajjin wal fakkaatu filadhaa.",
    agroZoneLabel = "Naannoo Qilleensa Qonnaa",
    optionalLabMeasurementsTitle = "Safartuu Laaboraatoorii ykn Meeshaa Maasii (Filannoo)",
    optionalLabMeasurementsHint = "Safartuu dhuguma safartan qofa galchaa. Yoo hin beekamne duwwaa dhiisaa.",
    phLabel = "pH Biyyee (0.0 - 14.0)",
    moistureLabel = "Jiidhaa Biyyee (%)",
    nitrogenLabel = "Naayitiroojinii N (mg/kg ykn ppm)",
    phosphorusLabel = "Foosfarasii P (mg/kg ykn ppm)",
    potassiumLabel = "Pootaasiyamii K (mg/kg ykn ppm)",
    notesLabel = "Yaadannoo Maasii (filannoo)",
    runAnalysisButton = "Gabaasa Biyyee Qopheessi",
    validationInvalidPh = "Maaloo pH sirrii 3.0 hanga 10.0 gidduutti galchaa.",

    resultTitle = "Bu'aa Sakattaa Biyyee",
    preliminaryDemoNoticeTitle = "Tilmaama Ijaa Jalqabaa / Agarsiisa",
    preliminaryDemoNoticeBody = "Ijaarsa kana keessatti moodelli AI kallattii ykn meeshaan laaboraatoorii hin hidhamne. Suuraan qofti pH, jiidhaa ykn albuuda N-P-K sirriitti adda baasuu hin danda'u. Qorannoo laaboraatooriin hanga mirkanaa'utti akka tilmaama jalqabaatti fudhadhaa.",
    labSuppliedNoticeTitle = "Safartuu Fayyadamaan Galche Qaba",
    labSuppliedNoticeBody = "Safartuuwwan keemikaalaa fi jiidhaa armaan gadii gatii isin gabaasa laaboraatoorii ykn meeshaa maasii irraa galchitanii fi gorsa kunuunsa biyyee waliigalaa agarsiisu.",
    identifiedSoilLabel = "Ramaddii Gosa Biyyee",
    confidenceLabel = "Sadarkaa Mirkaneessaa",
    confidenceNotSupportedLabel = "Hin jiru (Haala tilmaama jalqabaa; moodelli AI kallattii hin hidhamne)",
    measuredValuesTitle = "Safartuu Maasii / Laaboraatoorii Galchame",
    notMeasuredLabel = "Hin safaramne",
    soilConditionTitle = "Ibsa Haala Biyyee",
    practicalRecommendationsTitle = "Tarkaanfiiwwan Fooyya'insa Biyyee",
    viewCropRecommendations = "Gorsa Midhaanii Ilaali",
    viewFertilizerAdvice = "Xaa'oo fi Kunuunsa Biyyee",
    savedToHistoryLabel = "Seenaa bilbilaa keessatti kuufameera",
    backToHome = "Gara Manaatti Deebi'i",

    cropsTitle = "Gorsa Filannoo Midhaanii",
    selectZonePrompt = "Naannoo Qilleensa Qonnaa Filadhaa",
    cropDisclaimer = "Gorsa qofa: mijaa'inni midhaanii rooba waqtii, sanyii filatamaa, olka'iinsa lafaa fi hojii qonnaa naannoo irratti hundaa'a. Oomisha mirkanaa'aa hin jedhu.",
    suitabilityHigh = "Baay'ee Mijataa",
    suitabilityModerate = "Giddugaleessaan Mijataa",
    suitabilityConditional = "Kunuunsa Barbaada",
    whySuitableLabel = "Sababa Qonnaa",

    fertilizerTitle = "Xaa'oo fi Fooyya'insa Biyyee",
    fertilizerSafetyBanner = "Qorannoo laaboraatoorii NPK fi pH mirkanaa'aa malee hammi xaa'oo sirrii (kg/ha) hin tilmaamamu. Xaa'oo namtolchee fayyadamuun dura waajjira misooma qonnaa naannoo keessanii mari'achiisaa.",
    topicCompostTitle = "Xaa'oo Uumamaa fi Kompoostii",
    topicCompostBody = "Dikeen loonii sirriitti tortore, kompoostiin haftee midhaanii fi biqiloota magariisaa qabiyyee orgaanikii biyyee guddisa, caasaa biyyee fooyyessa, jarmiiwwan faayidaa qabanis ni jajjabeessa.",
    topicAcidityTitle = "Dhangaggaa'ina Biyyee fi Nooraa (Liming)",
    topicAcidityBody = "Yeroo qorannoon laaboraatoorii biyyee dhangaggaa'aa (pH 5.5 gadi) mirkaneessu, midhaan foosfarasii xuuxuu dadhaba. Nooraa qonnaa safartuu pH irratti hundaa'ee naquun gabbina biyyee deebisa.",
    topicMoistureTitle = "Bulchiinsa Jiidhaa Biyyee",
    topicMoistureBody = "Biyyee irra okaa ykn baala gogaan haguuguun (mulching) hurka bishaanii hir'isaa; orgaanikii dabaluun biyyee suphee keessatti bishaan akka seenuu fi biyyee cirrachaa keessatti akka turu godhaa.",
    topicErosionTitle = "Ittisa Dhiqama Biyyee",
    topicErosionBody = "Lafa tabbaa irratti dalga qotuu, daangaa margaafi dhagaa ijaaruu, akkasumas midhaan haguugduu dhaabuun biyyee gabbataa yeroo rooba cimaa eegaa.",
    topicRotationTitle = "Wal-jijjiirraa Midhaanii",
    topicRotationBody = "Midhaan nyaataa (Xaafii, Boqqolloo, Qamadii, Mishingaa, Garbuu) midhaan naayitiroojinii uuman (Shumburaa, Boloqqee) waliin waqtii hunda wal-jijjiiruun naayitiroojinii biyyee deebisaa.",
    topicFertilityTitle = "Fooyya'insa Gabbina Biyyee Yeroo Dheeraa",
    topicFertilityBody = "Qotiinsa garmalee hir'isuu, haftee midhaanii maasii irratti dhiisuu, wal-makuun dhaabuu fi waggaa 2-3tti qorannoo biyyee laaboraatoorii taasisuu walitti qindeessaa.",

    historyTitle = "Seenaa Sakattaa",
    historyEmptyTitle = "Galmeen Kuufame Hin Jiru",
    historyEmptyBody = "Suuraawwan biyyee fi gabaasni sakattaa kuufaman hundi offline ilaaluuf asitti mul'atu.",
    openRecord = "Bani",
    deleteRecord = "Haqi",
    deleteConfirmTitle = "Galmee Biyyee Haquu?",
    deleteConfirmBody = "Kun galmee sakattaa kuufame meeshaa kana irraa ni haqa.",
    cancel = "Dhiisi",
    confirmDelete = "Haqi",

    settingsTitle = "Qindaa'ina",
    languageSectionTitle = "Afaan Appilikeeshinii",
    defaultZoneSectionTitle = "Naannoo Qilleensa Qonnaa Durtii",
    aboutAppItemTitle = "Waa'ee Gedion Soil Intelligence AI",
    versionItemTitle = "Fooyya'insa Appilikeeshinii",
    versionValue = "1.0.0 (Android 8.0+ / Galaxy A06f Mijaa'aa)",
    privacyTitle = "Iccitii fi Kuusaa Odeeffannoo",
    privacyBody = "Suuraawwan biyyee, safartuuwwanii fi seenaan sakattaa hundi bilbila keessan irratti qofa kuufamu. Hayyama keessan malee gara alaatti hin ergamu.",

    aboutTitle = "Waa'ee Appilikeeshinii",
    aboutMissionTitle = "Kaayyoo fi Xiyyeeffannoo Qonnaa",
    aboutMissionBody = "GEDION SOIL INTELLIGENCE AI qonnaan bultootaa fi ogeessota qonnaaf sakattaa biyyee qindaawaa, tilmaama jalqabaa amanamaa, filannoo midhaanii fi kunuunsa biyyee itti fufiinsa qabu deeggara.",
    aboutDeviceNoteTitle = "Mijaa'ina Bilbilaa",
    aboutDeviceNoteBody = "Samsung Galaxy A06 fi bilbiloota Android 8.0+ irratti saffisaan hojjechuuf, ifa aduu alaa keessatti dubbisuuf salphaa fi kuusaa Room offline waliin qophaa'e.",
    aboutHonestyTitle = "Sadarkaa Amanamummaa Saayinsii",
    aboutHonestyBody = "Suuraan kaameraa qofti pH, naayitiroojinii, foosfarasii ykn pootaasiyamii safaruu hin danda'u. Appilikeeshiniin kun tilmaama ijaa jalqabaa fi safartuu laaboraatoorii dhugaa addaan baasee agarsiisa.",

    soilTypeName = { type ->
        when (type) {
            SoilType.CLAY_VERTISOL -> "Biyyee Kotichaa / Suphee Gurraacha (Vertisol)"
            SoilType.RED_NITISOL_LOAM -> "Biyyee Diimaa Gabbataa (Nitisol)"
            SoilType.SANDY_LOAM -> "Biyyee Cirracha Makaa (Sandy Loam)"
            SoilType.SILTY_LOAM -> "Biyyee Lallaafaa (Silty Loam)"
            SoilType.CLAY_LOAM -> "Biyyee Suphee Makaa (Clay Loam)"
        }
    },
    soilTypeCharacteristics = { type ->
        when (type) {
            SoilType.CLAY_VERTISOL -> "Gurraacha, yeroo jiidhu kan qabatu, yeroo gogu kan dhoohu; bishaan hedduu qabata garuu yaa'insa bishaanii barbaada."
            SoilType.RED_NITISOL_LOAM -> "Diimaa-magaala gad-fagoo, bishaan sirriitti dabarsa; yeroo baay'ee xiqqoo dhangaggaa'aa fi kompoostiif deebii gaarii kenna."
            SoilType.SANDY_LOAM -> "Cirracha qaba, bishaan saffisaan dabarsa; dafee goga kanaaf kompoostii fi haguuggii biyyee baay'ee barbaada."
            SoilType.SILTY_LOAM -> "Lallaafaa fi daakuu fakkaata, jiidhaa ni qabata garuu lafa tabbaa irratti dhiqamaaf saaxilama."
            SoilType.CLAY_LOAM -> "Wal-makaa suphee, silti fi cirrachaa madaalawaa; albuuda ni qabata, yeroo jiidhaan giddugaleessa ta'e qotuuf salphaadha."
        }
    },
    agroZoneName = { zone ->
        when (zone) {
            AgroZone.HIGHLAND_DEGA -> "Baddaa (Dega · >2,300m)"
            AgroZone.MIDLAND_WEYNA_DEGA -> "Badda-Daree (Weyna Dega · 1,500–2,300m)"
            AgroZone.LOWLAND_KOLLA -> "Gammoojjii (Kolla · <1,500m)"
        }
    },
    cropName = { crop ->
        when (crop) {
            CropId.TEFF -> "Xaafii (Teff)"
            CropId.MAIZE -> "Boqqolloo (Maize)"
            CropId.WHEAT -> "Qamadii (Wheat)"
            CropId.BARLEY -> "Garbuu (Barley)"
            CropId.SORGHUM -> "Mishingaa (Sorghum)"
            CropId.CHICKPEA -> "Shumburaa (Chickpea)"
            CropId.BEANS -> "Boloqqee / Atara (Beans)"
        }
    },
    cropSummary = { crop ->
        when (crop) {
            CropId.TEFF -> "Midhaan biyyee kotichaa fi biyyee gabbataa irratti mijatu; qophii maasii laafaa barbaada."
            CropId.MAIZE -> "Midhaan ho'a jaallatu, biyyee gabbataa fi bishaan sirriitti dabarsu keessatti gaarii oomisha."
            CropId.WHEAT -> "Midhaan baddaa fi badda-daree biyyee bishaan dabarsuu fi pH madaalawaa jaallatu."
            CropId.BARLEY -> "Midhaan jabaa qorra baddaa fi hanqina jiidhaa giddugaleessaa dandamatu."
            CropId.SORGHUM -> "Midhaan hongee dandamatu gammoojjii fi badda-daree keessatti baay'ee mijatu."
            CropId.CHICKPEA -> "Midhaan naayitiroojinii biyyee dabalu, jiidhaa hafe irratti biyyee kotichaa keessatti baay'ee tola."
            CropId.BEANS -> "Midhaan saffisaan bilchaatu, wal-jijjiirraa midhaanii fi biyyee gabbisuuf baay'ee barbaachisaa."
        }
    }
)
