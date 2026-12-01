package com.example.ui.localization

import androidx.compose.runtime.staticCompositionLocalOf
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import kotlin.math.ceil
import kotlin.math.roundToInt

enum class AppLanguage(val code: String, val displayName: String, val nativeName: String) {
    ENGLISH("en", "English", "English"),
    KANNADA("kn", "Kannada", "ಕನ್ನಡ"),
    HINDI("hi", "Hindi", "हिन्दी");

    val nativeLabel: String
        get() = nativeName

    companion object {
        fun fromCode(code: String?): AppLanguage {
            return entries.find { it.code.equals(code, ignoreCase = true) } ?: ENGLISH
        }
    }
}

data class BhoomiStrings(
    val appTitle: String,
    val appSubtitle: String,
    val dashboard: String,
    val market: String,
    val suitability: String,
    val blueprint: String,
    val pathology: String,
    val cultivatorProfile: String,
    val plotInfrastructure: String,
    val nutrientSchedule: String,
    val advisoryAlerts: String,
    val bharatVistaar: String,
    val settings: String,
    val language: String,
    val selectLanguage: String,
    val applyLanguage: String,
    val signOut: String,
    val signIn: String,
    val register: String,
    val save: String,
    val cancel: String,
    val submit: String,
    val search: String,
    val back: String,
    val newPlot: String,
    val fullName: String,
    val phoneNumber: String,
    val emailAddress: String,
    val state: String,
    val district: String,
    val geographicZone: String,
    val landholdingScale: String,
    val surveyNumber: String,
    val areaHectares: String,
    val soilType: String,
    val irrigationSource: String,
    val activeCrop: String,
    val currentStatus: String,
    val sowingDate: String,
    val estimatedHarvest: String,
    val upcoming: String,
    val due: String,
    val completed: String,
    val cloudSynced: String,
    val offlineCache: String,
    val verifiedRecommendationUnavailable: String,
    val saveProfileSuccess: String,
    val plotHistoryTitle: String,
    val recordPastHarvest: String,
    val yieldRealized: String,
    val notes: String,
    val seasonalCycle: String,
    val sampleDataLabel: String,
    val bhoomiAgronomicAdvisory: String,
    val cloudIntegratedDecisionSupport: String,
    val apiConnectedPhase1: String,
    val apiConnectingPhase1: String,
    val apiOfflineLocalData: String,
    val sampleDataNoticeDefault: String,
    val namaskaraGreeting: String,
    val activeCultivationPlot: String,
    val activeLifecycle: String,
    val currentStageLabel: String,
    val viewStageByStageBlueprint: String,
    val nutrientScheduleSubtitle: String,
    val pathologyGuidance: String,
    val pathologyGuidanceSubtitle: String,
    val marketPriceDynamics: String,
    val marketPriceSubtitle: String,
    val bharatVistaarBannerTitle: String,
    val bharatVistaarBannerSubtitle: String,
    val totalLandRegistered: String,
    val registerNewFarmPlot: String,
    val plotNameLabel: String,
    val villageTalukDistrictLabel: String,
    val latitudeLabel: String,
    val longitudeLabel: String,
    val useCurrentGpsLocation: String,
    val gpsLocationCaptured: String,
    val gpsUnavailableFallback: String,
    val gpsPermissionDeniedFallback: String,
    val confirmAndGeotag: String,
    val registeredPlotsHeader: String,
    val noCropSelectedYet: String,
    val noPreviousSeasonalLogs: String,
    val recordHistoricalCultivationLog: String,
    val cropVarietyCultivated: String,
    val seasonExampleLabel: String,
    val marketIntelligenceTitle: String,
    val selectCommodity: String,
    val longitudinalModalPriceTrends: String,
    val wholesaleModalPricePerQuintal: String,
    val wholesaleMandiArrivalsHeader: String,
    val monthlyArrivalsLabel: String,
    val demandIndexLabel: String,
    val cropAndVarietySuitability: String,
    val cultivatorInputParameters: String,
    val interactiveEvaluation: String,
    val selectRegisteredPlot: String,
    val plotSoilProfile: String,
    val recommendedVarietiesHeader: String,
    val selectForCultivationBlueprint: String,
    val cropAndVarietyConfirmation: String,
    val selectedVarietySpecifications: String,
    val assignToPlotAndSowingCalendar: String,
    val targetPlot: String,
    val scheduledSowingDateLabel: String,
    val generateCultivationBlueprintBtn: String,
    val chronologicalCropLifecycleHeader: String,
    val markCompleted: String,
    val completedStatusBadge: String,
    val updateFieldStatus: String,
    val fieldExecutionNotes: String,
    val chemicalNpkProtocol: String,
    val organicBioNutrients: String,
    val calibratedDosageLabel: String,
    val symptomDiagnosticAssistant: String,
    val describeSymptomsLabel: String,
    val quickTapSymptomsLabel: String,
    val symptomLeafSpots: String,
    val symptomYellowing: String,
    val symptomWilting: String,
    val symptomStemBorer: String,
    val analyzeSymptomsBtn: String,
    val simulateLeafPhotoBtn: String,
    val selectCropFilter: String,
    val pathologicalManagementCatalogHeader: String,
    val preventativeSprayCalendar: String,
    val chemicalTreatmentPlan: String,
    val organicTreatmentPlan: String,
    val safetyPreHarvestIntervals: String,
    val noAdvisoryAlerts: String,
    val restfulBackendEndpoint: String,
    val cloudApiHostBaseUrl: String,
    val testConnectionBtn: String,
    val bhoomiTechStackSpecs: String,
    val cultivatorSignIn: String,
    val passwordLabel: String,
    val authenticatingLabel: String,
    val accessAdvisorySystemBtn: String,
    val continueOfflineModeBtn: String,
    val newCultivatorRegisterPrompt: String,
    val cultivatorRegistrationTitle: String,
    val completeRegistrationBtn: String,
    val saveProfileLocallyBtn: String,
    val cropCategoryLabel: String = "Crop Category",
    val peakModalLabel: String = "Peak Modal",
    val avgModalLabel: String = "Avg Modal",
    val priceSpreadLabel: String = "Min–Max Spread",
    val topMandiArrivalLabel: String = "Top Arrival",
    val soloMonocropNetLabel: String = "Solo Monocrop Net Profit",
    val intercropSystemNetLabel: String = "With Intercrop System Net Profit",
    val viewAgronomicProofBtn: String = "Agronomic & Economic Proof (ICAR/SAU)",
    val waterAvailabilityLabel: String = "Water Availability",
    val croppingModeLabel: String = "Cropping System Mode",
    // Phase 1-5 New Farmer-First UX & Localization Keys
    val demoDataChipLabel: String = "Demo Data",
    val dueThisWeekLabel: String = "Due This Week",
    val stageProgressFormat: String = "Stage %d of %d",
    val actionStepsHeader: String = "Action Steps",
    val inputsNeededHeader: String = "Inputs & Water Target",
    val totalForYourPlotLabel: String = "Total for Your Plot",
    val perHectareReferenceLabel: String = "Reference Rate",
    val knapsack15LDosageLabel: String = "Per 15L Knapsack Sprayer Tank",
    val plotFiltersSummaryPrefix: String = "Plot Filters",
    val editFiltersLabel: String = "Edit",
    val hideFiltersLabel: String = "Done",
    val myPlotCropsLabel: String = "My Plot Crops",
    val searchCropsPlaceholder: String = "Search crop (e.g. Paddy, Arecanut, Ragi)...",
    val sortNearestMarket: String = "Nearest Market",
    val sortHighestPrice: String = "Highest Price",
    val scanOrUploadLeafBtn: String = "Scan / Upload Leaf Photo",
    val takeCameraPhotoBtn: String = "Camera",
    val pickGalleryPhotoBtn: String = "Gallery",
    val tabPrevent: String = "Prevent",
    val tabChemical: String = "Chemical",
    val tabOrganic: String = "Organic",
    val tabSafetyPhi: String = "Safety / PHI",
    val areaUnitsTitle: String = "Land Area Units",
    val unitHectares: String = "Hectares (ha)",
    val unitAcres: String = "Acres (ac)",
    val priceUnitsTitle: String = "Market Price Units",
    val unitPerQuintal: String = "₹ / Quintal (100 kg)",
    val unitPerKg: String = "₹ / kg",
    val voiceReadAloudTitle: String = "Voice Read-Aloud (TTS)",
    val voiceReadAloudSubtitle: String = "Read crop tasks, fertilizer dosages, and spray instructions aloud in your language",
    val offlineSyncNowTitle: String = "Offline Data & Cloud Sync",
    val syncNowBtn: String = "Sync Now",
    val lastSyncedPrefix: String = "Last synced",
    val developerOptionsTitle: String = "Developer Options",
    val tapVersionToUnlockHint: String = "Tap version 5 times for Developer Options",
    val markDoneBtn: String = "Mark Done",
    val listenAloudLabel: String = "Listen",
    val activeBadgeShort: String = "Active",
    val editPlotLabel: String = "Edit",
    val deletePlotLabel: String = "Delete",
    val editFarmPlotTitle: String = "Edit Farm Plot Details",
    val updatePlotBtn: String = "Update Plot",
    val deletePlotConfirmTitle: String = "Delete Farm Plot?",
    val deletePlotConfirmBody: String = "Delete \"%s\"? This will remove the plot and its linked schedule from this device.",
    val emptyPlotsTitle: String = "No Farm Plots Registered",
    val emptyPlotsSubtitle: String = "Add your first farm plot to receive soil-matched crop recommendations and scaled fertilizer schedules.",
    val addFirstPlotBtn: String = "Add Your First Plot",
    val topMatchBadge: String = "Top Match",
    val goodMatchBadge: String = "Good Match",
    val moderateMatchBadge: String = "Moderate"
) {
    val listenAudioLabel: String get() = listenAloudLabel
    val cloudSyncActive: String get() = cloudSynced
    val offlineReadyStatus: String get() = offlineCache
    val backButton: String get() = back
    val openNavigationDrawer: String get() = appTitle
    val notificationsTitle: String get() = advisoryAlerts
    val navHome: String get() = dashboard
    val navMarket: String get() = market
    val navSuitability: String get() = suitability
    val navBlueprint: String get() = blueprint
    val navPathology: String get() = pathology
    val sampleDataNotice: String get() = sampleDataNoticeDefault
    val kharifActiveBadge: String get() = seasonalCycle
    val scalePrefix: String get() = landholdingScale
    val editProfileChip: String get() = cultivatorProfile
    val activePlotsTitle: String get() = registeredPlotsHeader
    val managePlotsMenu: String get() = plotInfrastructure
    val activeCultivationProtocol: String get() = activeLifecycle
    val stageProgressPrefix: String get() = currentStageLabel
    val stageOfLabel: String get() = "/"
    val sowingDatePrefix: String get() = sowingDate
    val estHarvestPrefix: String get() = estimatedHarvest
    val expectedYieldLabel: String get() = yieldRealized.replace("(Q/ha)", "").trim()
    val openScheduleLink: String get() = viewStageByStageBlueprint
    val agronomicDecisionModules: String get() = bhoomiAgronomicAdvisory
    val agronomicDecisionSubtitle: String get() = cloudIntegratedDecisionSupport
    val nutrientScheduleCardTitle: String get() = nutrientSchedule
    val nutrientScheduleCardSub: String get() = nutrientScheduleSubtitle
    val pathologyGuidanceCardTitle: String get() = pathologyGuidance
    val pathologyGuidanceCardSub: String get() = pathologyGuidanceSubtitle
    val cropSuitabilityEngineCardTitle: String get() = suitability
    val cropSuitabilityEngineCardSub: String get() = interactiveEvaluation
    val plotInfrastructureCardTitle: String get() = plotInfrastructure
    val plotInfrastructureCardSub: String get() = registeredPlotsHeader
    val marketPriceIntelligenceTitle: String get() = marketPriceDynamics
    val analyzeTrendsLink: String get() = market
    val recentAgronomicAlerts: String get() = advisoryAlerts
    val askBhoomiVoiceCardTitle: String get() = bharatVistaarBannerTitle
    val askBhoomiVoiceCardSub: String get() = bharatVistaarBannerSubtitle
    val cropConfirmationTitle: String get() = cropAndVarietyConfirmation
    val cropConfirmationSub: String get() = assignToPlotAndSowingCalendar
    val selectRegisteredPlotTitle: String get() = selectRegisteredPlot
    val selectCultivarHeader: String get() = selectCommodity
    val selectedCultivarSpecs: String get() = selectedVarietySpecifications
    val durationMetricLabel: String get() = seasonalCycle
    val daysSuffix: String get() = "d"
    val potentialYieldMetricLabel: String get() = yieldRealized
    val waterDemandMetricLabel: String get() = waterAvailabilityLabel
    val targetPlotAndSowingConfig: String get() = assignToPlotAndSowingCalendar
    val activePlotPrefix: String get() = targetPlot
    val sowingTransplantingDateLabel: String get() = scheduledSowingDateLabel
    val noActiveBlueprintMsg: String get() = noCropSelectedYet
    val configureCropSowingDateBtn: String get() = cropAndVarietyConfirmation
    val changeVarietyBtn: String get() = selectCommodity
    val completedStatusBtn: String get() = completed
    val inProgressStatusBtn: String get() = due
    val upcomingStatusBtn: String get() = upcoming
    val collapseDetailsLabel: String get() = hideFiltersLabel
    val tapToExpandStage: String get() = editFiltersLabel
    val actionStepsLabel: String get() = actionStepsHeader
    val inputsAndWaterLabel: String get() = inputsNeededHeader
    val irrigationTargetPrefix: String get() = irrigationSource
    val cultivatorFieldNotesLabel: String get() = fieldExecutionNotes
    val markCompletedBtn: String get() = markCompleted
    val searchCropPlaceholder: String get() = searchCropsPlaceholder
    val allCommoditiesChip: String get() = selectCommodity
    val allSeasonsPrefix: String get() = seasonalCycle
    val avgModalMetricLabel: String get() = avgModalLabel
    val priceRangeMetricLabel: String get() = priceSpreadLabel
    val volatilityIdxMetricLabel: String get() = demandIndexLabel
    val wholesaleModalChartTitle: String get() = longitudinalModalPriceTrends
    val wholesaleModalChartSub: String get() = wholesaleModalPricePerQuintal
    val minMaxSpreadPrefix: String get() = priceSpreadLabel
    val apmcBenchmarkHeader: String get() = wholesaleMandiArrivalsHeader
    val sortByNearestMarket: String get() = sortNearestMarket
    val sortByHighestPrice: String get() = sortHighestPrice
    val arrivalsPrefix: String get() = monthlyArrivalsLabel
    val plotFiltersCollapsedPrefix: String get() = plotFiltersSummaryPrefix
    val editFiltersBtn: String get() = editFiltersLabel
    val agroClimaticZoneLabel: String get() = geographicZone
    val seasonalCycleLabel: String get() = seasonalCycle
    val soilProfileLabel: String get() = soilType
    val waterIrrigationBudgetLabel: String get() = waterAvailabilityLabel
    val highlySuitableTier: String get() = topMatchBadge
    val moderatelySuitableTier: String get() = goodMatchBadge
    val marginalTier: String get() = moderateMatchBadge
    val landSoilScoreLabel: String get() = soilType
    val waterIrrigationScoreLabel: String get() = waterAvailabilityLabel
    val weatherWindowScoreLabel: String get() = seasonalCycle
    val marketSynergyScoreLabel: String get() = market
    val monocropBaselineLabel: String get() = soloMonocropNetLabel
    val intercropRevenueEngineTitle: String get() = viewAgronomicProofBtn
    val agronomicProofSourceLabel: String get() = viewAgronomicProofBtn
    val selectCultivarGenerateTimelineBtn: String get() = selectForCultivationBlueprint
    val precisionNutrientTitle: String get() = nutrientSchedule
    val chemicalNpkTab: String get() = chemicalNpkProtocol
    val organicBioTab: String get() = organicBioNutrients
    val dasSuffix: String get() = "DAS"
    val totalForYourPlotPrefix: String get() = totalForYourPlotLabel
    val perHaRatePrefix: String get() = perHectareReferenceLabel
    val methodPrefix: String get() = updateFieldStatus
    val notePrefix: String get() = notes
    val symptomMatcherTitle: String get() = symptomDiagnosticAssistant
    val scanUploadLeafPhotoBtn: String get() = scanOrUploadLeafBtn
    val capturedLeafPreviewLabel: String get() = simulateLeafPhotoBtn
    val observedSymptomsInputLabel: String get() = describeSymptomsLabel
    val matchSymptomsBtn: String get() = analyzeSymptomsBtn
    val allCropsChip: String get() = selectCropFilter
    val pathologyCatalogHeader: String get() = pathologicalManagementCatalogHeader
    val primaryDiagnosticMatchLabel: String get() = symptomDiagnosticAssistant
    val symptomsPrefix: String get() = quickTapSymptomsLabel
    val knapsack15LPrefix: String get() = knapsack15LDosageLabel
    val cultivatorProfileTitle: String get() = cultivatorProfile
    val cultivatorProfileSub: String get() = bhoomiAgronomicAdvisory
    val fullNameLabel: String get() = fullName
    val mobileNumberLabel: String get() = phoneNumber
    val emailAddressOptionalLabel: String get() = "$emailAddress (Optional)"
    val stateLabel: String get() = state
    val districtLabel: String get() = district
    val primaryAgroClimaticZoneLabel: String get() = geographicZone
    val landholdingScaleLabel: String get() = landholdingScale
    val totalRegisteredLandLabel: String get() = totalLandRegistered
    val saveCultivatorProfileBtn: String get() = save
    val profileSavedMsg: String get() = saveProfileSuccess
    val gpsSuccessToast: String get() = gpsLocationCaptured
    val gpsPermissionDeniedNote: String get() = gpsPermissionDeniedFallback
    val plotInfrastructureTitle: String get() = plotInfrastructure
    val newPlotBtn: String get() = newPlot.removePrefix("+").trim()
    val registerNewFarmPlotTitle: String get() = registerNewFarmPlot
    val plotNameIdentifierLabel: String get() = plotNameLabel
    val surveyNumberLabel: String get() = surveyNumber
    val areaHectaresLabel: String get() = areaHectares
    val villageDistrictLabel: String get() = villageTalukDistrictLabel
    val captureGpsBtn: String get() = useCurrentGpsLocation
    val irrigationSourceLabel: String get() = irrigationSource
    val savePlotBtn: String get() = confirmAndGeotag
    val fallowAwaitingSelection: String get() = noCropSelectedYet
    val idleStatus: String get() = upcoming
    val surveyPrefix: String get() = surveyNumber
    val activePlotBadge: String get() = activeBadgeShort
    val activeCropPrefix: String get() = activeCrop
    val stagePrefix: String get() = currentStatus
    val historicalRotationLogPrefix: String get() = plotHistoryTitle
    val notificationsScreenTitle: String get() = advisoryAlerts
    val notificationsScreenSub: String get() = bhoomiAgronomicAdvisory
    val bharatVistaarGatewayStatus: String get() = bharatVistaar
    val stageAgronomicQueryTitle: String get() = bharatVistaarBannerTitle
    val stageAgronomicQuerySub: String get() = bharatVistaarBannerSubtitle
    val enterCropSoilDiseaseQueryLabel: String get() = describeSymptomsLabel
    val testGatewayPayloadStagingBtn: String get() = submit
    val restfulBackendEndpointTitle: String get() = restfulBackendEndpoint
    val nodeExpressApiBaseUrlLabel: String get() = cloudApiHostBaseUrl
    val techStackArchitecture: String get() = "Architecture"
    val techStackArchitectureVal: String get() = "MVVM + Offline-First Room + Retrofit"
    val techStackLocalPersistence: String get() = "Local Persistence"
    val techStackLocalPersistenceVal: String get() = "AndroidX Room SQLite v3"
    val techStackRemoteBackend: String get() = "Remote API"
    val techStackRemoteBackendVal: String get() = "Node.js / Express + PostgreSQL 15"
    val applyTestConnectionBtn: String get() = testConnectionBtn
    val settingsScreenTitle: String get() = settings
    val settingsScreenSub: String get() = bhoomiAgronomicAdvisory
    val languageSettingsTitle: String get() = language
    val languageSettingsSub: String get() = selectLanguage
    val unitPreferencesTitle: String get() = areaUnitsTitle
    val unitPreferencesSub: String get() = priceUnitsTitle
    val areaUnitLabel: String get() = areaUnitsTitle
    val hectaresUnitOption: String get() = unitHectares
    val acresUnitOption: String get() = unitAcres
    val priceUnitLabel: String get() = priceUnitsTitle
    val perQuintalOption: String get() = unitPerQuintal
    val perKgOption: String get() = unitPerKg
    val voiceReadAloudSub: String get() = voiceReadAloudSubtitle
    val offlineSyncCardTitle: String get() = offlineSyncNowTitle
    val offlineSyncCardSub: String get() = apiOfflineLocalData
    val appVersionTapHint: String get() = tapVersionToUnlockHint

    fun getScreenTitle(route: String): String {
        return when (route) {
            "dashboard" -> appTitle
            "farmer_profile" -> cultivatorProfile
            "plot_profile" -> plotInfrastructure
            "market_analysis" -> marketIntelligenceTitle
            "suitability" -> cropAndVarietySuitability
            "crop_selection" -> cropAndVarietyConfirmation
            "cultivation_blueprint" -> blueprint
            "nutrient_schedule" -> nutrientSchedule
            "pathology" -> pathology
            "notifications" -> advisoryAlerts
            "settings" -> settings
            "bharat_vistaar" -> bharatVistaar
            "login" -> signIn
            "register" -> register
            else -> appTitle
        }
    }
}

val EnglishStrings = BhoomiStrings(
    appTitle = "Bhoomi",
    appSubtitle = "Intelligent Agronomic Decision Support System",
    dashboard = "Home",
    market = "Market",
    suitability = "Crop Match",
    blueprint = "Schedule",
    pathology = "Plant Care",
    cultivatorProfile = "Cultivator Profile",
    plotInfrastructure = "Plot Infrastructure",
    nutrientSchedule = "Precision Nutrient Schedule",
    advisoryAlerts = "Advisory Alerts",
    bharatVistaar = "Ask Bhoomi Voice Assistant",
    settings = "Settings",
    language = "Language",
    selectLanguage = "Select Application Language",
    applyLanguage = "Save & Apply Language",
    signOut = "Sign Out",
    signIn = "Sign In",
    register = "Register",
    save = "Save",
    cancel = "Cancel",
    submit = "Submit",
    search = "Search",
    back = "Back",
    newPlot = "Add Plot",
    fullName = "Cultivator Full Name",
    phoneNumber = "Phone Number",
    emailAddress = "Email Address (Optional)",
    state = "State",
    district = "District",
    geographicZone = "Geographic / Agro-Climatic Zone",
    landholdingScale = "Landholding Scale",
    surveyNumber = "Survey Number",
    areaHectares = "Area (Hectares)",
    soilType = "Soil Type",
    irrigationSource = "Irrigation Source",
    activeCrop = "Active Crop",
    currentStatus = "Current Status",
    sowingDate = "Sowing Date",
    estimatedHarvest = "Est. Harvest",
    upcoming = "Upcoming",
    due = "Due",
    completed = "Completed",
    cloudSynced = "Cloud Synced",
    offlineCache = "Offline Ready",
    verifiedRecommendationUnavailable = "Verified recommendation data is not available.",
    saveProfileSuccess = "Save Cultivator Profile",
    plotHistoryTitle = "Past Season Harvests",
    recordPastHarvest = "Record Past Season Harvest",
    yieldRealized = "Yield Realized (Q/ha)",
    notes = "Notes / Remarks",
    seasonalCycle = "Season",
    sampleDataLabel = "Demo Data",
    bhoomiAgronomicAdvisory = "Bhoomi Agronomic Advisory",
    cloudIntegratedDecisionSupport = "Offline-First Farm Advisory",
    apiConnectedPhase1 = "Online • Synced",
    apiConnectingPhase1 = "Syncing...",
    apiOfflineLocalData = "Offline • Local Data",
    sampleDataNoticeDefault = "Demo Benchmark Data: APMC prices & ICAR/UAS packages loaded for offline use.",
    namaskaraGreeting = "Namaskara",
    activeCultivationPlot = "Your Active Farm Plots",
    activeLifecycle = "Active Crop",
    currentStageLabel = "Current Stage",
    viewStageByStageBlueprint = "View 7-Stage Crop Schedule",
    nutrientScheduleSubtitle = "Plot-scaled fertilizer bags & splits",
    pathologyGuidance = "Pest & Disease Care",
    pathologyGuidanceSubtitle = "Scan leaf photo & 15L tank sprays",
    marketPriceDynamics = "Nearest APMC Market Prices",
    marketPriceSubtitle = "Mandya APMC Paddy ₹2,390/Q • Tap to compare 20 crops",
    bharatVistaarBannerTitle = "Ask Bhoomi Voice Assistant (Coming Soon)",
    bharatVistaarBannerSubtitle = "Speak in Kannada, Hindi, or English for instant field guidance.",
    totalLandRegistered = "Total Land Registered",
    registerNewFarmPlot = "Register New Farm Plot",
    plotNameLabel = "Plot Name (e.g., North Canal Field)",
    villageTalukDistrictLabel = "Village / Taluk / District",
    latitudeLabel = "Latitude (°N)",
    longitudeLabel = "Longitude (°E)",
    useCurrentGpsLocation = "Capture GPS Location",
    gpsLocationCaptured = "GPS Coordinates Captured from Device Sensor",
    gpsUnavailableFallback = "Device GPS unavailable — verify or enter coordinates manually.",
    gpsPermissionDeniedFallback = "Location permission denied — enter coordinates manually.",
    confirmAndGeotag = "Save & Geotag Plot",
    registeredPlotsHeader = "Registered Farm Plots",
    noCropSelectedYet = "No crop assigned",
    noPreviousSeasonalLogs = "No previous harvest logs recorded for this plot.",
    recordHistoricalCultivationLog = "Record Past Harvest Log",
    cropVarietyCultivated = "Crop / Variety Cultivated",
    seasonExampleLabel = "Season (e.g., Rabi 2024)",
    marketIntelligenceTitle = "APMC Market Prices",
    selectCommodity = "Select Crop",
    longitudinalModalPriceTrends = "Wholesale Modal Price & Volatility Chart",
    wholesaleModalPricePerQuintal = "Modal Bar vs Min–Max Range • Swipe chart & tap any bar",
    wholesaleMandiArrivalsHeader = "APMC Mandi Benchmarks",
    monthlyArrivalsLabel = "Arrivals",
    demandIndexLabel = "Demand",
    cropAndVarietySuitability = "Find Best Crops for Your Plot",
    cultivatorInputParameters = "Find Best Crops for Your Plot",
    interactiveEvaluation = "Matched to Your Soil & Water",
    selectRegisteredPlot = "Select Plot (Auto-fills Soil, Water & Area):",
    plotSoilProfile = "Soil Type:",
    recommendedVarietiesHeader = "Top Recommended Crops & Intercrop Profits",
    selectForCultivationBlueprint = "Start 7-Stage Schedule for This Crop",
    cropAndVarietyConfirmation = "Confirm Crop & Sowing Date",
    selectedVarietySpecifications = "Selected Variety Details",
    assignToPlotAndSowingCalendar = "Assign to Plot & Sowing Calendar",
    targetPlot = "Target Plot",
    scheduledSowingDateLabel = "Sowing Date (YYYY-MM-DD)",
    generateCultivationBlueprintBtn = "Create 7-Stage Crop Schedule",
    chronologicalCropLifecycleHeader = "7-Stage Crop Schedule",
    markCompleted = "Mark Stage Completed",
    completedStatusBadge = "Completed ✓",
    updateFieldStatus = "Change Stage Status:",
    fieldExecutionNotes = "Your Field Notes",
    chemicalNpkProtocol = "Fertilizer (NPK)",
    organicBioNutrients = "Organic & Bio",
    calibratedDosageLabel = "Per-Hectare Rate",
    symptomDiagnosticAssistant = "Diagnose Crop Problem",
    describeSymptomsLabel = "Search symptoms (e.g. yellow leaf, soft rot, stem borer)",
    quickTapSymptomsLabel = "Quick-Tap Symptoms:",
    symptomLeafSpots = "Leaf Spots",
    symptomYellowing = "Yellowing",
    symptomWilting = "Soft Rot / Wilt",
    symptomStemBorer = "Stem / Pod Borer",
    analyzeSymptomsBtn = "Diagnose Now",
    simulateLeafPhotoBtn = "Scan Leaf Photo",
    selectCropFilter = "Showing Diseases & Pests For",
    pathologicalManagementCatalogHeader = "Treatment & Spray Guide",
    preventativeSprayCalendar = "Prevention",
    chemicalTreatmentPlan = "Chemical Spray",
    organicTreatmentPlan = "Organic Remedy",
    safetyPreHarvestIntervals = "Safety & Waiting Period (PHI)",
    noAdvisoryAlerts = "All caught up! No pending farm alerts.",
    restfulBackendEndpoint = "RESTful Backend Endpoint",
    cloudApiHostBaseUrl = "Cloud API Host Base URL",
    testConnectionBtn = "Test Connection",
    bhoomiTechStackSpecs = "Bhoomi Technical Stack Specifications",
    cultivatorSignIn = "Cultivator Sign In",
    passwordLabel = "Password",
    authenticatingLabel = "Signing in...",
    accessAdvisorySystemBtn = "Sign In",
    continueOfflineModeBtn = "Continue Offline (Local Farm Data)",
    newCultivatorRegisterPrompt = "New Farmer? Create Profile",
    cultivatorRegistrationTitle = "Cultivator Registration",
    completeRegistrationBtn = "Complete Registration",
    saveProfileLocallyBtn = "Save Profile Offline",
    cropCategoryLabel = "Crop Category",
    peakModalLabel = "Highest Price",
    avgModalLabel = "Average Price",
    priceSpreadLabel = "Min–Max Range",
    topMandiArrivalLabel = "Highest Arrival",
    soloMonocropNetLabel = "Single Crop Net Profit",
    intercropSystemNetLabel = "With Intercrop Net Profit",
    viewAgronomicProofBtn = "Why This Intercrop Works (ICAR/UAS Proof)",
    waterAvailabilityLabel = "Water Supply",
    croppingModeLabel = "Crop Type"
)

val KannadaStrings = BhoomiStrings(
    appTitle = "ಭೂಮಿ",
    appSubtitle = "ಬುದ್ಧಿವಂತ ಕೃಷಿ ನಿರ್ಧಾರ ಬೆಂಬಲ ವ್ಯವಸ್ಥೆ",
    // Short 1-line Kannada bottom-nav labels
    dashboard = "ಮುಖಪುಟ",
    market = "ಮಾರುಕಟ್ಟೆ",
    suitability = "ಬೆಳೆ ಆಯ್ಕೆ",
    blueprint = "ವೇಳಾಪಟ್ಟಿ",
    pathology = "ರೋಗ",
    cultivatorProfile = "ರೈತರ ಪ್ರೊಫೈಲ್",
    plotInfrastructure = "ಜಮೀನು ವಿವರಣೆ",
    nutrientSchedule = "ಗೊಬ್ಬರ ವೇಳಾಪಟ್ಟಿ",
    advisoryAlerts = "ಕೃಷಿ ಸಲಹಾ ಸೂಚನೆಗಳು",
    bharatVistaar = "ಭೂಮಿ ಧ್ವನಿ ಸಹಾಯಕ",
    settings = "ಸೆಟ್ಟಿಂಗ್ಸ್",
    language = "ಭಾಷೆ",
    selectLanguage = "ಅಪ್ಲಿಕೇಶನ್ ಭಾಷೆ ಆಯ್ಕೆಮಾಡಿ",
    applyLanguage = "ಭಾಷೆ ಉಳಿಸಿ",
    signOut = "ಸೈನ್ ಔಟ್",
    signIn = "ಸೈನ್ ಇನ್",
    register = "ನೋಂದಣಿ",
    save = "ಉಳಿಸಿ",
    cancel = "ರದ್ದುಮಾಡಿ",
    submit = "ಸಲ್ಲಿಸಿ",
    search = "ಹುಡುಕಿ",
    back = "ಹಿಂದಕ್ಕೆ",
    newPlot = "ಹೊಸ ಜಮೀನು",
    fullName = "ರೈತರ ಪೂರ್ಣ ಹೆಸರು",
    phoneNumber = "ಮೊಬೈಲ್ ಸಂಖ್ಯೆ",
    emailAddress = "ಇಮೇಲ್ ವಿಳಾಸ (ಐಚ್ಛಿಕ)",
    state = "ರಾಜ್ಯ",
    district = "ಜಿಲ್ಲೆ",
    geographicZone = "ಕೃಷಿ ಹವಾಮಾನ ವಲಯ",
    landholdingScale = "ಹಿಡುವಳಿ ಪ್ರಮಾಣ",
    surveyNumber = "ಸರ್ವೆ ನಂಬರ್",
    areaHectares = "ವಿಸ್ತೀರ್ಣ (ಹೆಕ್ಟೇರ್)",
    soilType = "ಮಣ್ಣಿನ ವಿಧ",
    irrigationSource = "ನೀರಾವರಿ ಮೂಲ",
    activeCrop = "ಪ್ರಸ್ತುತ ಬೆಳೆ",
    currentStatus = "ಪ್ರಸ್ತುತ ಸ್ಥಿತಿ",
    sowingDate = "ಬಿತ್ತನೆ ದಿನಾಂಕ",
    estimatedHarvest = "ನಿರೀಕ್ಷಿತ ಕೊಯ್ಲು",
    upcoming = "ಮುಂಬರುವ",
    due = "ಈಗ ಮಾಡಬೇಕಾದ",
    completed = "ಪೂರ್ಣಗೊಂಡಿದೆ",
    cloudSynced = "ಕ್ಲೌಡ್ ಸಿಂಕ್",
    offlineCache = "ಆಫ್‌ಲೈನ್ ಸಿದ್ಧ",
    verifiedRecommendationUnavailable = "ಪರಿಶೀಲಿಸಿದ ಶಿಫಾರಸು ಮಾಹಿತಿ ಲಭ್ಯವಿಲ್ಲ.",
    saveProfileSuccess = "ರೈತರ ಪ್ರೊಫೈಲ್ ಉಳಿಸಿ",
    plotHistoryTitle = "ಹಿಂದಿನ ಕೊಯ್ಲು ಇತಿಹಾಸ",
    recordPastHarvest = "ಹಿಂದಿನ ಕೊಯ್ಲು ದಾಖಲಿಸಿ",
    yieldRealized = "ಪಡೆದ ಇಳುವರಿ (ಕ್ವಿಂ/ಹೆ)",
    notes = "ಟಿಪ್ಪಣಿಗಳು",
    seasonalCycle = "ಋತುಮಾನ",
    sampleDataLabel = "ಮಾದರಿ ಡೇಟಾ",
    bhoomiAgronomicAdvisory = "ಭೂಮಿ ಕೃಷಿ ಸಲಹಾ ವ್ಯವಸ್ಥೆ",
    cloudIntegratedDecisionSupport = "ಆಫ್‌ಲೈನ್-ಮೊದಲ ಕೃಷಿ ಮಾರ್ಗದರ್ಶಿ",
    apiConnectedPhase1 = "ಆನ್‌ಲೈನ್ • ಸಿಂಕ್ ಆಗಿದೆ",
    apiConnectingPhase1 = "ಸಿಂಕ್ ಆಗುತ್ತಿದೆ...",
    apiOfflineLocalData = "ಆಫ್‌ಲೈನ್ • ಸ್ಥಳೀಯ ಡೇಟಾ",
    sampleDataNoticeDefault = "ಮಾದರಿ ಡೇಟಾ: APMC ಮಾರುಕಟ್ಟೆ ಬೆಲೆ ಮತ್ತು ICAR/UAS ಕೃಷಿ ಮಾಹಿತಿ.",
    namaskaraGreeting = "ನಮಸ್ಕಾರ",
    activeCultivationPlot = "ನಿಮ್ಮ ಕೃಷಿ ಜಮೀನುಗಳು",
    activeLifecycle = "ಸಕ್ರಿಯ ಬೆಳೆ",
    currentStageLabel = "ಪ್ರಸ್ತುತ ಹಂತ",
    viewStageByStageBlueprint = "7-ಹಂತದ ಬೇಸಾಯ ವೇಳಾಪಟ್ಟಿ ನೋಡಿ",
    nutrientScheduleSubtitle = "ಜಮೀನಿಗೆ ತಕ್ಕಂತೆ ಗೊಬ್ಬರ ಚೀಲಗಳ ಲೆಕ್ಕ",
    pathologyGuidance = "ರೋಗ ಮತ್ತು ಕೀಟ ನಿರ್ವಹಣೆ",
    pathologyGuidanceSubtitle = "ಎಲೆ ಫೋಟೋ ಸ್ಕ್ಯಾನ್ & 15L ಟ್ಯಾಂಕ್ ಪ್ರಮಾಣ",
    marketPriceDynamics = "ಹತ್ತಿರದ APMC ಮಾರುಕಟ್ಟೆ ಬೆಲೆ",
    marketPriceSubtitle = "ಮಂಡ್ಯ APMC ಭತ್ತ ₹2,390/ಕ್ವಿಂ • 20 ಬೆಳೆಗಳ ಬೆಲೆ ನೋಡಿ",
    bharatVistaarBannerTitle = "ಭೂಮಿ ಧ್ವನಿ ಸಹಾಯಕ (ಶೀಘ್ರದಲ್ಲೇ ಬರಲಿದೆ)",
    bharatVistaarBannerSubtitle = "ಕನ್ನಡದಲ್ಲಿ ಮಾತನಾಡಿ ಕೃಷಿ ಸಲಹೆ ಪಡೆಯಿರಿ.",
    totalLandRegistered = "ಒಟ್ಟು ನೋಂದಾಯಿತ ಭೂಮಿ",
    registerNewFarmPlot = "ಹೊಸ ಕೃಷಿ ಜಮೀನು ಸೇರಿಸಿ",
    plotNameLabel = "ಜಮೀನಿನ ಹೆಸರು (ಉದಾ: ಉತ್ತರ ಕಾಲುವೆ ಜಮೀನು)",
    villageTalukDistrictLabel = "ಗ್ರಾಮ / ತಾಲ್ಲೂಕು / ಜಿಲ್ಲೆ",
    latitudeLabel = "ಅಕ್ಷಾಂಶ (°N)",
    longitudeLabel = "ರೇಖಾಂಶ (°E)",
    useCurrentGpsLocation = "GPS ಸ್ಥಳ ಪಡೆಯಿರಿ",
    gpsLocationCaptured = "GPS ನಿರ್ದೇಶಾಂಕಗಳನ್ನು ಪಡೆಯಲಾಗಿದೆ",
    gpsUnavailableFallback = "GPS ಸಂಕೇತ ಲಭ್ಯವಿಲ್ಲ — ನಿರ್ದೇಶಾಂಕಗಳನ್ನು ನಮೂದಿಸಿ.",
    gpsPermissionDeniedFallback = "ಸ್ಥಳ ಅನುಮತಿ ನಿರಾಕರಿಸಲಾಗಿದೆ — ಕೈಯಾರೆ ನಮೂದಿಸಿ.",
    confirmAndGeotag = "ಜಮೀನು ಉಳಿಸಿ",
    registeredPlotsHeader = "ನೋಂದಾಯಿತ ಜಮೀನುಗಳು",
    noCropSelectedYet = "ಬೆಳೆ ಆಯ್ಕೆಯಾಗಿಲ್ಲ",
    noPreviousSeasonalLogs = "ಈ ಜಮೀನಿಗೆ ಹಿಂದಿನ ಬೆಳೆ ದಾಖಲೆಗಳಿಲ್ಲ.",
    recordHistoricalCultivationLog = "ಹಿಂದಿನ ಕೊಯ್ಲು ದಾಖಲಿಸಿ",
    cropVarietyCultivated = "ಬೆಳೆದ ಬೆಳೆ / ತಳಿ",
    seasonExampleLabel = "ಋತು (ಉದಾ: ಮುಂಗಾರು 2024)",
    marketIntelligenceTitle = "APMC ಮಾರುಕಟ್ಟೆ ಬೆಲೆಗಳು",
    selectCommodity = "ಬೆಳೆ ಆಯ್ಕೆಮಾಡಿ",
    longitudinalModalPriceTrends = "ಸಗಟು ಮಾದರಿ ಬೆಲೆ ಮತ್ತು ಏರಿಳಿತ ಚಾರ್ಟ್",
    wholesaleModalPricePerQuintal = "ಮಾದರಿ ಬೆಲೆ ಮತ್ತು ಕನಿಷ್ಠ-ಗರಿಷ್ಠ ಶ್ರೇಣಿ • ಬಾರ್ ಒತ್ತಿ ನೋಡಿ",
    wholesaleMandiArrivalsHeader = "APMC ಮಂಡಿ ಬೆಲೆ ವಿವರಗಳು",
    monthlyArrivalsLabel = "ಆವಕ",
    demandIndexLabel = "ಬೇಡಿಕೆ",
    cropAndVarietySuitability = "ನಿಮ್ಮ ಜಮೀನಿಗೆ ಉತ್ತಮ ಬೆಳೆ ಆಯ್ಕೆ",
    cultivatorInputParameters = "ನಿಮ್ಮ ಜಮೀನಿಗೆ ಉತ್ತಮ ಬೆಳೆ ಆಯ್ಕೆ",
    interactiveEvaluation = "ಮಣ್ಣು ಮತ್ತು ನೀರಿಗೆ ಹೊಂದಾಣಿಕೆ",
    selectRegisteredPlot = "ಜಮೀನು ಆಯ್ಕೆಮಾಡಿ:",
    plotSoilProfile = "ಮಣ್ಣಿನ ವಿಧ:",
    recommendedVarietiesHeader = "ಶಿಫಾರಸು ಮಾಡಲಾದ ಬೆಳೆಗಳು ಮತ್ತು ಮಿಶ್ರಬೆಳೆ ಆದಾಯ",
    selectForCultivationBlueprint = "ಈ ಬೆಳೆಗೆ 7-ಹಂತದ ವೇಳಾಪಟ್ಟಿ ಪ್ರಾರಂಭಿಸಿ",
    cropAndVarietyConfirmation = "ಬೆಳೆ ಮತ್ತು ಬಿತ್ತನೆ ದಿನಾಂಕ ದೃಢೀಕರಣ",
    selectedVarietySpecifications = "ಆಯ್ಕೆಮಾಡಿದ ತಳಿಯ ವಿವರಗಳು",
    assignToPlotAndSowingCalendar = "ಜಮೀನು ಮತ್ತು ಬಿತ್ತನೆ ದಿನಾಂಕ ನಿಗದಿಪಡಿಸಿ",
    targetPlot = "ಉದ್ದೇಶಿತ ಜಮೀನು",
    scheduledSowingDateLabel = "ಬಿತ್ತನೆ ದಿನಾಂಕ (YYYY-MM-DD)",
    generateCultivationBlueprintBtn = "7-ಹಂತದ ವೇಳಾಪಟ್ಟಿ ರಚಿಸಿ",
    chronologicalCropLifecycleHeader = "7-ಹಂತದ ಬೆಳೆ ವೇಳಾಪಟ್ಟಿ",
    markCompleted = "ಪೂರ್ಣಗೊಂಡಿದೆ ಎಂದು ಗುರುತಿಸಿ",
    completedStatusBadge = "ಪೂರ್ಣಗೊಂಡಿದೆ ✓",
    updateFieldStatus = "ಹಂತದ ಸ್ಥಿತಿ ಬದಲಾಯಿಸಿ:",
    fieldExecutionNotes = "ನಿಮ್ಮ ಕ್ಷೇತ್ರ ಟಿಪ್ಪಣಿಗಳು",
    chemicalNpkProtocol = "ರಾಸಾಯನಿಕ ಗೊಬ್ಬರ (NPK)",
    organicBioNutrients = "ಸಾವಯವ ಗೊಬ್ಬರ",
    calibratedDosageLabel = "ಪ್ರತಿ ಹೆಕ್ಟೇರ್ ಪ್ರಮಾಣ",
    symptomDiagnosticAssistant = "ರೋಗ ಮತ್ತು ಕೀಟ ಪತ್ತೆ",
    describeSymptomsLabel = "ರೋಗ ಲಕ್ಷಣ ಹುಡುಕಿ (ಉದಾ: ಹಳದಿ ಎಲೆ, ಬಾಡು ಕೊಳೆ)",
    quickTapSymptomsLabel = "ತ್ವರಿತ ಲಕ್ಷಣ ಆಯ್ಕೆ:",
    symptomLeafSpots = "ಎಲೆ ಚುಕ್ಕೆ",
    symptomYellowing = "ಹಳದಿ ಎಲೆ",
    symptomWilting = "ಬಾಡು ಕೊಳೆ / ಸೊರಗು",
    symptomStemBorer = "ಕಾಂಡ / ಕಾಯಿ ಕೊರಕ",
    analyzeSymptomsBtn = "ರೋಗ ಪತ್ತೆ ಮಾಡಿ",
    simulateLeafPhotoBtn = "ಎಲೆ ಫೋಟೋ ಸ್ಕ್ಯಾನ್",
    selectCropFilter = "ಬೆಳೆ ಆಯ್ಕೆ",
    pathologicalManagementCatalogHeader = "ಚಿಕಿತ್ಸೆ ಮತ್ತು ಸಿಂಪಡಣೆ ಮಾರ್ಗದರ್ಶಿ",
    preventativeSprayCalendar = "ಮುನ್ನೆಚ್ಚರಿಕೆ",
    chemicalTreatmentPlan = "ರಾಸಾಯನಿಕ ಸಿಂಪಡಣೆ",
    organicTreatmentPlan = "ಸಾವಯವ ಪರಿಹಾರ",
    safetyPreHarvestIntervals = "ಸುರಕ್ಷತೆ & ಕಾಯುವ ಅವಧಿ",
    noAdvisoryAlerts = "ಯಾವುದೇ ಬಾಕಿ ಸಲಹಾ ಸೂಚನೆಗಳಿಲ್ಲ.",
    restfulBackendEndpoint = "RESTful ಬ್ಯಾಕೆಂಡ್ ಎಂಡ್‌ಪಾಯಿಂಟ್",
    cloudApiHostBaseUrl = "ಕ್ಲೌಡ್ API ಮೂಲ URL",
    testConnectionBtn = "ಸಂಪರ್ಕ ಪರೀಕ್ಷಿಸಿ",
    bhoomiTechStackSpecs = "ಭೂಮಿ ತಾಂತ್ರಿಕ ಸಂರಚನೆ ವಿವರಗಳು",
    cultivatorSignIn = "ರೈತರ ಸೈನ್ ಇನ್",
    passwordLabel = "ಪಾಸ್‌ವರ್ಡ್",
    authenticatingLabel = "ದೃಢೀಕರಿಸಲಾಗುತ್ತಿದೆ...",
    accessAdvisorySystemBtn = "ಸೈನ್ ಇನ್ ಮಾಡಿ",
    continueOfflineModeBtn = "ಆಫ್‌ಲೈನ್ ಮೋಡ್‌ನಲ್ಲಿ ಮುಂದುವರಿಯಿರಿ",
    newCultivatorRegisterPrompt = "ಹೊಸ ರೈತರೇ? ಪ್ರೊಫೈಲ್ ನೋಂದಾಯಿಸಿ",
    cultivatorRegistrationTitle = "ರೈತರ ನೋಂದಣಿ",
    completeRegistrationBtn = "ನೋಂದಣಿ ಪೂರ್ಣಗೊಳಿಸಿ",
    saveProfileLocallyBtn = "ಸ್ಥಳೀಯವಾಗಿ ಉಳಿಸಿ (ಆಫ್‌ಲೈನ್)",
    cropCategoryLabel = "ಬೆಳೆ ವರ್ಗ",
    peakModalLabel = "ಗರಿಷ್ಠ ಬೆಲೆ",
    avgModalLabel = "ಸರಾಸರಿ ಬೆಲೆ",
    priceSpreadLabel = "ಕನಿಷ್ಠ–ಗರಿಷ್ಠ",
    topMandiArrivalLabel = "ಗರಿಷ್ಠ ಆವಕ",
    soloMonocropNetLabel = "ಏಕಬೆಳೆ ನಿವ್ವಳ ಲಾಭ",
    intercropSystemNetLabel = "ಮಿಶ್ರಬೆಳೆ ನಿವ್ವಳ ಲಾಭ",
    viewAgronomicProofBtn = "ಮಿಶ್ರಬೆಳೆ ಲಾಭದ ವಿವರ (ICAR/UAS)",
    waterAvailabilityLabel = "ನೀರಿನ ಲಭ್ಯತೆ",
    croppingModeLabel = "ಬೆಳೆ ವಿಧ",
    demoDataChipLabel = "ಮಾದರಿ ಡೇಟಾ",
    dueThisWeekLabel = "ಈ ವಾರ ಮಾಡಬೇಕಾದ ಕೆಲಸ",
    stageProgressFormat = "ಹಂತ %d / %d",
    actionStepsHeader = "ಮಾಡಬೇಕಾದ ಕೆಲಸಗಳು",
    inputsNeededHeader = "ಅಗತ್ಯ ಸಾಮಗ್ರಿ & ನೀರು",
    totalForYourPlotLabel = "ನಿಮ್ಮ ಜಮೀನಿಗೆ ಒಟ್ಟು ಪ್ರಮಾಣ",
    perHectareReferenceLabel = "ಪ್ರತಿ ಹೆಕ್ಟೇರ್ ದರ",
    knapsack15LDosageLabel = "15 ಲೀಟರ್ ಸ್ಪ್ರೇಯರ್ ಟ್ಯಾಂಕ್‌ಗೆ",
    plotFiltersSummaryPrefix = "ಜಮೀನು ಫಿಲ್ಟರ್",
    editFiltersLabel = "ಬದಲಿಸಿ",
    hideFiltersLabel = "ಮುಚ್ಚಿ",
    myPlotCropsLabel = "ನನ್ನ ಜಮೀನಿನ ಬೆಳೆಗಳು",
    searchCropsPlaceholder = "ಬೆಳೆ ಹುಡುಕಿ (ಉದಾ: ಭತ್ತ, ಅಡಿಕೆ, ರಾಗಿ)...",
    sortNearestMarket = "ಹತ್ತಿರದ ಮಂಡಿ",
    sortHighestPrice = "ಗರಿಷ್ಠ ಬೆಲೆ",
    scanOrUploadLeafBtn = "ಎಲೆ ಫೋಟೋ ತೆಗೆಯಿರಿ / ಅಪ್‌ಲೋಡ್ ಮಾಡಿ",
    takeCameraPhotoBtn = "ಕ್ಯಾಮೆರಾ",
    pickGalleryPhotoBtn = "ಗ್ಯಾಲರಿ",
    tabPrevent = "ತಡೆಗಟ್ಟುವಿಕೆ",
    tabChemical = "ರಾಸಾಯನಿಕ",
    tabOrganic = "ಸಾವಯವ",
    tabSafetyPhi = "ಸುರಕ್ಷತೆ",
    areaUnitsTitle = "ಭೂ ವಿಸ್ತೀರ್ಣ ಮಾಪನ",
    unitHectares = "ಹೆಕ್ಟೇರ್ (ha)",
    unitAcres = "ಎಕರೆ (Acres)",
    priceUnitsTitle = "ಮಾರುಕಟ್ಟೆ ಬೆಲೆ ಮಾಪನ",
    unitPerQuintal = "₹ / ಕ್ವಿಂಟಾಲ್ (100 kg)",
    unitPerKg = "₹ / ಕೆ.ಜಿ (kg)",
    voiceReadAloudTitle = "ಧ್ವನಿ ಓದುವಿಕೆ (TTS)",
    voiceReadAloudSubtitle = "ಬೆಳೆ ಹಂತಗಳು, ಗೊಬ್ಬರ ಮತ್ತು ಸಿಂಪಡಣೆ ಮಾಹಿತಿಯನ್ನು ಧ್ವನಿಯಲ್ಲಿ ಕೇಳಿ",
    offlineSyncNowTitle = "ಆಫ್‌ಲೈನ್ ಡೇಟಾ ಮತ್ತು ಸಿಂಕ್",
    syncNowBtn = "ಈಗ ಸಿಂಕ್ ಮಾಡಿ",
    lastSyncedPrefix = "ಕೊನೆಯ ಸಿಂಕ್",
    developerOptionsTitle = "ಡೆವಲಪರ್ ಆಯ್ಕೆಗಳು",
    tapVersionToUnlockHint = "ಡೆವಲಪರ್ ಆಯ್ಕೆಗಳಿಗಾಗಿ ಆವೃತ್ತಿಯ ಮೇಲೆ 5 ಬಾರಿ ಒತ್ತಿರಿ",
    markDoneBtn = "ಪೂರ್ಣಗೊಳಿಸಿ",
    listenAloudLabel = "ಕೇಳಿ",
    activeBadgeShort = "ಸಕ್ರಿಯ",
    editPlotLabel = "ತಿದ್ದುಪಡಿ",
    deletePlotLabel = "ಅಳಿಸಿ",
    editFarmPlotTitle = "ಜಮೀನು ವಿವರ ತಿದ್ದುಪಡಿ",
    updatePlotBtn = "ಜಮೀನು ನವೀಕರಿಸಿ",
    deletePlotConfirmTitle = "ಜಮೀನು ಅಳಿಸಬೇಕೇ?",
    deletePlotConfirmBody = "\"%s\" ಜಮೀನನ್ನು ಅಳಿಸಬೇಕೇ? ಇದರಿಂದ ಈ ಜಮೀನು ಮತ್ತು ಅದರ ಬೆಳೆ ವೇಳಾಪಟ್ಟಿ ಅಳಿಸಲ್ಪಡುತ್ತದೆ.",
    emptyPlotsTitle = "ಯಾವುದೇ ಜಮೀನು ನೋಂದಾಯಿಸಲಾಗಿಲ್ಲ",
    emptyPlotsSubtitle = "ಮಣ್ಣಿಗೆ ಸೂಕ್ತವಾದ ಬೆಳೆ ಶಿಫಾರಸು ಮತ್ತು ಗೊಬ್ಬರ ಪ್ರಮಾಣ ಪಡೆಯಲು ನಿಮ್ಮ ಮೊದಲ ಜಮೀನನ್ನು ಸೇರಿಸಿ.",
    addFirstPlotBtn = "ಮೊದಲ ಜಮೀನು ಸೇರಿಸಿ",
    topMatchBadge = "ಉತ್ತಮ ಹೊಂದಾಣಿಕೆ",
    goodMatchBadge = "ಸೂಕ್ತ",
    moderateMatchBadge = "ಮಧ್ಯಮ"
)

val HindiStrings = BhoomiStrings(
    appTitle = "भूमि",
    appSubtitle = "बुद्धिमान कृषि निर्णय समर्थन प्रणाली",
    dashboard = "होम",
    market = "मंडी",
    suitability = "फसल चयन",
    blueprint = "समय-सारणी",
    pathology = "रोग उपचार",
    cultivatorProfile = "किसान प्रोफ़ाइल",
    plotInfrastructure = "खेत विवरण",
    nutrientSchedule = "उर्वरक अनुसूची",
    advisoryAlerts = "कृषि सलाह सूचनाएं",
    bharatVistaar = "भूमि वॉइस सहायक",
    settings = "सेटिंग्स",
    language = "भाषा",
    selectLanguage = "ऐप की भाषा चुनें",
    applyLanguage = "भाषा लागू करें",
    signOut = "लॉग आउट",
    signIn = "लॉग इन",
    register = "पंजीकरण",
    save = "सहेजें",
    cancel = "रद्द करें",
    submit = "जमा करें",
    search = "खोजें",
    back = "वापस",
    newPlot = "नया खेत",
    fullName = "किसान का पूरा नाम",
    phoneNumber = "फ़ोन नंबर",
    emailAddress = "ईमेल पता (वैकल्पिक)",
    state = "राज्य",
    district = "ज़िला",
    geographicZone = "कृषि-जलवायु क्षेत्र",
    landholdingScale = "जोत का पैमाना",
    surveyNumber = "खसरा / सर्वे नंबर",
    areaHectares = "क्षेत्रफल (हेक्टेयर)",
    soilType = "मिट्टी का प्रकार",
    irrigationSource = "सिंचाई का स्रोत",
    activeCrop = "वर्तमान फसल",
    currentStatus = "वर्तमान स्थिति",
    sowingDate = "बुवाई तारीख",
    estimatedHarvest = "अनुमानित कटाई",
    upcoming = "आगामी",
    due = "अभी करें",
    completed = "पूर्ण",
    cloudSynced = "क्लाउड सिंक",
    offlineCache = "ऑफ़लाइन तैयार",
    verifiedRecommendationUnavailable = "सत्यापित अनुशंसा डेटा उपलब्ध नहीं है।",
    saveProfileSuccess = "किसान प्रोफ़ाइल सहेजें",
    plotHistoryTitle = "पिछली फसलों का रिकॉर्ड",
    recordPastHarvest = "पिछली फसल दर्ज करें",
    yieldRealized = "प्राप्त उपज (क्विं/हे)",
    notes = "टिप्पणी",
    seasonalCycle = "मौसम",
    sampleDataLabel = "डेमो डेटा",
    bhoomiAgronomicAdvisory = "भूमि कृषि सलाहकार प्रणाली",
    cloudIntegratedDecisionSupport = "ऑफ़लाइन-प्रथम कृषि मार्गदर्शक",
    apiConnectedPhase1 = "ऑनलाइन • सिंक सक्रिय",
    apiConnectingPhase1 = "सिंक हो रहा है...",
    apiOfflineLocalData = "ऑफ़लाइन • स्थानीय डेटा",
    sampleDataNoticeDefault = "डेमो डेटा: APMC मंडी भाव और ICAR/UAS पैकेज लोड हैं।",
    namaskaraGreeting = "नमस्कार",
    activeCultivationPlot = "आपके कृषि खेत",
    activeLifecycle = "सक्रिय फसल",
    currentStageLabel = "वर्तमान चरण",
    viewStageByStageBlueprint = "7-चरण खेती समय-सारणी देखें",
    nutrientScheduleSubtitle = "खेत के अनुसार खाद बोरी की गणना",
    pathologyGuidance = "रोग एवं कीट उपचार",
    pathologyGuidanceSubtitle = "पत्ती फोटो स्कैन और 15L टैंक खुराक",
    marketPriceDynamics = "नज़दीकी APMC मंडी भाव",
    marketPriceSubtitle = "मांड्या APMC धान ₹2,390/क्विं • 20 फसलों के भाव देखें",
    bharatVistaarBannerTitle = "भूमि वॉइस सहायक (जल्द आ रहा है)",
    bharatVistaarBannerSubtitle = "कन्नड़, हिंदी या अंग्रेजी में बोलकर कृषि सलाह पाएं।",
    totalLandRegistered = "कुल पंजीकृत भूमि",
    registerNewFarmPlot = "नया कृषि खेत जोड़ें",
    plotNameLabel = "खेत का नाम (उदा: उत्तरी नहर खेत)",
    villageTalukDistrictLabel = "गाँव / तहसील / ज़िला",
    latitudeLabel = "अक्षांश (°N)",
    longitudeLabel = "देशांतर (°E)",
    useCurrentGpsLocation = "GPS स्थान प्राप्त करें",
    gpsLocationCaptured = "डिवाइस GPS निर्देशांक प्राप्त हुए",
    gpsUnavailableFallback = "GPS सिग्नल अनुपलब्ध — कृपया निर्देशांक दर्ज करें।",
    gpsPermissionDeniedFallback = "स्थान अनुमति अस्वीकृत — मैन्युअल रूप से दर्ज करें।",
    confirmAndGeotag = "खेत सहेजें",
    registeredPlotsHeader = "पंजीकृत खेत",
    noCropSelectedYet = "कोई फसल नहीं चुनी गई",
    noPreviousSeasonalLogs = "इस खेत के लिए कोई पिछला रिकॉर्ड नहीं है।",
    recordHistoricalCultivationLog = "पिछली फसल का रिकॉर्ड जोड़ें",
    cropVarietyCultivated = "बोई गई फसल / किस्म",
    seasonExampleLabel = "मौसम (उदा: रबी 2024)",
    marketIntelligenceTitle = "APMC मंडी भाव",
    selectCommodity = "फसल चुनें",
    longitudinalModalPriceTrends = "थोक मॉडल मूल्य और अस्थिरता चार्ट",
    wholesaleModalPricePerQuintal = "मॉडल मूल्य बनाम न्यूनतम-अधिकतम सीमा • बार पर टैप करें",
    wholesaleMandiArrivalsHeader = "APMC मंडी बेंचमार्क",
    monthlyArrivalsLabel = "आवक",
    demandIndexLabel = "मांग",
    cropAndVarietySuitability = "अपने खेत के लिए सर्वोत्तम फसल चुनें",
    cultivatorInputParameters = "अपने खेत के लिए सर्वोत्तम फसल चुनें",
    interactiveEvaluation = "मिट्टी और पानी के अनुसार मिलान",
    selectRegisteredPlot = "खेत चुनें:",
    plotSoilProfile = "मिट्टी का प्रकार:",
    recommendedVarietiesHeader = "शीर्ष अनुशंसित फसलें और अंतर्फसल लाभ",
    selectForCultivationBlueprint = "इस फसल के लिए 7-चरण सारणी शुरू करें",
    cropAndVarietyConfirmation = "फसल और बुवाई तिथि की पुष्टि",
    selectedVarietySpecifications = "चयनित किस्म का विवरण",
    assignToPlotAndSowingCalendar = "खेत और बुवाई कैलेंडर चुनें",
    targetPlot = "लक्षित खेत",
    scheduledSowingDateLabel = "बुवाई तिथि (YYYY-MM-DD)",
    generateCultivationBlueprintBtn = "7-चरण खेती सारणी बनाएं",
    chronologicalCropLifecycleHeader = "7-चरण फसल समय-सारणी",
    markCompleted = "चरण पूर्ण चिह्नित करें",
    completedStatusBadge = "पूर्ण ✓",
    updateFieldStatus = "चरण स्थिति बदलें:",
    fieldExecutionNotes = "खेत कार्य टिप्पणी",
    chemicalNpkProtocol = "रासायनिक खाद (NPK)",
    organicBioNutrients = "जैविक खाद",
    calibratedDosageLabel = "प्रति हेक्टेयर दर",
    symptomDiagnosticAssistant = "फसल रोग निदान",
    describeSymptomsLabel = "लक्षण खोजें (उदा: पीली पत्ती, सड़न, तना छेदक)",
    quickTapSymptomsLabel = "त्वरित लक्षण चयन:",
    symptomLeafSpots = "पत्ती धब्बे",
    symptomYellowing = "पीलापन",
    symptomWilting = "मृदु सड़न / मुरझाना",
    symptomStemBorer = "तना / फली छेदक",
    analyzeSymptomsBtn = "निदान करें",
    simulateLeafPhotoBtn = "पत्ती फोटो स्कैन",
    selectCropFilter = "फसल चुनें",
    pathologicalManagementCatalogHeader = "उपचार और छिड़काव मार्गदर्शिका",
    preventativeSprayCalendar = "रोकथाम",
    chemicalTreatmentPlan = "रासायनिक छिड़काव",
    organicTreatmentPlan = "जैविक उपचार",
    safetyPreHarvestIntervals = "सुरक्षा और प्रतीक्षा अवधि (PHI)",
    noAdvisoryAlerts = "इस समय कोई लंबित सलाह सूचना नहीं है।",
    restfulBackendEndpoint = "RESTful बैकएंड एंडपॉइंट",
    cloudApiHostBaseUrl = "क्लाउड API होस्ट बेस URL",
    testConnectionBtn = "कनेक्शन जांचें",
    bhoomiTechStackSpecs = "भूमि तकनीकी स्टैक विनिर्देश",
    cultivatorSignIn = "किसान साइन इन",
    passwordLabel = "पासवर्ड",
    authenticatingLabel = "प्रमाणीकरण हो रहा है...",
    accessAdvisorySystemBtn = "साइन इन करें",
    continueOfflineModeBtn = "ऑफ़लाइन मोड में जारी रखें",
    newCultivatorRegisterPrompt = "नए किसान? प्रोफ़ाइल पंजीकृत करें",
    cultivatorRegistrationTitle = "किसान पंजीकरण",
    completeRegistrationBtn = "पंजीकरण पूरा करें",
    saveProfileLocallyBtn = "प्रोफ़ाइल ऑफ़लाइन सहेजें",
    cropCategoryLabel = "फसल श्रेणी",
    peakModalLabel = "उच्चतम भाव",
    avgModalLabel = "औसत भाव",
    priceSpreadLabel = "न्यूनतम–अधिकतम",
    topMandiArrivalLabel = "शीर्ष आवक",
    soloMonocropNetLabel = "एकल फसल शुद्ध लाभ",
    intercropSystemNetLabel = "अंतर्फसल शुद्ध लाभ",
    viewAgronomicProofBtn = "अंतर्फसल लाभ प्रमाण (ICAR/UAS)",
    waterAvailabilityLabel = "जल उपलब्धता",
    croppingModeLabel = "फसल प्रकार",
    demoDataChipLabel = "डेमो डेटा",
    dueThisWeekLabel = "इस सप्ताह का कार्य",
    stageProgressFormat = "चरण %d / %d",
    actionStepsHeader = "मुख्य कार्य चरण",
    inputsNeededHeader = "आवश्यक सामग्री और सिंचाई",
    totalForYourPlotLabel = "आपके खेत के लिए कुल मात्रा",
    perHectareReferenceLabel = "प्रति हेक्टेयर दर",
    knapsack15LDosageLabel = "15 लीटर स्प्रेयर टैंक के लिए",
    plotFiltersSummaryPrefix = "खेत फ़िल्टर",
    editFiltersLabel = "बदलें",
    hideFiltersLabel = "बंद करें",
    myPlotCropsLabel = "मेरे खेत की फसलें",
    searchCropsPlaceholder = "फसल खोजें (उदा: धान, सुपारी, रागी)...",
    sortNearestMarket = "नज़दीकी मंडी",
    sortHighestPrice = "उच्चतम भाव",
    scanOrUploadLeafBtn = "पत्ती फोटो लें / अपलोड करें",
    takeCameraPhotoBtn = "कैमरा",
    pickGalleryPhotoBtn = "गैलरी",
    tabPrevent = "रोकथाम",
    tabChemical = "रासायनिक",
    tabOrganic = "जैविक",
    tabSafetyPhi = "सुरक्षा / PHI",
    areaUnitsTitle = "भूमि क्षेत्रफल इकाई",
    unitHectares = "हेक्टेयर (ha)",
    unitAcres = "एकड़ (Acres)",
    priceUnitsTitle = "मंडी मूल्य इकाई",
    unitPerQuintal = "₹ / क्विंटल (100 kg)",
    unitPerKg = "₹ / कि.ग्रा (kg)",
    voiceReadAloudTitle = "आवाज़ में सुनें (TTS)",
    voiceReadAloudSubtitle = "फसल कार्य, खाद मात्रा और छिड़काव निर्देश अपनी भाषा में सुनें",
    offlineSyncNowTitle = "ऑफ़लाइन डेटा और क्लाउड सिंक",
    syncNowBtn = "अभी सिंक करें",
    lastSyncedPrefix = "अंतिम सिंक",
    developerOptionsTitle = "डेवलपर विकल्प",
    tapVersionToUnlockHint = "डेवलपर विकल्पों के लिए संस्करण पर 5 बार टैप करें",
    markDoneBtn = "पूर्ण करें",
    listenAloudLabel = "सुनें",
    activeBadgeShort = "सक्रिय",
    editPlotLabel = "संपादित करें",
    deletePlotLabel = "हटाएं",
    editFarmPlotTitle = "खेत विवरण संपादित करें",
    updatePlotBtn = "खेत अपडेट करें",
    deletePlotConfirmTitle = "खेत हटाएं?",
    deletePlotConfirmBody = "क्या आप \"%s\" को हटाना चाहते हैं? इससे यह खेत और इसकी समय-सारणी हट जाएगी।",
    emptyPlotsTitle = "कोई खेत पंजीकृत नहीं है",
    emptyPlotsSubtitle = "मिट्टी के अनुसार फसल सुझाव और खाद की सटीक मात्रा जानने के लिए अपना पहला खेत जोड़ें।",
    addFirstPlotBtn = "पहला खेत जोड़ें",
    topMatchBadge = "सर्वोत्तम मिलान",
    goodMatchBadge = "उचित मिलान",
    moderateMatchBadge = "सामान्य"
)

object LocalizationManager {
    fun getStrings(language: AppLanguage): BhoomiStrings {
        return when (language) {
            AppLanguage.ENGLISH -> EnglishStrings
            AppLanguage.KANNADA -> KannadaStrings
            AppLanguage.HINDI -> HindiStrings
        }
    }
}

/**
 * Helper object for Phase 3 & Phase 4:
 * - Translates agronomic content (crops, seasons, soils, water levels, stage titles) into Kannada & Hindi
 * - Formats ISO dates into friendly calendar dates & computes stage/harvest calendar windows
 * - Auto-scales per-hectare fertilizer & spray dosages to the farmer's active plot area (ha or acres) and 15L knapsack tank
 */
object AgronomicContentLocalizer {

    fun normalizePlotName(rawName: String): String {
        val trimmed = rawName.trim()
        if (trimmed.isEmpty()) return "Farm Plot"
        return trimmed.split(" ").joinToString(" ") { word ->
            word.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }
        }
    }

    fun formatArea(areaHa: Double, useAcres: Boolean, lang: AppLanguage = AppLanguage.ENGLISH): String {
        return if (useAcres) {
            val acres = areaHa * 2.47105
            val unit = when (lang) {
                AppLanguage.KANNADA -> "ಎಕರೆ"
                AppLanguage.HINDI -> "एकड़"
                AppLanguage.ENGLISH -> "ac"
            }
            "${String.format(Locale.US, "%.2f", acres)} $unit"
        } else {
            val unit = when (lang) {
                AppLanguage.KANNADA -> "ಹೆ"
                AppLanguage.HINDI -> "हे"
                AppLanguage.ENGLISH -> "ha"
            }
            "${String.format(Locale.US, "%.2f", areaHa)} $unit"
        }
    }

    fun computeLandholdingScaleFromHa(totalHa: Double, lang: AppLanguage = AppLanguage.ENGLISH): String {
        return when {
            totalHa < 1.0 -> when (lang) {
                AppLanguage.KANNADA -> "ಅತಿ ಸಣ್ಣ ಹಿಡುವಳಿ (<1 ಹೆ)"
                AppLanguage.HINDI -> "सीमांत जोत (<1 हे)"
                AppLanguage.ENGLISH -> "Marginal (< 1.0 ha)"
            }
            totalHa <= 2.0 -> when (lang) {
                AppLanguage.KANNADA -> "ಸಣ್ಣ ಹಿಡುವಳಿ (1–2 ಹೆ)"
                AppLanguage.HINDI -> "छोटी जोत (1–2 हे)"
                AppLanguage.ENGLISH -> "Small (1.0 – 2.0 ha)"
            }
            totalHa <= 4.0 -> when (lang) {
                AppLanguage.KANNADA -> "ಅರೆ-ಮಧ್ಯಮ ಹಿಡುವಳಿ (2–4 ಹೆ)"
                AppLanguage.HINDI -> "अर्ध-मध्यम जोत (2–4 हे)"
                AppLanguage.ENGLISH -> "Semi-Medium (2.0 – 4.0 ha)"
            }
            totalHa <= 10.0 -> when (lang) {
                AppLanguage.KANNADA -> "ಮಧ್ಯಮ ಹಿಡುವಳಿ (4–10 ಹೆ)"
                AppLanguage.HINDI -> "मध्यम जोत (4–10 हे)"
                AppLanguage.ENGLISH -> "Medium (4.0 – 10.0 ha)"
            }
            else -> when (lang) {
                AppLanguage.KANNADA -> "ದೊಡ್ಡ ಹಿಡುವಳಿ (>10 ಹೆ)"
                AppLanguage.HINDI -> "बड़ी जोत (>10 हे)"
                AppLanguage.ENGLISH -> "Large (> 10.0 ha)"
            }
        }
    }

    fun localizeCropName(rawName: String, lang: AppLanguage): String {
        val lower = rawName.lowercase()
        return when (lang) {
            AppLanguage.ENGLISH -> rawName.substringBefore(" (").trim().ifEmpty { rawName }
            AppLanguage.KANNADA -> when {
                lower.contains("paddy") || lower.contains("rice") -> "ಭತ್ತ (Paddy)"
                lower.contains("areca") -> "ಅಡಿಕೆ (Arecanut)"
                lower.contains("coffee") -> "ಕಾಫಿ (Coffee)"
                lower.contains("pepper") -> "ಕಾಳುಮೆಣಸು (Black Pepper)"
                lower.contains("cardamom") -> "ಏಲಕ್ಕಿ (Cardamom)"
                lower.contains("vanilla") -> "ವೆನಿಲ್ಲಾ (Vanilla)"
                lower.contains("cocoa") -> "ಕೋಕೋ (Cocoa)"
                lower.contains("coconut") -> "ತೆಂಗು (Coconut)"
                lower.contains("nutmeg") -> "ಜಾಯಿಕಾಯಿ (Nutmeg)"
                lower.contains("banana") -> "ಬಾಳೆ (Banana)"
                lower.contains("ginger") -> "ಶುಂಠಿ (Ginger)"
                lower.contains("turmeric") -> "ಅರಿಶಿನ (Turmeric)"
                lower.contains("sugarcane") -> "ಕಬ್ಬು (Sugarcane)"
                lower.contains("chilli") || lower.contains("byadgi") -> "ಬ್ಯಾಡಗಿ ಮೆಣಸಿನಕಾಯಿ (Chilli)"
                lower.contains("tomato") -> "ಟೊಮೆಟೊ (Tomato)"
                lower.contains("cotton") -> "ಹತ್ತಿ (Cotton)"
                lower.contains("maize") || lower.contains("corn") -> "ಮೆಕ್ಕೆಜೋಳ (Maize)"
                lower.contains("ragi") || lower.contains("finger millet") -> "ರಾಗಿ (Ragi)"
                lower.contains("redgram") || lower.contains("tur") -> "ತೊಗರಿ (Redgram / Tur)"
                lower.contains("groundnut") -> "ಶೇಂಗಾ / ನೆಲಗಡಲೆ (Groundnut)"
                else -> rawName
            }
            AppLanguage.HINDI -> when {
                lower.contains("paddy") || lower.contains("rice") -> "धान (Paddy)"
                lower.contains("areca") -> "सुपारी (Arecanut)"
                lower.contains("coffee") -> "कॉफ़ी (Coffee)"
                lower.contains("pepper") -> "काली मिर्च (Black Pepper)"
                lower.contains("cardamom") -> "इलायची (Cardamom)"
                lower.contains("vanilla") -> "वैनिला (Vanilla)"
                lower.contains("cocoa") -> "कोको (Cocoa)"
                lower.contains("coconut") -> "नारियल (Coconut)"
                lower.contains("nutmeg") -> "जायफल (Nutmeg)"
                lower.contains("banana") -> "केला (Banana)"
                lower.contains("ginger") -> "अदरक (Ginger)"
                lower.contains("turmeric") -> "हल्दी (Turmeric)"
                lower.contains("sugarcane") -> "गन्ना (Sugarcane)"
                lower.contains("chilli") || lower.contains("byadgi") -> "मिर्च (Chilli)"
                lower.contains("tomato") -> "टमाटर (Tomato)"
                lower.contains("cotton") -> "कपास (Cotton)"
                lower.contains("maize") || lower.contains("corn") -> "मक्का (Maize)"
                lower.contains("ragi") || lower.contains("finger millet") -> "रागी (Finger Millet)"
                lower.contains("redgram") || lower.contains("tur") -> "अरहर / तूर (Redgram)"
                lower.contains("groundnut") -> "मूंगफली (Groundnut)"
                else -> rawName
            }
        }
    }

    fun localizeSeason(rawSeason: String, lang: AppLanguage): String {
        val lower = rawSeason.lowercase()
        return when (lang) {
            AppLanguage.ENGLISH -> when {
                lower.contains("all") -> "All Seasons"
                lower.contains("kharif") -> "Kharif (Monsoon)"
                lower.contains("rabi") -> "Rabi (Winter)"
                lower.contains("zaid") || lower.contains("summer") -> "Zaid (Summer)"
                lower.contains("perennial") -> "Perennial"
                else -> rawSeason
            }
            AppLanguage.KANNADA -> when {
                lower.contains("all") -> "ಎಲ್ಲಾ ಋತು"
                lower.contains("kharif") -> "ಮುಂಗಾರು (Kharif)"
                lower.contains("rabi") -> "ಹಿಂಗಾರು (Rabi)"
                lower.contains("zaid") || lower.contains("summer") -> "ಬೇಸಿಗೆ (Zaid)"
                lower.contains("perennial") -> "ಬಹುವಾರ್ಷಿಕ (Perennial)"
                else -> rawSeason
            }
            AppLanguage.HINDI -> when {
                lower.contains("all") -> "सभी मौसम"
                lower.contains("kharif") -> "खरीफ (मानसून)"
                lower.contains("rabi") -> "रबी (सर्दी)"
                lower.contains("zaid") || lower.contains("summer") -> "जायद (गर्मी)"
                lower.contains("perennial") -> "बहुवर्षीय"
                else -> rawSeason
            }
        }
    }

    fun localizeSoil(rawSoil: String, lang: AppLanguage): String {
        val lower = rawSoil.lowercase()
        return when (lang) {
            AppLanguage.ENGLISH -> rawSoil
            AppLanguage.KANNADA -> when {
                lower.contains("red sandy") -> "ಕೆಂಪು ಮರಳು ಮಿಶ್ರಿತ ಗೋಡು"
                lower.contains("red loam") -> "ಕೆಂಪು ಗೋಡು ಮಣ್ಣು"
                lower.contains("lateritic") -> "ಲ್ಯಾಟರೈಟ್ (ಜಂಬಿಟ್ಟಿಗೆ) ಮಣ್ಣು"
                lower.contains("forest") -> "ಅರಣ್ಯ ಗೋಡು ಮಣ್ಣು"
                lower.contains("black") -> "ಕಪ್ಪು ಹತ್ತಿ ಮಣ್ಣು (ಎರೆ ಮಣ್ಣು)"
                lower.contains("clay") -> "ಜೇಡಿ ಗೋಡು ಮಣ್ಣು"
                lower.contains("alluvial") -> "ಮೆಕ್ಕಲು ಮಣ್ಣು"
                else -> rawSoil
            }
            AppLanguage.HINDI -> when {
                lower.contains("red sandy") -> "लाल बलुई दोमट मिट्टी"
                lower.contains("red loam") -> "लाल दोमट मिट्टी"
                lower.contains("lateritic") -> "लैटेराइट मिट्टी"
                lower.contains("forest") -> "वन दोमट मिट्टी"
                lower.contains("black") -> "काली कपास मिट्टी"
                lower.contains("clay") -> "चिकनी दोमट मिट्टी"
                lower.contains("alluvial") -> "जलोढ़ दोमट मिट्टी"
                else -> rawSoil
            }
        }
    }

    fun localizeWaterLevel(rawLevel: String, lang: AppLanguage): String {
        val lower = rawLevel.lowercase()
        return when (lang) {
            AppLanguage.ENGLISH -> when {
                lower.contains("high") -> "High Water"
                lower.contains("low") -> "Low / Rainfed"
                else -> "Medium Water"
            }
            AppLanguage.KANNADA -> when {
                lower.contains("high") -> "ಹೆಚ್ಚು ನೀರು"
                lower.contains("low") -> "ಕಡಿಮೆ / ಮಳೆ ಆಶ್ರಿತ"
                else -> "ಮಧ್ಯಮ ನೀರು"
            }
            AppLanguage.HINDI -> when {
                lower.contains("high") -> "अधिक जल"
                lower.contains("low") -> "कम / वर्षा आधारित"
                else -> "मध्यम जल"
            }
        }
    }

    fun localizeStageTitle(stageOrder: Int, rawTitle: String, lang: AppLanguage): String {
        if (lang == AppLanguage.ENGLISH) return rawTitle
        return when (lang) {
            AppLanguage.KANNADA -> when (stageOrder) {
                1 -> "ಹಂತ 1: ಬೀಜೋಪಚಾರ ಮತ್ತು ಭೂಮಿ / ಬೆಡ್ ಸಿದ್ಧತೆ"
                2 -> "ಹಂತ 2: ಮುಖ್ಯ ಬೆಳೆ ನಾಟಿ ಮತ್ತು ಮಿಶ್ರಬೆಳೆ ಬಿತ್ತನೆ"
                3 -> "ಹಂತ 3: ಸಸ್ಯ ಬೆಳವಣಿಗೆ, ಕಳೆ ನಿಯಂತ್ರಣ ಮತ್ತು 1ನೇ ಕಂತಿನ ಗೊಬ್ಬರ"
                4 -> "ಹಂತ 4: ಮೇಲ್ಚಾವಣಿ ನಿರ್ವಹಣೆ, ಮಲ್ಚಿಂಗ್ ಮತ್ತು 2ನೇ ಕಂತಿನ ಪೋಷಕಾಂಶ"
                5 -> "ಹಂತ 5: ಹೂವು, ಪರಾಗಸ್ಪರ್ಶ ಮತ್ತು ತೆನೆ / ಕಾಯಿ / ಗೆಡ್ಡೆ ಬೆಳವಣಿಗೆ"
                6 -> "ಹಂತ 6: ಕಾಳು / ಕಾಯಿ ಬಲಿಯುವಿಕೆ ಮತ್ತು ಕಟಾವು ಪೂರ್ವ ಆರೈಕೆ"
                7 -> "ಹಂತ 7: ಕೊಯ್ಲು, ಒಣಗಿಸುವಿಕೆ, ಶ್ರೇಣೀಕರಣ ಮತ್ತು APMC ಮಾರಾಟ"
                else -> rawTitle
            }
            AppLanguage.HINDI -> when (stageOrder) {
                1 -> "चरण 1: बीज उपचार और खेत / बेड की तैयारी"
                2 -> "चरण 2: मुख्य फसल रोपाई और अंतर्फसल बुवाई"
                3 -> "चरण 3: वानस्पतिक वृद्धि, निराई-गुड़ाई और पहली खाद खुराक"
                4 -> "चरण 4: मल्चिंग, अंतर्फसल प्रबंधन और दूसरी पोषक खुराक"
                5 -> "चरण 5: फूल आना, परागण और फली / बाली / कंद विकास"
                6 -> "चरण 6: दाना / फल भराव और पकने की अवस्था"
                7 -> "चरण 7: कटाई, सुखाना, ग्रेडिंग और APMC मंडी बिक्री"
                else -> rawTitle
            }
            else -> rawTitle
        }
    }

    fun formatFriendlyDate(isoDate: String?): String {
        if (isoDate.isNullOrBlank()) return "1 Feb 2025"
        return try {
            val parser = SimpleDateFormat("yyyy-MM-dd", Locale.US)
            val parsed = parser.parse(isoDate.trim()) ?: return isoDate
            val formatter = SimpleDateFormat("d MMM yyyy", Locale.US)
            formatter.format(parsed)
        } catch (_: Exception) {
            isoDate
        }
    }

    fun computeHarvestDateFormatted(isoDate: String?, durationDays: Int): String {
        val baseIso = if (isoDate.isNullOrBlank()) "2025-02-01" else isoDate.trim()
        return try {
            val parser = SimpleDateFormat("yyyy-MM-dd", Locale.US)
            val parsed = parser.parse(baseIso) ?: return "Day $durationDays"
            val cal = Calendar.getInstance()
            cal.time = parsed
            cal.add(Calendar.DAY_OF_YEAR, durationDays.coerceAtLeast(30))
            val formatter = SimpleDateFormat("d MMM yyyy", Locale.US)
            formatter.format(cal.time)
        } catch (_: Exception) {
            "Day $durationDays"
        }
    }

    fun computeStageCalendarWindow(isoDate: String?, startDas: Int, endDas: Int): String {
        val baseIso = if (isoDate.isNullOrBlank()) "2025-02-01" else isoDate.trim()
        return try {
            val parser = SimpleDateFormat("yyyy-MM-dd", Locale.US)
            val parsed = parser.parse(baseIso) ?: return "Day $startDas – Day $endDas"
            val calStart = Calendar.getInstance().apply {
                time = parsed
                add(Calendar.DAY_OF_YEAR, startDas.coerceAtLeast(0))
            }
            val calEnd = Calendar.getInstance().apply {
                time = parsed
                add(Calendar.DAY_OF_YEAR, endDas.coerceAtLeast(startDas))
            }
            val fmtShort = SimpleDateFormat("d MMM", Locale.US)
            val fmtFull = SimpleDateFormat("d MMM yyyy", Locale.US)
            "${fmtShort.format(calStart.time)} – ${fmtFull.format(calEnd.time)}"
        } catch (_: Exception) {
            "Day $startDas – Day $endDas"
        }
    }

    /**
     * Parses per-hectare dosage strings like "110 kg DAP + 42 kg MOP + 20 kg ZnSO4 per ha"
     * and scales every quantity to the active plot's exact area (e.g. 1.4 ha -> 154 kg DAP ≈ 3 bags of 50 kg).
     */
    fun scaleDosageForPlot(
        rawDosage: String,
        areaHa: Double,
        useAcres: Boolean,
        plotName: String,
        lang: AppLanguage = AppLanguage.ENGLISH
    ): String {
        val safeHa = areaHa.coerceAtLeast(0.1)
        val areaLabel = formatArea(safeHa, useAcres, lang)
        val regex = Regex("""(\d+(?:\.\d+)?)\s*(kg|g|Tonnes|t)\s+([A-Za-z0-9\-/ ]+?)(?=\s*\+|\s*per|\s*/|$)""", RegexOption.IGNORE_CASE)
        val matches = regex.findAll(rawDosage).toList()

        if (matches.isEmpty()) {
            return "$rawDosage (Scaled for ${normalizePlotName(plotName)} • $areaLabel)"
        }

        val scaledParts = matches.map { m ->
            val qtyPerHa = m.groupValues[1].toDoubleOrNull() ?: 0.0
            val unit = m.groupValues[2]
            val itemName = m.groupValues[3].trim()
            val totalQty = qtyPerHa * safeHa

            if (unit.equals("kg", ignoreCase = true) && totalQty >= 25.0) {
                val roundedKg = totalQty.roundToInt()
                val bags = ceil(totalQty / 50.0).toInt()
                val bagText = when (lang) {
                    AppLanguage.KANNADA -> "≈ $bags ಚೀಲ (50 kg)"
                    AppLanguage.HINDI -> "≈ $bags बोरी (50 kg)"
                    AppLanguage.ENGLISH -> "≈ $bags bags (50 kg)"
                }
                "$roundedKg kg $itemName ($bagText)"
            } else if (unit.equals("Tonnes", ignoreCase = true) || unit.equals("t", ignoreCase = true)) {
                "${String.format(Locale.US, "%.1f", totalQty)} Tonnes $itemName"
            } else {
                "${totalQty.roundToInt()} $unit $itemName"
            }
        }

        return "${scaledParts.joinToString(" + ")} — ${normalizePlotName(plotName)} ($areaLabel)"
    }

    fun localizeStageTitle(rawTitle: String, lang: AppLanguage): String {
        if (lang == AppLanguage.ENGLISH) return rawTitle
        val lower = rawTitle.lowercase()
        val inferredOrder = when {
            lower.contains("stage 1") || lower.contains("seed") || lower.contains("nursery") || lower.contains("basal") -> 1
            lower.contains("stage 2") || lower.contains("transplant") || lower.contains("sowing") -> 2
            lower.contains("stage 3") || lower.contains("vegetative") || lower.contains("tillering") || lower.contains("1st") -> 3
            lower.contains("stage 4") || lower.contains("canopy") || lower.contains("panicle") || lower.contains("2nd") -> 4
            lower.contains("stage 5") || lower.contains("flower") || lower.contains("pollination") || lower.contains("booting") -> 5
            lower.contains("stage 6") || lower.contains("grain") || lower.contains("pod") || lower.contains("maturation") -> 6
            lower.contains("stage 7") || lower.contains("harvest") || lower.contains("apmc") -> 7
            else -> 0
        }
        return if (inferredOrder in 1..7) {
            localizeStageTitle(inferredOrder, rawTitle, lang)
        } else if (lower.contains("awaiting")) {
            when (lang) {
                AppLanguage.KANNADA -> "ಬೆಳೆ ಆಯ್ಕೆಗಾಗಿ ಕಾಯುತ್ತಿದೆ"
                AppLanguage.HINDI -> "फसल चयन की प्रतीक्षा"
                AppLanguage.ENGLISH -> rawTitle
            }
        } else {
            rawTitle
        }
    }

    fun localizeIrrigation(rawIrrigation: String, lang: AppLanguage): String {
        if (lang == AppLanguage.ENGLISH) return rawIrrigation
        val lower = rawIrrigation.lowercase()
        return when (lang) {
            AppLanguage.KANNADA -> when {
                lower.contains("canal") && lower.contains("borewell") -> "ಕಾಲುವೆ + ಕೊಳವೆಬಾವಿ"
                lower.contains("borewell") && lower.contains("drip") -> "ಕೊಳವೆಬಾವಿ + ಹನಿ ನೀರಾವರಿ"
                lower.contains("drip") -> "ಹನಿ ನೀರಾವರಿ (Drip)"
                lower.contains("canal") -> "ಕಾಲುವೆ ನೀರಾವರಿ"
                lower.contains("rainfed") -> "ಮಳೆ ಆಶ್ರಿತ (Rainfed)"
                lower.contains("sprinkler") -> "ತುಂತುರು ನೀರಾವರಿ (Sprinkler)"
                lower.contains("open well") -> "ತೆರೆದ ಬಾವಿ"
                lower.contains("tank") -> "ಕೆರೆ ನೀರಾವರಿ"
                else -> rawIrrigation
            }
            AppLanguage.HINDI -> when {
                lower.contains("canal") && lower.contains("borewell") -> "नहर + बोरवेल"
                lower.contains("borewell") && lower.contains("drip") -> "बोरवेल + ड्रिप सिंचाई"
                lower.contains("drip") -> "ड्रिप सिंचाई (Drip)"
                lower.contains("canal") -> "नहर सिंचाई"
                lower.contains("rainfed") -> "वर्षा आधारित (Rainfed)"
                lower.contains("sprinkler") -> "स्प्रिंकलर सिंचाई"
                lower.contains("open well") -> "खुला कुआँ"
                lower.contains("tank") -> "तालाब सिंचाई"
                else -> rawIrrigation
            }
            else -> rawIrrigation
        }
    }

    fun localizeZone(rawZone: String, lang: AppLanguage): String {
        if (lang == AppLanguage.ENGLISH) return rawZone
        val lower = rawZone.lowercase()
        return when (lang) {
            AppLanguage.KANNADA -> when {
                lower.contains("southern dry") -> "ದಕ್ಷಿಣ ಒಣ ವಲಯ (Southern Dry)"
                lower.contains("eastern dry") -> "ಪೂರ್ವ ಒಣ ವಲಯ (Eastern Dry)"
                lower.contains("central dry") -> "ಮಧ್ಯ ಒಣ ವಲಯ (Central Dry)"
                lower.contains("northern transition") -> "ಉತ್ತರ ಸಂಕ್ರಮಣ ವಲಯ"
                lower.contains("coastal") || lower.contains("malnad") || lower.contains("hilly") -> "ಮಲೆನಾಡು ಮತ್ತು ಕರಾವಳಿ ವಲಯ"
                else -> rawZone
            }
            AppLanguage.HINDI -> when {
                lower.contains("southern dry") -> "दक्षिणी शुष्क क्षेत्र"
                lower.contains("eastern dry") -> "पूर्वी शुष्क क्षेत्र"
                lower.contains("central dry") -> "मध्य शुष्क क्षेत्र"
                lower.contains("northern transition") -> "उत्तरी संक्रमण क्षेत्र"
                lower.contains("coastal") || lower.contains("malnad") || lower.contains("hilly") -> "मलनाड एवं तटीय पहाड़ी क्षेत्र"
                else -> rawZone
            }
            else -> rawZone
        }
    }

    fun localizeCategory(rawCategory: String, lang: AppLanguage): String {
        if (lang == AppLanguage.ENGLISH) return rawCategory
        val lower = rawCategory.lowercase()
        return when (lang) {
            AppLanguage.KANNADA -> when {
                lower == "all" -> "ಎಲ್ಲಾ ಬೆಳೆಗಳು"
                lower.contains("plantation") -> "ತೋಟಗಾರಿಕೆ / ಪ್ಲಾಂಟೇಶನ್"
                lower.contains("spice") -> "ಮಸಾಲೆ ಬೆಳೆಗಳು"
                lower.contains("horticulture") -> "ಹಣ್ಣು-ತರಕಾರಿ"
                lower.contains("commercial") -> "ವಾಣಿಜ್ಯ ಬೆಳೆಗಳು"
                lower.contains("cereal") || lower.contains("millet") -> "ಏಕದಳ ಮತ್ತು ಸಿರಿಧಾನ್ಯ"
                lower.contains("pulse") || lower.contains("oilseed") -> "ದ್ವಿದಳ ಮತ್ತು ಎಣ್ಣೆಕಾಳು"
                lower.contains("nutrient") -> "ಪೋಷಕಾಂಶ"
                lower.contains("pathology") -> "ರೋಗ ಮತ್ತು ಕೀಟ"
                lower.contains("market") -> "ಮಾರುಕಟ್ಟೆ"
                lower.contains("weather") -> "ಹವಾಮಾನ"
                else -> rawCategory
            }
            AppLanguage.HINDI -> when {
                lower == "all" -> "सभी फसलें"
                lower.contains("plantation") -> "बागानी फसलें"
                lower.contains("spice") -> "मसाला फसलें"
                lower.contains("horticulture") -> "बागवानी (फल-सब्जी)"
                lower.contains("commercial") -> "वाणिज्यिक फसलें"
                lower.contains("cereal") || lower.contains("millet") -> "अनाज एवं मिलेट्स"
                lower.contains("pulse") || lower.contains("oilseed") -> "दलहन एवं तिलहन"
                lower.contains("nutrient") -> "पोषक तत्व"
                lower.contains("pathology") -> "रोग एवं कीट"
                lower.contains("market") -> "मंडी भाव"
                lower.contains("weather") -> "मौसम"
                else -> rawCategory
            }
            else -> rawCategory
        }
    }

    fun localizeDemandTrend(rawTrend: String, lang: AppLanguage): String {
        if (lang == AppLanguage.ENGLISH) return rawTrend
        val lower = rawTrend.lowercase()
        return when (lang) {
            AppLanguage.KANNADA -> when {
                lower.contains("high") -> "ಹೆಚ್ಚು ಬೇಡಿಕೆ"
                lower.contains("moderate") -> "ಮಧ್ಯಮ ಬೇಡಿಕೆ"
                lower.contains("stable") -> "ಸ್ಥಿರ ಬೇಡಿಕೆ"
                else -> rawTrend
            }
            AppLanguage.HINDI -> when {
                lower.contains("high") -> "उच्च मांग"
                lower.contains("moderate") -> "मध्यम मांग"
                lower.contains("stable") -> "स्थिर मांग"
                else -> rawTrend
            }
            else -> rawTrend
        }
    }

    fun localizeCroppingMode(rawMode: String, lang: AppLanguage): String {
        if (lang == AppLanguage.ENGLISH) return if (rawMode == "Multi-Tier Intercrop") "Intercrop" else rawMode
        val lower = rawMode.lowercase()
        return when (lang) {
            AppLanguage.KANNADA -> when {
                lower == "all" -> "ಎಲ್ಲಾ"
                lower.contains("intercrop") -> "ಮಿಶ್ರಬೆಳೆ"
                lower.contains("monocrop") -> "ಏಕಬೆಳೆ"
                else -> rawMode
            }
            AppLanguage.HINDI -> when {
                lower == "all" -> "सभी"
                lower.contains("intercrop") -> "अंतर्फसल"
                lower.contains("monocrop") -> "एकल फसल"
                else -> rawMode
            }
            else -> rawMode
        }
    }

    fun localizeStageAction(stageOrder: Int, rawAction: String, lang: AppLanguage): String {
        if (lang == AppLanguage.ENGLISH) return rawAction
        return when (lang) {
            AppLanguage.KANNADA -> when (stageOrder) {
                1 -> "ಆಳವಾದ ಉಳುಮೆ ಮಾಡಿ, ಚೆನ್ನಾಗಿ ಕೊಳೆತ FYM ಕೊಟ್ಟಿಗೆ ಗೊಬ್ಬರವನ್ನು ಮಣ್ಣಿನಲ್ಲಿ ಬೆರೆಸಿ. Trichoderma harzianum ಮತ್ತು Pseudomonas fluorescens ನಿಂದ ಬೀಜೋಪಚಾರ ಮಾಡಿ."
                2 -> "ಶಿಫಾರಸು ಮಾಡಿದ ಅಂತರದಲ್ಲಿ ಮುಖ್ಯ ಬೆಳೆ ನಾಟಿ ಮಾಡಿ. ಮಿಶ್ರಬೆಳೆ ಸಾಲುಗಳನ್ನು ಸಮಾನಾಂತರವಾಗಿ ಬಿತ್ತನೆ ಮಾಡಿ ಮತ್ತು DAP + MOP + ZnSO4 ಮೂಲ ಗೊಬ್ಬರ ನೀಡಿ."
                3 -> "ಕಳೆ ನಿಯಂತ್ರಣ ಮಾಡಿ ಮತ್ತು ಬುಡಕ್ಕೆ ಮಣ್ಣು ಏರಿಸಿ. ತೇವಾಂಶ ಇರುವಾಗ 1ನೇ ಕಂತಿನ Neem-Coated Urea ಮೇಲುಗೊಬ್ಬರವನ್ನು ಸಮಾನವಾಗಿ ಹರಡಿ."
                4 -> "ಸಾವಯವ ಮಲ್ಚಿಂಗ್ ಮಾಡಿ ಮತ್ತು ಒಣಗಿದ ರೆಂಬೆಗಳನ್ನು ಕತ್ತರಿಸಿ. 2ನೇ ಕಂತಿನ Urea ಮತ್ತು MOP ಪೋಷಕಾಂಶವನ್ನು ಬೇರಿನ ವಲಯಕ್ಕೆ ನೀಡಿ."
                5 -> "ಹೂವು ಮತ್ತು ಕಾಯಿ ಕಟ್ಟುವ ಹಂತದಲ್ಲಿ ನೀರಿನ ಕೊರತೆಯಾಗದಂತೆ ನೋಡಿಕೊಳ್ಳಿ. ರೋಗ-ಕೀಟಗಳ ಲಕ್ಷಣಗಳನ್ನು ಗಮನಿಸಿ ಅಗತ್ಯವಿದ್ದರೆ 15L ಟ್ಯಾಂಕ್ ಸಿಂಪಡಣೆ ಮಾಡಿ."
                6 -> "ಕಾಳು / ಕಾಯಿ ತುಂಬುವ ಹಂತದಲ್ಲಿ ಸಮತೋಲಿತ ತೇವಾಂಶ ಕಾಪಾಡಿ. ಕೊಯ್ಲಿಗೆ 15 ದಿನಗಳ ಮೊದಲು ರಾಸಾಯನಿಕ ಸಿಂಪಡಣೆ ನಿಲ್ಲಿಸಿ (PHI ಸುರಕ್ಷತೆ)."
                7 -> "ಶೇ. 85 ರಷ್ಟು ಬೆಳೆ ಪಕ್ವವಾದಾಗ ಕೊಯ್ಲು ಮಾಡಿ. ಧಾನ್ಯ/ಉತ್ಪನ್ನವನ್ನು ಶೇ. 12–14 ತೇವಾಂಶಕ್ಕೆ ಒಣಗಿಸಿ, ಶ್ರೇಣೀಕರಿಸಿ ಹತ್ತಿರದ APMC ಮಾರುಕಟ್ಟೆಯಲ್ಲಿ ಮಾರಾಟ ಮಾಡಿ."
                else -> rawAction
            }
            AppLanguage.HINDI -> when (stageOrder) {
                1 -> "गहरी जुताई करें और सड़ी हुई FYM गोबर खाद मिट्टी में मिलाएं। Trichoderma harzianum और Pseudomonas fluorescens से बीज/कंद उपचार करें।"
                2 -> "अनुशंसित दूरी पर मुख्य फसल की रोपाई करें। अंतर्फसल पंक्तियों की बुवाई करें और DAP + MOP + ZnSO4 बेसल खाद डालें।"
                3 -> "निराई-गुड़ाई कर खरपतवार हटाएं। मिट्टी में नमी रहते हुए पहली किस्त Neem-Coated Urea टॉप-ड्रेसिंग समान रूप से डालें।"
                4 -> "जैविक मल्चिंग करें और कैनोपी प्रबंधन करें। जड़ क्षेत्र में दूसरी किस्त Urea और MOP पोषक खुराक दें।"
                5 -> "फूल और फली/बाली बनते समय नमी बनाए रखें। रोग व कीट लक्षणों की निगरानी करें और आवश्यकता पर 15L टैंक छिड़काव करें।"
                6 -> "दाना/फल भराव अवस्था में संतुलित सिंचाई करें। कटाई से 15 दिन पहले रासायनिक छिड़काव बंद करें (PHI सुरक्षा)।"
                7 -> "85% फसल पकने पर कटाई करें। उपज को 12–14% नमी तक सुखाएं, ग्रेडिंग करें और नज़दीकी APMC मंडी में बेचें।"
                else -> rawAction
            }
            else -> rawAction
        }
    }

    fun localizeIrrigationTarget(stageOrder: Int, rawTarget: String, lang: AppLanguage): String {
        if (lang == AppLanguage.ENGLISH) return rawTarget
        return when (lang) {
            AppLanguage.KANNADA -> when (stageOrder) {
                1 -> "ಸಸಿಮಡಿ / ಬೆಡ್ ತೇವಾಂಶ ಕಾಪಾಡಿ; ನೀರು ನಿಲ್ಲದಂತೆ ಬಸಿಗಾಲುವೆ ನಿರ್ಮಿಸಿ"
                2 -> "ನಾಟಿ ಸಮಯದಲ್ಲಿ 2–3 ಸೆಂ.ಮೀ ತೆಳು ನೀರು ಅಥವಾ ಹನಿ ನೀರಾವರಿ ಮೂಲಕ ತೇವಾಂಶ"
                3 -> "ಪರ್ಯಾಯ ಒದ್ದೆ ಮತ್ತು ಒಣಗುವಿಕೆ (AWD) ಅಥವಾ ನಿಯಮಿತ ಹನಿ ನೀರಾವರಿ"
                4 -> "ಬೇರಿನ ವಲಯದಲ್ಲಿ ಸಮರ್ಪಕ ತೇವಾಂಶ; ಗೊಬ್ಬರ ನೀಡುವ ಮುನ್ನ ನೀರು ಹಾಯಿಸಿ"
                5 -> "ನಿರ್ಣಾಯಕ ಹೂವು/ತೆನೆ ಹಂತ: 5 ಸೆಂ.ಮೀ ನೀರು ಅಥವಾ ನಿರಂತರ ಡ್ರಿಪ್ ನೀರಾವರಿ"
                6 -> "ಮಧ್ಯಮ ತೇವಾಂಶ ಕಾಪಾಡಿ; ಕೊಯ್ಲಿಗೆ 10 ದಿನ ಮೊದಲು ನೀರು ನಿಲ್ಲಿಸಿ"
                7 -> "ಕೊಯ್ಲು ಸಮಯದಲ್ಲಿ ಸಂಪೂರ್ಣ ಒಣ ಭೂಮಿ"
                else -> rawTarget
            }
            AppLanguage.HINDI -> when (stageOrder) {
                1 -> "नर्सरी / बेड में हल्की नमी रखें; जल निकासी नाली बनाएं"
                2 -> "रोपाई के समय 2–3 सेमी उथला पानी या ड्रिप से पर्याप्त नमी"
                3 -> "वैकल्पिक गीला और सूखा (AWD) या नियमित ड्रिप सिंचाई"
                4 -> "जड़ क्षेत्र में पर्याप्त नमी; खाद डालने से पहले हल्की सिंचाई करें"
                5 -> "महत्वपूर्ण फूल/बाली अवस्था: 5 सेमी जल स्तर या नियमित ड्रिप सिंचाई"
                6 -> "मध्यम नमी बनाए रखें; कटाई से 10 दिन पहले पानी निकाल दें"
                7 -> "कटाई के समय खेत पूरी तरह सूखा रखें"
                else -> rawTarget
            }
            else -> rawTarget
        }
    }

    /**
     * Translates the sentence wrapper around per-hectare dosage while keeping fertilizer names (DAP, MOP, Urea, ZnSO4, FYM, NPK) in English.
     */
    fun localizePerHaDosageSentence(rawDosage: String, lang: AppLanguage): String {
        if (lang == AppLanguage.ENGLISH) return rawDosage
        val cleanDose = rawDosage
            .replace("per ha", "", ignoreCase = true)
            .replace("/ha", "", ignoreCase = true)
            .trim()
        return when (lang) {
            AppLanguage.KANNADA -> "ಪ್ರತಿ ಹೆಕ್ಟೇರ್‌ಗೆ $cleanDose ಅನ್ವಯಿಸಿ"
            AppLanguage.HINDI -> "प्रति हेक्टेयर $cleanDose डालें"
            else -> rawDosage
        }
    }

    fun localizeNutrientMethod(rawMethod: String, lang: AppLanguage): String {
        if (lang == AppLanguage.ENGLISH) return rawMethod
        val lower = rawMethod.lowercase()
        return when (lang) {
            AppLanguage.KANNADA -> when {
                lower.contains("basal") || lower.contains("puddling") || lower.contains("incorporat") ->
                    "ಕೊನೆಯ ಉಳುಮೆ ಅಥವಾ ನಾಟಿ ಸಮಯದಲ್ಲಿ ಮಣ್ಣಿನಲ್ಲಿ ಸಮಾನವಾಗಿ ಬೆರೆಸಿ."
                lower.contains("broadcast") || lower.contains("top dress") ->
                    "ಜಮೀನಿನಲ್ಲಿ ತೆಳು ತೇವಾಂಶ ಇರುವಾಗ ಸಮಾನವಾಗಿ ಮೇಲುಗೊಬ್ಬರವಾಗಿ ಹರಡಿ."
                lower.contains("ring") || lower.contains("basin") || lower.contains("trench") ->
                    "ಗಿಡದ ಬುಡದ ಸುತ್ತ 15–20 ಸೆಂ.ಮೀ ಆಳದ ಸುಳಿ/ಗುಣಿಯಲ್ಲಿ ಹಾಕಿ ಮಣ್ಣು ಮುಚ್ಚಿ."
                lower.contains("foliar") || lower.contains("spray") ->
                    "ತಂಪಾದ ಬೆಳಿಗ್ಗೆ ಅಥವಾ ಸಂಜೆ ವೇಳೆ ಎಲೆಗಳ ಮೇಲೆ ಸಮಾನವಾಗಿ ಸಿಂಪಡಿಸಿ."
                else -> "ಶಿಫಾರಸು ಮಾಡಿದ ಪ್ರಮಾಣವನ್ನು ಬೇರಿನ ವಲಯದಲ್ಲಿ ತೇವಾಂಶ ಇರುವಾಗ ಅನ್ವಯಿಸಿ."
            }
            AppLanguage.HINDI -> when {
                lower.contains("basal") || lower.contains("puddling") || lower.contains("incorporat") ->
                    "अंतिम जुताई या रोपाई के समय मिट्टी में अच्छी तरह मिलाएं।"
                lower.contains("broadcast") || lower.contains("top dress") ->
                    "खेत में हल्की नमी रहते हुए समान रूप से टॉप-ड्रेसिंग करें।"
                lower.contains("ring") || lower.contains("basin") || lower.contains("trench") ->
                    "पौधे के चारों ओर 15–20 सेमी गहरी रिंग/नाली में डालें और मिट्टी से ढकें।"
                lower.contains("foliar") || lower.contains("spray") ->
                    "सुबह या शाम के समय पत्तियों पर समान रूप से छिड़काव करें।"
                else -> "मिट्टी में पर्याप्त नमी रहते हुए जड़ क्षेत्र में समान रूप से डालें।"
            }
            else -> rawMethod
        }
    }

    fun localizeNutrientNote(rawNote: String, lang: AppLanguage): String {
        if (lang == AppLanguage.ENGLISH) return rawNote
        val lower = rawNote.lowercase()
        return when (lang) {
            AppLanguage.KANNADA -> when {
                lower.contains("znso4") || lower.contains("zinc") ->
                    "ಗಮನಿಸಿ: ZnSO4 ಅನ್ನು DAP ಜೊತೆಗೆ ನೇರವಾಗಿ ಬೆರೆಸಬೇಡಿ; 3 ದಿನಗಳ ಅಂತರದಲ್ಲಿ ಅಥವಾ ಮರಳಿನೊಂದಿಗೆ ಬೆರೆಸಿ ಹರಡಿ."
                lower.contains("neem") || lower.contains("urea") ->
                    "Neem-Coated Urea ಸಾರಜನಕ ನಷ್ಟವನ್ನು ತಡೆಯುತ್ತದೆ ಮತ್ತು ತೆನೆ/ಸಸ್ಯ ಬೆಳವಣಿಗೆಯನ್ನು ಹೆಚ್ಚಿಸುತ್ತದೆ."
                lower.contains("potash") || lower.contains("mop") ->
                    "MOP ಕಾಳುಗಳ ತೂಕ, ಹೊಳಪು ಮತ್ತು ರೋಗ ನಿರೋಧಕ ಶಕ್ತಿಯನ್ನು ಹೆಚ್ಚಿಸುತ್ತದೆ."
                else ->
                    "ಮಣ್ಣಿನ ಆರೋಗ್ಯ, ಸೂಕ್ಷ್ಮಜೀವಿಗಳ ಚಟುವಟಿಕೆ ಮತ್ತು ತೇವಾಂಶ ಹಿಡಿದಿಡುವ ಸಾಮರ್ಥ್ಯವನ್ನು ವೃದ್ಧಿಸುತ್ತದೆ."
            }
            AppLanguage.HINDI -> when {
                lower.contains("znso4") || lower.contains("zinc") ->
                    "नोट: ZnSO4 को सीधे DAP के साथ न मिलाएं; रेत के साथ मिलाकर अलग से डालें।"
                lower.contains("neem") || lower.contains("urea") ->
                    "Neem-Coated Urea नाइट्रोजन की हानि रोकता है और कल्लों/पौधों की वृद्धि बढ़ाता है।"
                lower.contains("potash") || lower.contains("mop") ->
                    "MOP दानों का वजन, चमक और रोग प्रतिरोधक क्षमता बढ़ाता है।"
                else ->
                    "मिट्टी की उर्वरता, सूक्ष्मजीव सक्रियता और जल धारण क्षमता में सुधार करता है।"
            }
            else -> rawNote
        }
    }

    fun localizePathologyName(rawName: String, lang: AppLanguage): String {
        if (lang == AppLanguage.ENGLISH) return rawName
        val lower = rawName.lowercase()
        return when (lang) {
            AppLanguage.KANNADA -> when {
                lower.contains("blast") -> "ಬೆಂಕಿ ರೋಗ (Leaf & Neck Blast)"
                lower.contains("planthopper") || lower.contains("bph") -> "ಕಂದು ಜಿಗಿ ಹುಳು (BPH)"
                lower.contains("stem borer") && lower.contains("yellow") -> "ಹಳದಿ ಕಾಂಡ ಕೊರೆಯುವ ಹುಳು"
                lower.contains("koleroga") || lower.contains("mahali") -> "ಕೊಳೆ ರೋಗ (Koleroga / Mahali)"
                lower.contains("leaf rust") -> "ಕಾಫಿ ಎಲೆ ತುಕ್ಕು ರೋಗ (Leaf Rust)"
                lower.contains("white stem borer") -> "ಕಾಫಿ ಬಿಳಿ ಕಾಂಡ ಕೊರಕ"
                lower.contains("quick wilt") || lower.contains("foot rot") -> "ಸೊರಗು ರೋಗ / ಕೊಳೆ ರೋಗ (Quick Wilt)"
                lower.contains("capsule rot") || lower.contains("azhukal") -> "ಏಲಕ್ಕಿ ಕಾಯಿ ಕೊಳೆ ರೋಗ (Azhukal)"
                lower.contains("panama") || lower.contains("fusarium") -> "ಬಾಳೆ ಪನಾಮಾ ಸೊರಗು ರೋಗ"
                lower.contains("soft rot") -> "ಶುಂಠಿ ಗೆಡ್ಡೆ ಕೊಳೆ ರೋಗ (Soft Rot)"
                lower.contains("fall armyworm") -> "ಸೈನಿಕ ಹುಳು (Fall Armyworm)"
                lower.contains("pod borer") -> "ಕಾಯಿ ಕೊರೆಯುವ ಹುಳು (Pod Borer)"
                lower.contains("late blight") -> "ಅಂಗಮಾರಿ ರೋಗ (Late Blight)"
                else -> rawName
            }
            AppLanguage.HINDI -> when {
                lower.contains("blast") -> "पत्ती एवं गर्दन झुलसा (Blast)"
                lower.contains("planthopper") || lower.contains("bph") -> "भूरा फुदका (BPH)"
                lower.contains("stem borer") && lower.contains("yellow") -> "पीला तना छेदक (Stem Borer)"
                lower.contains("koleroga") || lower.contains("mahali") -> "फल सड़न / कोलेरोगा (Mahali)"
                lower.contains("leaf rust") -> "कॉफ़ी पत्ती रतुआ (Leaf Rust)"
                lower.contains("white stem borer") -> "सफ़ेद तना छेदक"
                lower.contains("quick wilt") || lower.contains("foot rot") -> "द्रुत उकठा / जड़ सड़न (Quick Wilt)"
                lower.contains("capsule rot") || lower.contains("azhukal") -> "कैप्सूल सड़न (Azhukal)"
                lower.contains("panama") || lower.contains("fusarium") -> "पनामा उकठा रोग (Fusarium Wilt)"
                lower.contains("soft rot") -> "प्रकंद मृदु सड़न (Soft Rot)"
                lower.contains("fall armyworm") -> "फॉल आर्मीवर्म (Fall Armyworm)"
                lower.contains("pod borer") -> "फली छेदक (Pod Borer)"
                lower.contains("late blight") -> "पछेती झुलसा (Late Blight)"
                else -> rawName
            }
            else -> rawName
        }
    }

    fun localizePathologyCategory(rawCat: String, lang: AppLanguage): String {
        if (lang == AppLanguage.ENGLISH) return rawCat
        val lower = rawCat.lowercase()
        return when (lang) {
            AppLanguage.KANNADA -> when {
                lower.contains("fung") -> "ಶಿಲೀಂಧ್ರ ರೋಗ"
                lower.contains("insect") || lower.contains("pest") -> "ಕೀಟ ಬಾಧೆ"
                lower.contains("bact") -> "ಬ್ಯಾಕ್ಟೀರಿಯಾ ರೋಗ"
                else -> rawCat
            }
            AppLanguage.HINDI -> when {
                lower.contains("fung") -> "फफूंद जनित रोग"
                lower.contains("insect") || lower.contains("pest") -> "कीट प्रकोप"
                lower.contains("bact") -> "जीवाणु रोग"
                else -> rawCat
            }
            else -> rawCat
        }
    }

    fun localizeQuickSymptomChip(rawSymptom: String, lang: AppLanguage): String {
        if (lang == AppLanguage.ENGLISH) return rawSymptom
        val lower = rawSymptom.lowercase()
        return when (lang) {
            AppLanguage.KANNADA -> when {
                lower.contains("nut shedding") -> "ಕಾಯಿ ಉದುರುವಿಕೆ (ಕೊಳೆ ರೋಗ)"
                lower.contains("crown rot") -> "ಸುಳಿ ಕೊಳೆ"
                lower.contains("spindle bug") -> "ಸುಳಿ ತಿಗಣೆ"
                lower.contains("yellow leaf") || lower.contains("yellowing") || lower.contains("yellow lower") -> "ಎಲೆ ಹಳದಿಯಾಗುವಿಕೆ"
                lower.contains("orange leaf rust") -> "ಕಿತ್ತಳೆ ಎಲೆ ತುಕ್ಕು"
                lower.contains("white stem borer") -> "ಬಿಳಿ ಕಾಂಡ ಕೊರಕ"
                lower.contains("berry borer") -> "ಕಾಯಿ ಕೊರಕ"
                lower.contains("quick wilt") -> "ಬಳ್ಳಿ ಸೊರಗು ರೋಗ"
                lower.contains("pollu beetle") -> "ಪೊಳ್ಳು ಜೀರುಂಡೆ"
                lower.contains("capsule rot") -> "ಕಾಯಿ ಕೊಳೆ (Azhukal)"
                lower.contains("thrips") -> "ಥ್ರಿಪ್ಸ್ ಕಜ್ಜಿ"
                lower.contains("rhizome rot") -> "ಗೆಡ್ಡೆ ಕೊಳೆ"
                lower.contains("sigatoka") -> "ಸಿಗಟೋಕಾ ಎಲೆ ಮಚ್ಚೆ"
                lower.contains("pseudostem") -> "ಕಾಂಡ ಸೀಳುವಿಕೆ"
                lower.contains("spindle leaf") -> "ವಜ್ರಾಕಾರದ ಎಲೆ ಮಚ್ಚೆ"
                lower.contains("neck rot") -> "ತೆನೆ ಕುತ್ತಿಗೆ ಕೊಳೆ"
                lower.contains("hopperburn") -> "ಜಿಗಿಹುಳು ಸುಟ್ಟ ಮಚ್ಚೆ"
                lower.contains("dead heart") -> "ಸುಳಿ ಒಣಗುವಿಕೆ (Dead Heart)"
                lower.contains("white earhead") -> "ಬಿಳಿ ಜೊಳ್ಳು ತೆನೆ"
                else -> rawSymptom
            }
            AppLanguage.HINDI -> when {
                lower.contains("nut shedding") -> "फल गिरना (कोलेरोगा)"
                lower.contains("crown rot") -> "मुकुट सड़न"
                lower.contains("spindle bug") -> "स्पिंडल बग"
                lower.contains("yellow leaf") || lower.contains("yellowing") || lower.contains("yellow lower") -> "पत्ती पीलापन"
                lower.contains("orange leaf rust") -> "नारंगी पत्ती रतुआ"
                lower.contains("white stem borer") -> "सफ़ेद तना छेदक"
                lower.contains("berry borer") -> "बेरी बोरर"
                lower.contains("quick wilt") -> "बेल उकठा / कॉलर रॉट"
                lower.contains("pollu beetle") -> "पोल्लू भृंग"
                lower.contains("capsule rot") -> "कैप्सूल सड़न"
                lower.contains("thrips") -> "थ्रिप्स धब्बे"
                lower.contains("rhizome rot") -> "प्रकंद सड़न"
                lower.contains("sigatoka") -> "सिगाटोका पत्ती धब्बा"
                lower.contains("pseudostem") -> "तना फटना"
                lower.contains("spindle leaf") -> "आँख के आकार के धब्बे"
                lower.contains("neck rot") -> "गर्दन सड़न (Neck Rot)"
                lower.contains("hopperburn") -> "हॉपरबर्न (पौधे जलना)"
                lower.contains("dead heart") -> "डेड हार्ट (सूखी गोभ)"
                lower.contains("white earhead") -> "सफ़ेद खाली बाली"
                else -> rawSymptom
            }
            else -> rawSymptom
        }
    }

    fun localizePathologySymptoms(rawSymptoms: String, lang: AppLanguage): String {
        if (lang == AppLanguage.ENGLISH) return rawSymptoms
        val lower = rawSymptoms.lowercase()
        return when (lang) {
            AppLanguage.KANNADA -> when {
                lower.contains("spindle") || lower.contains("diamond") ->
                    "ಎಲೆಗಳ ಮೇಲೆ ಬೂದು ಮಧ್ಯಭಾಗ ಮತ್ತು ಕಂದು ಅಂಚಿನ ವಜ್ರಾಕಾರದ ಮಚ್ಚೆಗಳು; ತೆನೆಯ ಕುತ್ತಿಗೆ ಕಪ್ಪಾಗಿ ಮುರಿಯುತ್ತದೆ."
                lower.contains("hopperburn") ->
                    "ಗಿಡದ ಬುಡದಲ್ಲಿ ಹುಳುಗಳು ರಸ ಹೀರುವುದರಿಂದ ವೃತ್ತಾಕಾರದಲ್ಲಿ ಬೆಳೆ ಒಣಗಿ ಸುಟ್ಟಂತೆ (Hopperburn) ಕಾಣುತ್ತದೆ."
                lower.contains("dead heart") ->
                    "ಮರಿ ಹುಳುಗಳು ಕಾಂಡದ ಒಳಭಾಗವನ್ನು ಕೊರೆಯುವುದರಿಂದ ಮಧ್ಯದ ಸುಳಿ ಒಣಗುತ್ತದೆ (Dead Heart) ಮತ್ತು ಬಿಳಿ ಜೊಳ್ಳು ತೆನೆ ಬರುತ್ತದೆ."
                lower.contains("water-soaked") || lower.contains("nut shedding") ->
                    "ಮಳೆಗಾಲದಲ್ಲಿ ಎಳೆಯ ಅಡಿಕೆ ಕಾಯಿಗಳ ಮೇಲೆ ನೀರು ತುಂಬಿದ ಕಪ್ಪು ಮಚ್ಚೆಗಳು ಕಾಣಿಸಿ ಕಾಯಿಗಳು ಅಪಾರವಾಗಿ ಉದುರುತ್ತವೆ."
                lower.contains("orange powdery") ->
                    "ಕಾಫಿ ಎಲೆಗಳ ಕೆಳಭಾಗದಲ್ಲಿ ಕಿತ್ತಳೆ-ಹಳದಿ ಬಣ್ಣದ ಪುಡಿಯಂತಹ ಶಿಲೀಂಧ್ರ ಮಚ್ಚೆಗಳು ಕಾಣಿಸಿ ಎಲೆ ಉದುರುತ್ತವೆ."
                lower.contains("collar") || lower.contains("vine") ->
                    "ಬಳ್ಳಿಯ ಬುಡ ಕೊಳೆತು ಎಲೆಗಳು ಹಳದಿಯಾಗಿ ಶೀಘ್ರವಾಗಿ ಬಾಡುತ್ತವೆ ಮತ್ತು ಕಪ್ಪು ಮಚ್ಚೆಗಳು ಕಾಣಿಸುತ್ತವೆ."
                else ->
                    "ಎಲೆಗಳ ಮೇಲೆ ಮಚ್ಚೆಗಳು, ಹಳದಿಯಾಗುವಿಕೆ, ಬುಡ ಕೊಳೆಯುವಿಕೆ ಅಥವಾ ಕಾಯಿ/ಕಾಂಡ ಕೊರೆಯುವ ಲಕ್ಷಣಗಳು ಕಂಡುಬರುತ್ತವೆ."
            }
            AppLanguage.HINDI -> when {
                lower.contains("spindle") || lower.contains("diamond") ->
                    "पत्तियों पर राख जैसे केंद्र और भूरे किनारे वाले आँख के आकार के धब्बे; बाली की गर्दन काली पड़कर टूट जाती है।"
                lower.contains("hopperburn") ->
                    "पौधों के निचले हिस्से में रस चूसने से गोलाकार पैच में फसल झुलसी हुई (Hopperburn) दिखाई देती है।"
                lower.contains("dead heart") ->
                    "लार्वा तने के भीतर छेद करते हैं जिससे बीच की गोभ सूख जाती है (Dead Heart) और सफ़ेद खाली बालियाँ निकलती हैं।"
                lower.contains("water-soaked") || lower.contains("nut shedding") ->
                    "मानसून में कच्चे फलों पर पानी भरे गहरे धब्बे पड़ते हैं और फल भारी मात्रा में झड़ने लगते हैं।"
                lower.contains("orange powdery") ->
                    "पत्तियों की निचली सतह पर नारंगी-पीले पाउडर जैसे फफूंद के धब्बे बनते हैं और पत्तियाँ गिर जाती हैं।"
                lower.contains("collar") || lower.contains("vine") ->
                    "बेल के आधार (कॉलर) में सड़न, पत्तियों का अचानक पीला पड़ना और पूरी बेल का मुरझाना।"
                else ->
                    "पत्तियों पर धब्बे, पीलापन, जड़/तना सड़न या फली छेदक के लक्षण दिखाई देते हैं।"
            }
            else -> rawSymptoms
        }
    }

    /**
     * Translates pathology treatment / prevention / PHI text into Kannada and Hindi while strictly preserving
     * all chemical and bio-input names (Tricyclazole, Isoprothiolane, Cartap Hydrochloride, Chlorantraniliprole,
     * Pseudomonas fluorescens, Trichoderma harzianum, NSKE, Bordeaux, CuSO4, etc.) in English.
     */
    fun localizePathologyTabContent(tabIndex: Int, item: com.example.data.model.PathologyRecord, lang: AppLanguage): String {
        val raw = when (tabIndex) {
            0 -> item.preventiveMeasures
            1 -> item.chemicalControl
            2 -> item.organicControl
            else -> item.safetyPrecautions
        }
        if (lang == AppLanguage.ENGLISH) return raw

        return when (lang) {
            AppLanguage.KANNADA -> when (tabIndex) {
                0 -> "ಪ್ರಮಾಣೀಕೃತ ರೋಗ-ನಿರೋಧಕ ತಳಿಗಳನ್ನು ಬಳಸಿ. ಅತಿಯಾದ ಸಾರಜನಕ (Urea) ಗೊಬ್ಬರ ತಪ್ಪಿಸಿ, ಉತ್ತಮ ಗಾಳಿ-ಬೆಳಕು ಮತ್ತು ಬಸಿಗಾಲುವೆ ವ್ಯವಸ್ಥೆ ಕಾಪಾಡಿ. ಮೂಲ: ($raw)"
                1 -> "ಶಿಫಾರಸು ಮಾಡಿದ ರಾಸಾಯನಿಕ ಸಿಂಪಡಣೆ: $raw — ಬೆಳಿಗ್ಗೆ ಅಥವಾ ಸಂಜೆ ತಂಪಾದ ವೇಳೆಯಲ್ಲಿ 15L ನ್ಯಾಪ್‌ಸ್ಯಾಕ್ ಸ್ಪ್ರೇಯರ್ ಮೂಲಕ ಎಲೆಗಳ ಎರಡೂ ಬದಿಗೆ ಸಿಂಪಡಿಸಿ."
                2 -> "ಸಾವಯವ ಮತ್ತು ಜೈವಿಕ ಹತೋಟಿ: $raw — ಜೈವಿಕ ಶಿಲೀಂಧ್ರನಾಶಕಗಳನ್ನು ರಾಸಾಯನಿಕಗಳೊಂದಿಗೆ ಬೆರೆಸಬೇಡಿ."
                else -> "ಸುರಕ್ಷತೆ ಮತ್ತು ಕೊಯ್ಲು ಪೂರ್ವ ಅವಧಿ (PHI): ಸಿಂಪಡಿಸುವಾಗ ಕೈಗವಸು ಮತ್ತು ಮಾಸ್ಕ್ ಧರಿಸಿ. $raw"
            }
            AppLanguage.HINDI -> when (tabIndex) {
                0 -> "प्रमाणित रोग-प्रतिरोधी किस्मों का प्रयोग करें। अत्यधिक नाइट्रोजन (Urea) से बचें और उचित जल निकासी व हवा का संचार रखें। विवरण: ($raw)"
                1 -> "अनुशंसित रासायनिक छिड़काव: $raw — सुबह या शाम के समय 15L नैपसैक स्प्रेयर से पत्तियों और तने पर समान छिड़काव करें।"
                2 -> "जैविक नियंत्रण: $raw — जैविक उत्पादों को रासायनिक कीटनाशकों के साथ न मिलाएं।"
                else -> "सुरक्षा एवं प्रतीक्षा अवधि (PHI): छिड़काव के समय दस्ताने और मास्क पहनें। $raw"
            }
            else -> raw
        }
    }

    fun localizeNotificationTitle(rawTitle: String, lang: AppLanguage): String {
        if (lang == AppLanguage.ENGLISH) return rawTitle
        val lower = rawTitle.lowercase()
        return when (lang) {
            AppLanguage.KANNADA -> when {
                lower.contains("top-dress") || lower.contains("nutrient") || lower.contains("urea") ->
                    "1ನೇ ಕಂತಿನ ಮೇಲುಗೊಬ್ಬರ (Neem-Coated Urea) ಸಮಯ"
                lower.contains("blast") || lower.contains("pathology") || lower.contains("humidity") ->
                    "ಬೆಂಕಿ ರೋಗ (Leaf Blast) ಮುನ್ನೆಚ್ಚರಿಕೆ"
                lower.contains("mandi") || lower.contains("apmc") || lower.contains("price") ->
                    "APMC ಮಾರುಕಟ್ಟೆ ಧಾರಣೆ ಏರಿಕೆ"
                else -> rawTitle
            }
            AppLanguage.HINDI -> when {
                lower.contains("top-dress") || lower.contains("nutrient") || lower.contains("urea") ->
                    "पहली टॉप-ड्रेसिंग (Neem-Coated Urea) की समय-सीमा"
                lower.contains("blast") || lower.contains("pathology") || lower.contains("humidity") ->
                    "पत्ती झुलसा (Leaf Blast) मौसम चेतावनी"
                lower.contains("mandi") || lower.contains("apmc") || lower.contains("price") ->
                    "APMC मंडी भाव अपडेट"
                else -> rawTitle
            }
            else -> rawTitle
        }
    }

    fun localizeNotificationMessage(rawMsg: String, lang: AppLanguage): String {
        if (lang == AppLanguage.ENGLISH) return rawMsg
        val lower = rawMsg.lowercase()
        return when (lang) {
            AppLanguage.KANNADA -> when {
                lower.contains("urea") || lower.contains("tillering") ->
                    "ನಿಮ್ಮ ಸಕ್ರಿಯ ಭತ್ತದ ಜಮೀನು ಸಸಿ ಒಡೆಯುವ ಹಂತವನ್ನು ತಲುಪಿದೆ. ಕಳೆ ತೆಗೆದು ತೇವಾಂಶ ಇರುವಾಗ Neem-Coated Urea ಮೇಲುಗೊಬ್ಬರ ಹರಡಿ."
                lower.contains("tricyclazole") || lower.contains("blast") ->
                    "ಮುಂಜಾನೆ ಇಬ್ಬನಿ ಮತ್ತು ಹೆಚ್ಚಿನ ತೇವಾಂಶ ಇರುವುದರಿಂದ ಬೆಂಕಿ ರೋಗ ತಡೆಯಲು Tricyclazole 75 WP @ 0.6 g/L ಸಿಂಪಡಿಸಿ."
                lower.contains("apmc") || lower.contains("quintal") ->
                    "ಹತ್ತಿರದ APMC ಮಾರುಕಟ್ಟೆಯಲ್ಲಿ ಉತ್ತಮ ಆವಕ ಮತ್ತು ಸ್ಥಿರ ಮಾದರಿ ಧಾರಣೆ ದಾಖಲಾಗಿದೆ. ಮಾರಾಟಕ್ಕೆ ಮುನ್ನ ಶೇ. 13 ತೇವಾಂಶಕ್ಕೆ ಒಣಗಿಸಿ."
                else -> rawMsg
            }
            AppLanguage.HINDI -> when {
                lower.contains("urea") || lower.contains("tillering") ->
                    "आपका सक्रिय धान खेत कल्ले फूटने की अवस्था में है। निराई के बाद नमी रहते हुए Neem-Coated Urea टॉप-ड्रेसिंग करें।"
                lower.contains("tricyclazole") || lower.contains("blast") ->
                    "सुबह की ओस और अधिक नमी के कारण पत्ती झुलसा रोकथाम हेतु Tricyclazole 75 WP @ 0.6 g/L का छिड़काव करें।"
                lower.contains("apmc") || lower.contains("quintal") ->
                    "नज़दीकी APMC मंडी में अच्छी आवक और उच्च मॉडल भाव दर्ज किया गया है। बिक्री से पहले उपज को 13% नमी तक सुखाएं।"
                else -> rawMsg
            }
            else -> rawMsg
        }
    }

    fun computeStageCalendarWindow(isoDate: String?, dayRange: String): String {
        val nums = Regex("""\d+""").findAll(dayRange).mapNotNull { it.value.toIntOrNull() }.toList()
        val startDas = nums.getOrNull(0) ?: 0
        val endDas = nums.getOrNull(1) ?: (startDas + 15)
        return computeStageCalendarWindow(isoDate, startDas, endDas)
    }

    /**
     * Computes practical 15-Liter knapsack sprayer tank dosage from per-liter rates
     * (e.g., "0.6 g/L" -> "9 g per 15L tank • ~33 tanks for 1.4 ha").
     */
    fun scaleSprayForKnapsack15L(
        rawTreatment: String,
        areaHa: Double,
        lang: AppLanguage = AppLanguage.ENGLISH
    ): String {
        val safeHa = areaHa.coerceAtLeast(0.1)
        val tanksForPlot = (safeHa * 25.0).roundToInt().coerceAtLeast(1) // ~375L/ha = 25 knapsack tanks/ha
        val rateRegex = Regex("""(\d+(?:\.\d+)?)\s*(g|ml)\s*/\s*L""", RegexOption.IGNORE_CASE)
        val match = rateRegex.find(rawTreatment)

        return if (match != null) {
            val perLiter = match.groupValues[1].toDoubleOrNull() ?: 1.0
            val unit = match.groupValues[2]
            val per15LTank = perLiter * 15.0
            val formattedDose = if (per15LTank % 1.0 == 0.0) {
                "${per15LTank.toInt()} $unit"
            } else {
                "${String.format(Locale.US, "%.1f", per15LTank)} $unit"
            }
            when (lang) {
                AppLanguage.KANNADA -> "15L ಟ್ಯಾಂಕ್‌ಗೆ: $formattedDose ಬೆರೆಸಿ (ನಿಮ್ಮ ಜಮೀನಿಗೆ ಸುಮಾರು $tanksForPlot ಟ್ಯಾಂಕ್)"
                AppLanguage.HINDI -> "15L टैंक खुराक: $formattedDose मिलाएं (आपके खेत के लिए ~$tanksForPlot टैंक)"
                AppLanguage.ENGLISH -> "$formattedDose per 15L knapsack tank (~$tanksForPlot tanks for your plot)"
            }
        } else if (rawTreatment.contains("1% Bordeaux", ignoreCase = true)) {
            when (lang) {
                AppLanguage.KANNADA -> "15L ಟ್ಯಾಂಕ್‌ಗೆ: 150 g CuSO4 + 150 g ಸುಣ್ಣ (1% Bordeaux ದ್ರಾವಣ)"
                AppLanguage.HINDI -> "15L टैंक: 150 g CuSO4 + 150 g चूना (1% Bordeaux मिश्रण)"
                AppLanguage.ENGLISH -> "150 g CuSO4 + 150 g Lime per 15L tank (1% Bordeaux mixture)"
            }
        } else {
            when (lang) {
                AppLanguage.KANNADA -> "15L ನ್ಯಾಪ್‌ಸ್ಯಾಕ್ ಸ್ಪ್ರೇಯರ್ ಟ್ಯಾಂಕ್ ಬಳಸಿ (ಪ್ರತಿ ಹೆಕ್ಟೇರ್‌ಗೆ ~25 ಟ್ಯಾಂಕ್ ನೀರು)"
                AppLanguage.HINDI -> "15L नैपसैक स्प्रेयर टैंक का उपयोग करें (~$tanksForPlot टैंक आपके खेत के लिए)"
                AppLanguage.ENGLISH -> "Standard 15L knapsack tank mix (~$tanksForPlot tanks for your plot)"
            }
        }
    }
}

val LocalBhoomiStrings = staticCompositionLocalOf { EnglishStrings }
val LocalAppLanguage = staticCompositionLocalOf { AppLanguage.ENGLISH }

