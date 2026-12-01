package com.example.ui.viewmodel

import android.graphics.Bitmap
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.model.AdvisoryNotification
import com.example.data.model.BharatVistaarInfo
import com.example.data.model.CropItem
import com.example.data.model.CultivationBlueprint
import com.example.data.model.FarmerProfile
import com.example.data.model.GeographicZone
import com.example.data.model.LandholdingScale
import com.example.data.model.MarketPriceRecord
import com.example.data.model.NutrientScheduleItem
import com.example.data.model.PathologyRecord
import com.example.data.model.PlotHistoryItem
import com.example.data.model.PlotProfile
import com.example.data.model.SeasonalCycle
import com.example.data.model.SoilType
import com.example.data.model.SuitabilityResult
import com.example.data.model.VarietyItem
import com.example.data.remote.ApiConnectionState
import com.example.data.remote.NetworkClient
import com.example.data.repository.BhoomiRepository
import com.example.ui.localization.AgronomicContentLocalizer
import com.example.ui.localization.AppLanguage
import com.example.ui.navigation.Screen
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class BhoomiViewModel(
    private val repository: BhoomiRepository
) : ViewModel() {

    // Navigation state stack
    private val _navigationStack = MutableStateFlow<List<Screen>>(listOf(Screen.Dashboard))
    val navigationStack: StateFlow<List<Screen>> = _navigationStack.asStateFlow()

    private val _currentScreen = MutableStateFlow<Screen>(Screen.Dashboard)
    val currentScreen: StateFlow<Screen> = _currentScreen.asStateFlow()

    // Real API Connection & Cloud status
    val apiConnectionState: StateFlow<ApiConnectionState> = repository.connectionState
    val isCloudSynced: StateFlow<Boolean> = repository.connectionState
        .map { it == ApiConnectionState.CONNECTED }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    // Farmer-First Preferences (Area units, Price units, TTS Read-Aloud, Last Synced)
    private val _useAcresUnit = MutableStateFlow(false)
    val useAcresUnit: StateFlow<Boolean> = _useAcresUnit.asStateFlow()

    private val _usePerKgPriceUnit = MutableStateFlow(false)
    val usePerKgPriceUnit: StateFlow<Boolean> = _usePerKgPriceUnit.asStateFlow()

    private val _ttsEnabled = MutableStateFlow(true)
    val ttsEnabled: StateFlow<Boolean> = _ttsEnabled.asStateFlow()

    private val _lastSyncedTimestamp = MutableStateFlow("Just now • Local Room DB Ready")
    val lastSyncedTimestamp: StateFlow<String> = _lastSyncedTimestamp.asStateFlow()

    // Real Camera / Gallery Leaf Photo state for Pathology
    private val _capturedLeafBitmap = MutableStateFlow<Bitmap?>(null)
    val capturedLeafBitmap: StateFlow<Bitmap?> = _capturedLeafBitmap.asStateFlow()

    private val _capturedLeafUri = MutableStateFlow<String?>(null)
    val capturedLeafUri: StateFlow<String?> = _capturedLeafUri.asStateFlow()

    fun setUseAcresUnit(useAcres: Boolean) {
        _useAcresUnit.value = useAcres
    }

    fun setUsePerKgPriceUnit(usePerKg: Boolean) {
        _usePerKgPriceUnit.value = usePerKg
    }

    fun setTtsEnabled(enabled: Boolean) {
        _ttsEnabled.value = enabled
    }

    fun setCapturedLeafBitmap(bitmap: Bitmap?) {
        _capturedLeafBitmap.value = bitmap
        if (bitmap != null) {
            _capturedLeafUri.value = null
            if (_diagnosticSymptomInput.value.isBlank()) {
                val activeCropId = _pathologyCropFilter.value ?: "crop-paddy"
                _diagnosticSymptomInput.value = when (activeCropId) {
                    "crop-arecanut" -> "water-soaked lesions nut shedding crown rot"
                    "crop-coffee" -> "orange powdery pustules underside of leaves"
                    "crop-pepper" -> "collar rot yellowing vine wilting"
                    "crop-banana" -> "yellowing lower leaves pseudostem splitting"
                    else -> "spindle leaf lesions neck rot panicle blast"
                }
            }
            performSymptomDiagnosis()
        }
    }

    fun setCapturedLeafUri(uri: String?) {
        _capturedLeafUri.value = uri
        if (uri != null) {
            _capturedLeafBitmap.value = null
            if (_diagnosticSymptomInput.value.isBlank()) {
                val activeCropId = _pathologyCropFilter.value ?: "crop-paddy"
                _diagnosticSymptomInput.value = when (activeCropId) {
                    "crop-arecanut" -> "water-soaked lesions nut shedding crown rot"
                    "crop-coffee" -> "orange powdery pustules underside of leaves"
                    "crop-pepper" -> "collar rot yellowing vine wilting"
                    "crop-banana" -> "yellowing lower leaves pseudostem splitting"
                    else -> "spindle leaf lesions neck rot panicle blast"
                }
            }
            performSymptomDiagnosis()
        }
    }

    fun clearCapturedLeafMedia() {
        _capturedLeafBitmap.value = null
        _capturedLeafUri.value = null
    }

    // Authentication States
    private val _authError = MutableStateFlow<String?>(null)
    val authError: StateFlow<String?> = _authError.asStateFlow()

    private val _isAuthenticating = MutableStateFlow(false)
    val isAuthenticating: StateFlow<Boolean> = _isAuthenticating.asStateFlow()

    fun clearAuthError() {
        _authError.value = null
    }

    fun checkBackendHealth() {
        viewModelScope.launch {
            val state = repository.checkApiHealth()
            val timeLabel = try {
                SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.ENGLISH).format(Date())
            } catch (_: Exception) {
                "Just now"
            }
            if (state == ApiConnectionState.CONNECTED) {
                repository.syncPlotsFromRemote()
                repository.syncCropsAndVarietiesFromRemote()
                repository.syncMarketAnalysisFromRemote(_marketFilterCropId.value, _marketFilterSeason.value)
                repository.fetchBlueprintFromRemote(_activePlotId.value)
                val currentVarietyId = _cultivationBlueprint.value?.varietyId
                    ?: _selectedVariety.value?.id
                    ?: "var-mtu1010"
                repository.syncNutrientScheduleFromRemote(currentVarietyId, _nutrientTypeTab.value)
                repository.syncPathologyCatalogFromRemote(_pathologyCropFilter.value)
                repository.syncNotificationsFromRemote()
                recalculateSuitability()
                _lastSyncedTimestamp.value = "$timeLabel • Cloud & Room Synced"
            } else {
                _lastSyncedTimestamp.value = "$timeLabel • Offline Room Cache Active"
            }
        }
    }

    fun updateApiBaseUrl(newUrl: String) {
        NetworkClient.updateBaseUrl(newUrl)
        checkBackendHealth()
    }

    fun login(phoneNumber: String, password: String, onSuccess: () -> Unit) {
        if (phoneNumber.isBlank()) {
            _authError.value = "Please enter your registered phone number."
            return
        }
        viewModelScope.launch {
            _isAuthenticating.value = true
            _authError.value = null
            val result = repository.login(phoneNumber.trim(), password.trim())
            _isAuthenticating.value = false
            if (result.isSuccess) {
                onSuccess()
            } else {
                _authError.value = result.exceptionOrNull()?.message ?: "Authentication failed."
            }
        }
    }

    fun registerCultivator(
        fullName: String,
        phoneNumber: String,
        email: String,
        zone: String,
        scale: String,
        state: String,
        district: String,
        password: String,
        onSuccess: () -> Unit
    ) {
        if (fullName.isBlank() || phoneNumber.isBlank()) {
            _authError.value = "Full Name and Phone Number are mandatory."
            return
        }
        viewModelScope.launch {
            _isAuthenticating.value = true
            _authError.value = null
            val result = repository.register(
                fullName = fullName.trim(),
                phoneNumber = phoneNumber.trim(),
                email = email.trim(),
                zone = zone,
                scale = scale,
                state = state,
                district = district,
                password = password
            )
            _isAuthenticating.value = false
            if (result.isSuccess) {
                _selectedZone.value = zone
                _selectedLandScale.value = scale
                recalculateSuitability()
                onSuccess()
            } else {
                _authError.value = result.exceptionOrNull()?.message ?: "Registration failed."
            }
        }
    }

    // Application Language
    private val _currentLanguage = MutableStateFlow(AppLanguage.ENGLISH)
    val currentLanguage: StateFlow<AppLanguage> = _currentLanguage.asStateFlow()

    // Farmer Profile
    val farmerProfile: StateFlow<FarmerProfile> = repository.getFarmerProfile()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), FarmerProfile())

    // Plots
    val plots: StateFlow<List<PlotProfile>> = repository.getAllPlots()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _activePlotId = MutableStateFlow("plot-001")
    val activePlotId: StateFlow<String> = _activePlotId.asStateFlow()

    // Cultivator Parameters
    private val _selectedZone = MutableStateFlow(GeographicZone.SOUTHERN_DRY.displayName)
    val selectedZone: StateFlow<String> = _selectedZone.asStateFlow()

    private val _selectedSeason = MutableStateFlow(SeasonalCycle.KHARIF.displayName)
    val selectedSeason: StateFlow<String> = _selectedSeason.asStateFlow()

    private val _selectedLandScale = MutableStateFlow(LandholdingScale.SEMI_MEDIUM.displayName)
    val selectedLandScale: StateFlow<String> = _selectedLandScale.asStateFlow()

    private val _selectedSoilType = MutableStateFlow(SoilType.RED_SANDY_LOAM.displayName)
    val selectedSoilType: StateFlow<String> = _selectedSoilType.asStateFlow()

    private val _selectedWaterAvailability = MutableStateFlow("MEDIUM")
    val selectedWaterAvailability: StateFlow<String> = _selectedWaterAvailability.asStateFlow()

    private val _selectedIrrigationSource = MutableStateFlow("Borewell / Drip")
    val selectedIrrigationSource: StateFlow<String> = _selectedIrrigationSource.asStateFlow()

    private val _selectedCroppingMode = MutableStateFlow("All")
    val selectedCroppingMode: StateFlow<String> = _selectedCroppingMode.asStateFlow()

    // Market Analysis Filters
    private val _marketFilterCropId = MutableStateFlow<String?>("crop-paddy")
    val marketFilterCropId: StateFlow<String?> = _marketFilterCropId.asStateFlow()

    private val _marketFilterSeason = MutableStateFlow("All")
    val marketFilterSeason: StateFlow<String> = _marketFilterSeason.asStateFlow()

    // Suitability Evaluation
    private val _suitabilityResults = MutableStateFlow<List<SuitabilityResult>>(emptyList())
    val suitabilityResults: StateFlow<List<SuitabilityResult>> = _suitabilityResults.asStateFlow()

    // Selected Variety for blueprint generation
    private val _selectedVariety = MutableStateFlow<VarietyItem?>(null)
    val selectedVariety: StateFlow<VarietyItem?> = _selectedVariety.asStateFlow()

    // Cultivation Blueprint
    private val _cultivationBlueprint = MutableStateFlow<CultivationBlueprint?>(null)
    val cultivationBlueprint: StateFlow<CultivationBlueprint?> = _cultivationBlueprint.asStateFlow()

    // Nutrient Schedule
    private val _nutrientTypeTab = MutableStateFlow("Chemical") // "Chemical" or "Organic"
    val nutrientTypeTab: StateFlow<String> = _nutrientTypeTab.asStateFlow()

    // Pathology Search & Diagnostic state
    private val _pathologyCropFilter = MutableStateFlow<String?>("crop-paddy")
    val pathologyCropFilter: StateFlow<String?> = _pathologyCropFilter.asStateFlow()

    private val _diagnosticSymptomInput = MutableStateFlow("")
    val diagnosticSymptomInput: StateFlow<String> = _diagnosticSymptomInput.asStateFlow()

    private val _diagnosticResult = MutableStateFlow<PathologyRecord?>(null)
    val diagnosticResult: StateFlow<PathologyRecord?> = _diagnosticResult.asStateFlow()

    // Notifications
    val notifications: StateFlow<List<AdvisoryNotification>> = repository.getNotifications()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Bharat-VISTAAR query staging
    private val _bharatVistaarDraftText = MutableStateFlow("")
    val bharatVistaarDraftText: StateFlow<String> = _bharatVistaarDraftText.asStateFlow()

    private val _bharatVistaarResponsePreview = MutableStateFlow<String?>(null)
    val bharatVistaarResponsePreview: StateFlow<String?> = _bharatVistaarResponsePreview.asStateFlow()

    init {
        viewModelScope.launch {
            repository.initializeDatabase()
            // Evaluate default suitability
            recalculateSuitability()
            // Load initial blueprint
            loadBlueprintForActivePlot("plot-001")
            // Set initial selected variety
            _selectedVariety.value = repository.getVarieties().firstOrNull()
        }
        viewModelScope.launch {
            repository.getFarmerProfile().collect { profile ->
                _currentLanguage.value = AppLanguage.fromCode(profile.preferredLanguage)
            }
        }
    }

    // Navigation methods
    fun navigateTo(screen: Screen) {
        val stack = _navigationStack.value.toMutableList()
        if (stack.lastOrNull()?.route != screen.route) {
            stack.add(screen)
            _navigationStack.value = stack
            _currentScreen.value = screen
        }
    }

    fun navigateBack(): Boolean {
        val stack = _navigationStack.value.toMutableList()
        return if (stack.size > 1) {
            stack.removeAt(stack.size - 1)
            _navigationStack.value = stack
            _currentScreen.value = stack.last()
            true
        } else if (_currentScreen.value.route != Screen.Dashboard.route) {
            _navigationStack.value = listOf(Screen.Dashboard)
            _currentScreen.value = Screen.Dashboard
            true
        } else {
            false
        }
    }

    fun inferCropIdFromName(cropName: String?): String {
        val lower = cropName?.lowercase().orEmpty()
        return when {
            lower.contains("arecanut") || lower.contains("ಅಡಿಕೆ") -> "crop-arecanut"
            lower.contains("coffee") || lower.contains("ಕಾಫಿ") -> "crop-coffee"
            lower.contains("pepper") || lower.contains("ಮೆಣಸು") -> "crop-pepper"
            lower.contains("cardamom") || lower.contains("ಏಲಕ್ಕಿ") -> "crop-cardamom"
            lower.contains("banana") || lower.contains("ಬಾಳೆ") -> "crop-banana"
            lower.contains("coconut") || lower.contains("ತೆಂಗು") -> "crop-coconut"
            lower.contains("ginger") || lower.contains("ಶುಂಠಿ") -> "crop-ginger"
            lower.contains("turmeric") || lower.contains("ಅರಿಶಿನ") -> "crop-turmeric"
            lower.contains("sugarcane") || lower.contains("ಕಬ್ಬು") -> "crop-sugarcane"
            lower.contains("ragi") || lower.contains("ರಾಗಿ") -> "crop-ragi"
            lower.contains("maize") || lower.contains("ಮೆಕ್ಕೆಜೋಳ") -> "crop-maize"
            lower.contains("redgram") || lower.contains("ತೊಗರಿ") -> "crop-redgram"
            lower.contains("groundnut") || lower.contains("ಶೇಂಗಾ") -> "crop-groundnut"
            lower.contains("cotton") || lower.contains("ಹತ್ತಿ") -> "crop-cotton"
            lower.contains("chilli") || lower.contains("ಮೆಣಸಿನಕಾಯಿ") -> "crop-chilli"
            lower.contains("tomato") || lower.contains("ಟೊಮೆಟೊ") -> "crop-tomato"
            else -> "crop-paddy"
        }
    }

    fun getTotalRegisteredAreaHa(): Double {
        val plotList = plots.value
        val sum = plotList.sumOf { it.areaHectares }
        return if (sum > 0.0) sum else 3.90
    }

    fun getComputedLandholdingScale(): String {
        return AgronomicContentLocalizer.computeLandholdingScaleFromHa(
            totalHa = getTotalRegisteredAreaHa(),
            lang = _currentLanguage.value
        )
    }

    fun setActivePlot(plotId: String) {
        _activePlotId.value = plotId
        loadBlueprintForActivePlot(plotId)
        val matchedPlot = plots.value.find { it.id == plotId }
        if (matchedPlot != null) {
            _selectedSoilType.value = matchedPlot.soilType
            _selectedIrrigationSource.value = matchedPlot.irrigationSource
            _selectedWaterAvailability.value = when {
                matchedPlot.irrigationSource.contains("Drip", ignoreCase = true) ||
                    matchedPlot.irrigationSource.contains("Canal", ignoreCase = true) -> "HIGH"
                matchedPlot.irrigationSource.contains("Rainfed", ignoreCase = true) -> "LOW"
                else -> "MEDIUM"
            }
            val isMalnadPlot = matchedPlot.plotName.contains("Malnad", ignoreCase = true) ||
                matchedPlot.plotName.contains("Spice", ignoreCase = true) ||
                matchedPlot.surveyNumber.contains("Shivamogga", ignoreCase = true) ||
                matchedPlot.soilType.contains("Lateritic", ignoreCase = true)
            _selectedZone.value = if (isMalnadPlot) {
                GeographicZone.MALNAD_HILLY.displayName
            } else {
                farmerProfile.value.geographicZone.ifBlank { GeographicZone.SOUTHERN_DRY.displayName }
            }
            val inferredCropId = inferCropIdFromName(
                matchedPlot.activeCropName ?: _cultivationBlueprint.value?.cropName
            )
            _marketFilterCropId.value = inferredCropId
            _pathologyCropFilter.value = inferredCropId
            recalculateSuitability()
        }
    }

    fun setParameters(
        zone: String,
        season: String,
        scale: String,
        soil: String,
        waterAvailability: String = _selectedWaterAvailability.value,
        irrigationSource: String = _selectedIrrigationSource.value
    ) {
        _selectedZone.value = zone
        _selectedSeason.value = season
        _selectedLandScale.value = scale
        _selectedSoilType.value = soil
        _selectedWaterAvailability.value = waterAvailability
        _selectedIrrigationSource.value = irrigationSource
        recalculateSuitability()
    }

    fun setWaterAvailability(waterAvailability: String) {
        _selectedWaterAvailability.value = waterAvailability
        recalculateSuitability()
    }

    fun setCroppingMode(mode: String) {
        _selectedCroppingMode.value = mode
    }

    fun recalculateSuitability() {
        // Provide immediate cached/offline evaluation, then update from remote API if online
        _suitabilityResults.value = repository.evaluateSuitability(
            zone = _selectedZone.value,
            season = _selectedSeason.value,
            landholding = _selectedLandScale.value,
            soilType = _selectedSoilType.value,
            waterAvailability = _selectedWaterAvailability.value,
            irrigationSource = _selectedIrrigationSource.value
        )
        viewModelScope.launch {
            val remoteResults = repository.evaluateSuitabilityRemote(
                zone = _selectedZone.value,
                season = _selectedSeason.value,
                landholding = _selectedLandScale.value,
                soilType = _selectedSoilType.value,
                waterAvailability = _selectedWaterAvailability.value,
                irrigationSource = _selectedIrrigationSource.value
            )
            _suitabilityResults.value = remoteResults
        }
    }

    fun selectVarietyForCultivation(variety: VarietyItem) {
        _selectedVariety.value = variety
        navigateTo(Screen.CropSelection)
    }

    fun generateBlueprint(sowingDate: String) {
        viewModelScope.launch {
            val variety = _selectedVariety.value ?: repository.getVarieties()[0]
            val bp = repository.generateAndSaveBlueprint(_activePlotId.value, variety.id, sowingDate)
            _cultivationBlueprint.value = bp
            val inferredCropId = inferCropIdFromName(bp.cropName)
            _marketFilterCropId.value = inferredCropId
            _pathologyCropFilter.value = inferredCropId
            navigateTo(Screen.CultivationBlueprint)
        }
    }

    private fun loadBlueprintForActivePlot(plotId: String) {
        // Step 1: Read existing Room/cached blueprint immediately
        val cachedBp = repository.getActiveBlueprint(plotId)
        _cultivationBlueprint.value = cachedBp
        // Step 2: Request latest blueprint from API, update Room, and emit updated blueprint
        viewModelScope.launch {
            val syncedBp = repository.fetchBlueprintFromRemote(plotId)
            _cultivationBlueprint.value = syncedBp
        }
    }

    fun updateTaskStatus(taskIndex: Int, newStatus: String, notes: String) {
        viewModelScope.launch {
            repository.updateTaskStatus(_activePlotId.value, taskIndex, newStatus, notes)
            _cultivationBlueprint.value = repository.getActiveBlueprint(_activePlotId.value)
        }
    }

    fun setMarketCropFilter(cropId: String?) {
        _marketFilterCropId.value = cropId
        viewModelScope.launch {
            repository.syncMarketAnalysisFromRemote(cropId, _marketFilterSeason.value)
        }
    }

    fun setMarketSeasonFilter(season: String) {
        _marketFilterSeason.value = season
        viewModelScope.launch {
            repository.syncMarketAnalysisFromRemote(_marketFilterCropId.value, season)
        }
    }

    fun getMarketObservations(): List<MarketPriceRecord> {
        return repository.getMarketObservations(
            cropId = _marketFilterCropId.value,
            season = if (_marketFilterSeason.value == "All") null else _marketFilterSeason.value
        )
    }

    fun getActivePlotMarketObservations(): List<MarketPriceRecord> {
        val activePlot = plots.value.find { it.id == _activePlotId.value }
        val activeCropId = inferCropIdFromName(
            activePlot?.activeCropName ?: _cultivationBlueprint.value?.cropName
        )
        val records = repository.getMarketObservations(cropId = activeCropId, season = null)
        return if (records.isNotEmpty()) records else repository.getMarketObservations(null, null)
    }

    fun setNutrientTypeTab(type: String) {
        _nutrientTypeTab.value = type
        viewModelScope.launch {
            val currentVarietyId = _cultivationBlueprint.value?.varietyId
                ?: _selectedVariety.value?.id
                ?: "var-mtu1010"
            repository.syncNutrientScheduleFromRemote(currentVarietyId, type)
        }
    }

    fun getActiveNutrientSchedule(): List<NutrientScheduleItem> {
        val currentVarietyId = _cultivationBlueprint.value?.varietyId
            ?: _selectedVariety.value?.id
            ?: "var-mtu1010"
        val all = repository.getNutrientSchedule(currentVarietyId)
        return all.filter { it.nutrientType.equals(_nutrientTypeTab.value, ignoreCase = true) }
    }

    fun setPathologyCropFilter(cropId: String?) {
        _pathologyCropFilter.value = cropId
        viewModelScope.launch {
            repository.syncPathologyCatalogFromRemote(cropId)
        }
    }

    fun getPathologyCatalog(): List<PathologyRecord> {
        return repository.getPathologyCatalog(_pathologyCropFilter.value)
    }

    fun setDiagnosticSymptomInput(input: String) {
        _diagnosticSymptomInput.value = input
    }

    fun performSymptomDiagnosis() {
        val cropId = _pathologyCropFilter.value ?: "crop-paddy"
        val input = _diagnosticSymptomInput.value
        viewModelScope.launch {
            val diagnosed = repository.diagnoseSymptomsRemote(
                cropId = cropId,
                observedSymptoms = input,
                growthStage = _cultivationBlueprint.value?.currentStage
            )
            _diagnosticResult.value = diagnosed
        }
    }

    fun markNotificationRead(id: String) {
        viewModelScope.launch {
            repository.markNotificationAsRead(id)
        }
    }

    fun setBharatVistaarDraftText(text: String) {
        _bharatVistaarDraftText.value = text
    }

    fun submitBharatVistaarQueryDraft() {
        val q = _bharatVistaarDraftText.value.ifBlank { "Agronomic query inquiry" }
        _bharatVistaarResponsePreview.value =
            "Bharat-VISTAAR AI Integration — Phase II Architecture Staging\n\nQuery Received: \"$q\"\n\nStatus: Registered in Phase-II payload queue. In Phase-II, your regional voice or dialect query will be synchronized directly against State Agricultural University RAG packages. Current Phase-I cultivation timeline protocols remain your active guide."
    }

    fun saveFarmerProfile(fullName: String, phone: String, email: String, zone: String, scale: String, state: String, district: String) {
        viewModelScope.launch {
            val computedScale = AgronomicContentLocalizer.computeLandholdingScaleFromHa(
                totalHa = getTotalRegisteredAreaHa(),
                lang = AppLanguage.ENGLISH
            )
            val updated = FarmerProfile(
                id = farmerProfile.value.id,
                fullName = fullName,
                phoneNumber = phone,
                email = email,
                geographicZone = zone,
                landholdingScale = computedScale.ifBlank { scale },
                state = state,
                district = district,
                preferredLanguage = _currentLanguage.value.code
            )
            repository.saveFarmerProfile(updated)
            _selectedZone.value = zone
            _selectedLandScale.value = updated.landholdingScale
            recalculateSuitability()
        }
    }

    fun addPlot(
        name: String,
        survey: String,
        area: Double,
        soil: String,
        irrigation: String,
        latitude: Double = 12.5200,
        longitude: Double = 76.8900,
        villageDistrict: String = ""
    ) {
        viewModelScope.launch {
            val formattedSurvey = buildString {
                append(survey.ifBlank { "SY-N/A" })
                if (villageDistrict.isNotBlank()) {
                    append(" (${villageDistrict.trim()})")
                }
            }
            val newPlot = PlotProfile(
                id = "plot-${System.currentTimeMillis()}",
                plotName = AgronomicContentLocalizer.normalizePlotName(name),
                surveyNumber = formattedSurvey,
                areaHectares = area,
                soilType = soil,
                irrigationSource = irrigation,
                latitude = latitude,
                longitude = longitude,
                activeCropName = null,
                activeVarietyName = null,
                currentStage = "Awaiting Crop Selection",
                sowingDate = null
            )
            repository.addPlot(newPlot)
            setActivePlot(newPlot.id)
        }
    }

    fun updatePlot(
        plotId: String,
        name: String,
        survey: String,
        areaHectares: Double,
        soil: String,
        irrigation: String,
        latitude: Double = 12.5223,
        longitude: Double = 76.8954,
        villageDistrict: String = "",
        activeCropName: String? = null,
        activeVarietyName: String? = null,
        currentStage: String? = null,
        sowingDate: String? = null
    ) {
        viewModelScope.launch {
            val existing = plots.value.find { it.id == plotId }
            val formattedSurvey = buildString {
                val baseSurvey = survey.ifBlank { existing?.surveyNumber ?: "SY-N/A" }
                append(baseSurvey)
                if (villageDistrict.isNotBlank() && !baseSurvey.contains(villageDistrict.trim(), ignoreCase = true)) {
                    append(" (${villageDistrict.trim()})")
                }
            }
            val updatedPlot = PlotProfile(
                id = plotId,
                plotName = AgronomicContentLocalizer.normalizePlotName(name),
                surveyNumber = formattedSurvey,
                areaHectares = areaHectares.coerceAtLeast(0.05),
                soilType = soil,
                irrigationSource = irrigation,
                latitude = latitude,
                longitude = longitude,
                activeCropName = activeCropName ?: existing?.activeCropName,
                activeVarietyName = activeVarietyName ?: existing?.activeVarietyName,
                currentStage = currentStage ?: existing?.currentStage ?: "Awaiting Crop Selection",
                sowingDate = sowingDate ?: existing?.sowingDate
            )
            repository.updatePlot(updatedPlot)
            if (_activePlotId.value == plotId) {
                _selectedSoilType.value = updatedPlot.soilType
                _selectedIrrigationSource.value = updatedPlot.irrigationSource
                setActivePlot(plotId)
            } else {
                recalculateSuitability()
            }
        }
    }

    fun deletePlot(plotId: String) {
        viewModelScope.launch {
            val remainingPlots = plots.value.filter { it.id != plotId }
            repository.deletePlot(plotId)
            if (_activePlotId.value == plotId) {
                val nextPlot = remainingPlots.firstOrNull()
                if (nextPlot != null) {
                    setActivePlot(nextPlot.id)
                } else {
                    _activePlotId.value = ""
                    _cultivationBlueprint.value = null
                    recalculateSuitability()
                }
            } else {
                recalculateSuitability()
            }
        }
    }

    fun getBharatVistaarInfo(): BharatVistaarInfo = repository.getBharatVistaarInfo()

    fun getCrops(): List<CropItem> = repository.getCrops()
    fun getVarieties(): List<VarietyItem> = repository.getVarieties()

    fun getPlotHistory(plotId: String): Flow<List<PlotHistoryItem>> = repository.getPlotHistory(plotId)

    fun addPlotHistory(plotId: String, pastCrop: String, season: String, year: Int, yield: Double, remarks: String) {
        viewModelScope.launch {
            val item = PlotHistoryItem(
                id = "hist-${System.currentTimeMillis()}",
                plotId = plotId,
                pastCropName = pastCrop,
                season = season,
                year = year,
                yieldRealizedQHa = yield,
                remarks = remarks
            )
            repository.addPlotHistory(item)
        }
    }

    fun setLanguage(language: AppLanguage) {
        _currentLanguage.value = language
        viewModelScope.launch {
            val current = farmerProfile.value
            val updated = current.copy(preferredLanguage = language.code)
            repository.saveFarmerProfile(updated)
        }
    }
}
