package com.example.data.repository

import android.content.Context
import com.example.data.local.BhoomiDatabase
import com.example.data.local.entity.CropEntity
import com.example.data.local.entity.CultivationTaskEntity
import com.example.data.local.entity.FarmerEntity
import com.example.data.local.entity.MarketTrendEntity
import com.example.data.local.entity.NotificationEntity
import com.example.data.local.entity.NutrientEntity
import com.example.data.local.entity.PathologyEntity
import com.example.data.local.entity.PlotCultivationHistoryEntity
import com.example.data.local.entity.PlotEntity
import com.example.data.local.entity.VarietyEntity
import com.example.data.model.AdvisoryNotification
import com.example.data.model.BharatVistaarInfo
import com.example.data.model.CropItem
import com.example.data.model.CultivationBlueprint
import com.example.data.model.CultivationStageTask
import com.example.data.model.FarmerProfile
import com.example.data.model.MarketPriceRecord
import com.example.data.model.NutrientScheduleItem
import com.example.data.model.PathologyRecord
import com.example.data.model.PlotHistoryItem
import com.example.data.model.PlotProfile
import com.example.data.model.SuitabilityResult
import com.example.data.model.VarietyItem
import com.example.data.remote.ApiConnectionState
import com.example.data.remote.BhoomiApiService
import com.example.data.remote.NetworkClient
import com.example.data.remote.dto.DiagnoseSymptomsRequest
import com.example.data.remote.dto.GenerateBlueprintRequest
import com.example.data.remote.dto.LoginRequest
import com.example.data.remote.dto.RegisterRequest
import com.example.data.remote.dto.SuitabilityRequest
import com.example.data.remote.dto.UpdateTaskStatusRequest
import com.example.data.seed.AgronomicSeedData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class BhoomiRepository(
    private val database: BhoomiDatabase,
    @Suppress("UNUSED_PARAMETER") private val context: Context? = null,
    private val apiService: BhoomiApiService = NetworkClient.getService()
) {
    private val farmerDao = database.farmerDao()
    private val plotDao = database.plotDao()
    private val plotHistoryDao = database.plotHistoryDao()
    private val cultivationTaskDao = database.cultivationTaskDao()
    private val notificationDao = database.notificationDao()
    private val marketTrendDao = database.marketTrendDao()
    private val cropDao = database.cropDao()
    private val varietyDao = database.varietyDao()
    private val nutrientDao = database.nutrientDao()
    private val pathologyDao = database.pathologyDao()

    private val _connectionState = MutableStateFlow(ApiConnectionState.DISCONNECTED)
    val connectionState: StateFlow<ApiConnectionState> = _connectionState.asStateFlow()

    private var cachedCrops: List<CropItem> = AgronomicSeedData.crops
    private var cachedVarieties: List<VarietyItem> = AgronomicSeedData.varieties
    private var cachedMarketRecords: List<MarketPriceRecord> = AgronomicSeedData.marketObservations
    private var cachedNutrientItems: List<NutrientScheduleItem> = AgronomicSeedData.nutrientSchedules
    private var cachedPathologyItems: List<PathologyRecord> = AgronomicSeedData.pathologyCatalog
    private val blueprintsByPlotId = mutableMapOf<String, CultivationBlueprint>()

    suspend fun initializeDatabase() = withContext(Dispatchers.IO) {
        val existingFarmer = farmerDao.getFarmerOnce()
        if (existingFarmer == null) {
            val defaultFarmer = AgronomicSeedData.defaultFarmer
            farmerDao.insertOrUpdateFarmer(
                FarmerEntity(
                    id = defaultFarmer.id,
                    fullName = defaultFarmer.fullName,
                    phoneNumber = defaultFarmer.phoneNumber,
                    email = defaultFarmer.email,
                    geographicZone = defaultFarmer.geographicZone,
                    landholdingScale = defaultFarmer.landholdingScale,
                    state = defaultFarmer.state,
                    district = defaultFarmer.district,
                    preferredLanguage = defaultFarmer.preferredLanguage
                )
            )
        }

        val existingPlots = plotDao.getAllPlots().firstOrNull().orEmpty()
        if (existingPlots.isEmpty()) {
            AgronomicSeedData.defaultPlots.forEach { p ->
                plotDao.insertPlot(
                    PlotEntity(
                        id = p.id,
                        plotName = p.plotName,
                        surveyNumber = p.surveyNumber,
                        areaHectares = p.areaHectares,
                        soilType = p.soilType,
                        irrigationSource = p.irrigationSource,
                        latitude = p.latitude,
                        longitude = p.longitude,
                        activeCropName = p.activeCropName,
                        activeVarietyName = p.activeVarietyName,
                        currentStage = p.currentStage,
                        sowingDate = p.sowingDate
                    )
                )
            }
            AgronomicSeedData.defaultPlotHistory.forEach { h ->
                plotHistoryDao.insertHistory(
                    PlotCultivationHistoryEntity(
                        id = h.id,
                        plotId = h.plotId,
                        pastCropName = h.pastCropName,
                        varietyName = h.varietyName,
                        season = h.season,
                        year = h.year,
                        yieldRealizedQHa = h.yieldRealizedQHa,
                        remarks = h.remarks
                    )
                )
            }
        }

        val existingCrops = cropDao.getAllCropsOnce()
        if (existingCrops.size < AgronomicSeedData.crops.size) {
            cropDao.insertCrops(
                AgronomicSeedData.crops.map {
                    CropEntity(
                        id = it.id,
                        name = it.name,
                        scientificName = it.scientificName,
                        category = it.category,
                        defaultDurationDays = it.defaultDurationDays
                    )
                }
            )
        }
        cachedCrops = cropDao.getAllCropsOnce().map {
            CropItem(
                id = it.id,
                name = it.name,
                scientificName = it.scientificName,
                category = it.category,
                defaultDurationDays = it.defaultDurationDays
            )
        }.ifEmpty { AgronomicSeedData.crops }

        val existingVarieties = varietyDao.getAllVarietiesOnce()
        if (existingVarieties.size < AgronomicSeedData.varieties.size) {
            varietyDao.insertVarieties(
                AgronomicSeedData.varieties.map {
                    VarietyEntity(
                        id = it.id,
                        cropId = it.cropId,
                        cropName = it.cropName,
                        varietyName = it.varietyName,
                        breeder = it.breeder,
                        durationDays = it.durationDays,
                        potentialYieldQHa = it.potentialYieldQHa,
                        seasonalSuitability = it.seasonalSuitability.joinToString("|"),
                        recommendedZones = it.recommendedZones.joinToString("|"),
                        soilAffinity = it.soilAffinity.joinToString("|"),
                        waterRequirement = it.waterRequirementLevel,
                        resistanceProfile = it.resistanceProfile,
                        commercialViabilityScore = it.commercialViabilityScore
                    )
                }
            )
        }
        cachedVarieties = AgronomicSeedData.varieties

        val existingTrends = marketTrendDao.getAllTrendsOnce()
        if (existingTrends.size < AgronomicSeedData.marketObservations.size) {
            marketTrendDao.insertTrends(
                AgronomicSeedData.marketObservations.map {
                    MarketTrendEntity(
                        id = it.id,
                        cropId = it.cropId,
                        varietyName = it.varietyName,
                        marketMandi = it.mandiName,
                        modalPriceQuintal = it.modalPriceInrQuintal.toDouble(),
                        minPriceQuintal = it.minPriceInrQuintal.toDouble(),
                        maxPriceQuintal = it.maxPriceInrQuintal.toDouble(),
                        arrivalVolumeMT = it.arrivalTonnes.toDouble(),
                        demandIndex = it.demandIndex.toDouble(),
                        monthYear = it.monthLabel,
                        isSampleData = it.isSampleData
                    )
                }
            )
        }

        val existingNutrients = nutrientDao.getAllSchedulesOnce()
        if (existingNutrients.size < AgronomicSeedData.nutrientSchedules.size) {
            nutrientDao.insertSchedules(
                AgronomicSeedData.nutrientSchedules.map {
                    NutrientEntity(
                        id = it.id,
                        varietyId = it.varietyId,
                        growthStage = it.growthStage,
                        das = it.das,
                        nutrientType = it.nutrientType,
                        fertilizerName = it.fertilizerName,
                        macronutrientSplit = it.macronutrientSplit,
                        dosage = it.dosage,
                        timing = it.timing,
                        method = it.method,
                        instructions = it.instructions
                    )
                }
            )
        }

        val existingPathology = pathologyDao.getAllPathologyOnce()
        if (existingPathology.size < AgronomicSeedData.pathologyCatalog.size) {
            pathologyDao.insertPathology(
                AgronomicSeedData.pathologyCatalog.map {
                    PathologyEntity(
                        id = it.id,
                        cropId = it.cropId,
                        pestOrDiseaseName = it.pestOrDiseaseName,
                        pathogenCategory = it.pathogenCategory,
                        visualSymptoms = it.visualSymptoms,
                        criticalStages = it.criticalStages,
                        preventativeSpray = it.preventativeSpray,
                        chemicalTreatment = it.chemicalTreatment,
                        organicTreatment = it.organicTreatment,
                        safetyPrecautions = it.safetyPrecautions
                    )
                }
            )
        }

        val existingNotifications = notificationDao.getAllNotifications().firstOrNull().orEmpty()
        if (existingNotifications.isEmpty()) {
            notificationDao.insertNotifications(
                AgronomicSeedData.defaultNotifications.map {
                    NotificationEntity(
                        id = it.id,
                        title = it.title,
                        message = it.message,
                        category = it.category,
                        isRead = it.isRead,
                        actionRoute = it.actionRoute,
                        createdAt = it.createdAt
                    )
                }
            )
        }

        if (!blueprintsByPlotId.containsKey("plot-001")) {
            val defaultVariety = AgronomicSeedData.varieties.find { it.id == "var-mtu1010" }
                ?: AgronomicSeedData.varieties.first()
            blueprintsByPlotId["plot-001"] = AgronomicSeedData.generateBlueprintForVariety(
                plotId = "plot-001",
                variety = defaultVariety,
                sowingDate = "2025-02-01"
            )
        }
        if (!blueprintsByPlotId.containsKey("plot-002")) {
            val arecaVariety = AgronomicSeedData.varieties.find { it.id == "var-mohitnagar" }
                ?: AgronomicSeedData.varieties.first()
            blueprintsByPlotId["plot-002"] = AgronomicSeedData.generateBlueprintForVariety(
                plotId = "plot-002",
                variety = arecaVariety,
                sowingDate = "2025-01-15"
            )
        }
    }

    suspend fun checkApiHealth(): ApiConnectionState = withContext(Dispatchers.IO) {
        _connectionState.value = ApiConnectionState.CONNECTING
        try {
            val response = NetworkClient.getService().checkHealth()
            if (response.isSuccessful && response.body()?.api == "UP") {
                _connectionState.value = ApiConnectionState.CONNECTED
            } else {
                _connectionState.value = ApiConnectionState.DISCONNECTED
            }
        } catch (_: Exception) {
            _connectionState.value = ApiConnectionState.DISCONNECTED
        }
        _connectionState.value
    }

    suspend fun login(phoneNumber: String, password: String): Result<FarmerProfile> = withContext(Dispatchers.IO) {
        try {
            val response = NetworkClient.getService().login(LoginRequest(phoneNumber, password))
            if (response.isSuccessful && response.body() != null) {
                val body = response.body()!!
                if (body.token.isNotBlank()) {
                    NetworkClient.setAuthToken(body.token)
                }
                _connectionState.value = ApiConnectionState.CONNECTED
                val userDto = body.cultivator ?: body.user
                val currentLang = farmerDao.getFarmerOnce()?.preferredLanguage ?: "en"
                val profile = if (userDto != null) {
                    FarmerProfile(
                        id = userDto.id.ifBlank { "FARMER-KA-2025" },
                        fullName = userDto.fullName.ifBlank { "Ramesh Gowda" },
                        phoneNumber = userDto.phoneNumber.ifBlank { phoneNumber },
                        email = userDto.email,
                        geographicZone = userDto.geographicZone.ifBlank { "Southern Dry Zone" },
                        landholdingScale = userDto.landholdingScale.ifBlank { "Small (1.0 – 2.0 ha)" },
                        state = userDto.state.ifBlank { "Karnataka" },
                        district = userDto.district.ifBlank { "Mandya" },
                        preferredLanguage = userDto.preferredLanguage.ifBlank { currentLang }
                    )
                } else {
                    AgronomicSeedData.defaultFarmer.copy(phoneNumber = phoneNumber, preferredLanguage = currentLang)
                }
                saveFarmerProfile(profile)
                Result.success(profile)
            } else {
                Result.failure(Exception("Invalid phone number or password."))
            }
        } catch (_: Exception) {
            val existing = farmerDao.getFarmerOnce()
            val fallback = if (existing != null) {
                FarmerProfile(
                    id = existing.id,
                    fullName = existing.fullName,
                    phoneNumber = phoneNumber,
                    email = existing.email,
                    geographicZone = existing.geographicZone,
                    landholdingScale = existing.landholdingScale,
                    state = existing.state,
                    district = existing.district,
                    preferredLanguage = existing.preferredLanguage
                )
            } else {
                AgronomicSeedData.defaultFarmer.copy(phoneNumber = phoneNumber)
            }
            saveFarmerProfile(fallback)
            Result.success(fallback)
        }
    }

    suspend fun register(
        fullName: String,
        phoneNumber: String,
        email: String,
        zone: String,
        scale: String,
        state: String,
        district: String,
        password: String
    ): Result<FarmerProfile> = withContext(Dispatchers.IO) {
        val currentLang = farmerDao.getFarmerOnce()?.preferredLanguage ?: "en"
        val profile = FarmerProfile(
            id = "FARMER-${System.currentTimeMillis()}",
            fullName = fullName,
            phoneNumber = phoneNumber,
            email = email,
            geographicZone = zone,
            landholdingScale = scale,
            state = state,
            district = district,
            preferredLanguage = currentLang
        )
        try {
            val response = NetworkClient.getService().register(
                RegisterRequest(
                    fullName = fullName,
                    phoneNumber = phoneNumber,
                    email = email,
                    password = password,
                    geographicZone = zone,
                    landholdingScale = scale,
                    state = state,
                    district = district,
                    preferredLanguage = currentLang
                )
            )
            if (response.isSuccessful && response.body() != null) {
                val body = response.body()!!
                if (body.token.isNotBlank()) {
                    NetworkClient.setAuthToken(body.token)
                }
                _connectionState.value = ApiConnectionState.CONNECTED
            }
        } catch (_: Exception) {
            // Offline Room registration fallback
        }
        saveFarmerProfile(profile)
        Result.success(profile)
    }

    fun getFarmerProfile(): Flow<FarmerProfile> {
        return farmerDao.getFarmerProfile().map { entity ->
            if (entity != null) {
                FarmerProfile(
                    id = entity.id,
                    fullName = entity.fullName,
                    phoneNumber = entity.phoneNumber,
                    email = entity.email,
                    geographicZone = entity.geographicZone,
                    landholdingScale = entity.landholdingScale,
                    state = entity.state,
                    district = entity.district,
                    preferredLanguage = entity.preferredLanguage
                )
            } else {
                AgronomicSeedData.defaultFarmer
            }
        }
    }

    suspend fun saveFarmerProfile(profile: FarmerProfile) = withContext(Dispatchers.IO) {
        farmerDao.insertOrUpdateFarmer(
            FarmerEntity(
                id = profile.id,
                fullName = profile.fullName,
                phoneNumber = profile.phoneNumber,
                email = profile.email,
                geographicZone = profile.geographicZone,
                landholdingScale = profile.landholdingScale,
                state = profile.state,
                district = profile.district,
                preferredLanguage = profile.preferredLanguage
            )
        )
    }

    fun getAllPlots(): Flow<List<PlotProfile>> {
        return plotDao.getAllPlots().map { list ->
            list.map {
                PlotProfile(
                    id = it.id,
                    plotName = it.plotName,
                    surveyNumber = it.surveyNumber,
                    areaHectares = it.areaHectares,
                    soilType = it.soilType,
                    irrigationSource = it.irrigationSource,
                    latitude = it.latitude,
                    longitude = it.longitude,
                    activeCropName = it.activeCropName,
                    activeVarietyName = it.activeVarietyName,
                    currentStage = it.currentStage,
                    sowingDate = it.sowingDate
                )
            }
        }
    }

    suspend fun addPlot(plot: PlotProfile) = withContext(Dispatchers.IO) {
        plotDao.insertPlot(
            PlotEntity(
                id = plot.id,
                plotName = plot.plotName,
                surveyNumber = plot.surveyNumber,
                areaHectares = plot.areaHectares,
                soilType = plot.soilType,
                irrigationSource = plot.irrigationSource,
                latitude = plot.latitude,
                longitude = plot.longitude,
                activeCropName = plot.activeCropName,
                activeVarietyName = plot.activeVarietyName,
                currentStage = plot.currentStage,
                sowingDate = plot.sowingDate
            )
        )
        try {
            NetworkClient.getService().createPlot(
                mapOf(
                    "plotName" to plot.plotName,
                    "surveyNumber" to plot.surveyNumber,
                    "areaHectares" to plot.areaHectares.toString(),
                    "soilType" to plot.soilType,
                    "irrigationSource" to plot.irrigationSource,
                    "latitude" to plot.latitude.toString(),
                    "longitude" to plot.longitude.toString()
                )
            )
        } catch (_: Exception) {
            // Keep in local Room database
        }
    }

    suspend fun updatePlot(plot: PlotProfile) = withContext(Dispatchers.IO) {
        val entity = PlotEntity(
            id = plot.id,
            plotName = plot.plotName,
            surveyNumber = plot.surveyNumber,
            areaHectares = plot.areaHectares,
            soilType = plot.soilType,
            irrigationSource = plot.irrigationSource,
            latitude = plot.latitude,
            longitude = plot.longitude,
            activeCropName = plot.activeCropName,
            activeVarietyName = plot.activeVarietyName,
            currentStage = plot.currentStage,
            sowingDate = plot.sowingDate
        )
        plotDao.insertPlot(entity)
        plotDao.updatePlot(entity)

        try {
            NetworkClient.getService().updatePlot(
                plotId = plot.id,
                request = mapOf(
                    "plotName" to plot.plotName,
                    "surveyNumber" to plot.surveyNumber,
                    "areaHectares" to plot.areaHectares.toString(),
                    "soilType" to plot.soilType,
                    "irrigationSource" to plot.irrigationSource,
                    "latitude" to plot.latitude.toString(),
                    "longitude" to plot.longitude.toString(),
                    "activeCropName" to (plot.activeCropName ?: ""),
                    "activeVarietyName" to (plot.activeVarietyName ?: ""),
                    "currentStage" to plot.currentStage
                )
            )
        } catch (_: Exception) {
            // Persisted offline in Room
        }
    }

    suspend fun deletePlot(plotId: String) = withContext(Dispatchers.IO) {
        plotDao.deletePlot(plotId)
        cultivationTaskDao.deleteTasksForPlot(plotId)
        plotHistoryDao.deleteHistoryForPlot(plotId)
        blueprintsByPlotId.remove(plotId)

        try {
            NetworkClient.getService().deletePlot(plotId)
        } catch (_: Exception) {
            // Removed locally in Room
        }
    }

    suspend fun syncPlotsFromRemote() = withContext(Dispatchers.IO) {
        try {
            val response = NetworkClient.getService().getPlots()
            if (response.isSuccessful && response.body() != null) {
                response.body()!!.plots.forEach { dto ->
                    plotDao.insertPlot(
                        PlotEntity(
                            id = dto.id,
                            plotName = dto.plotName,
                            surveyNumber = dto.surveyNumber,
                            areaHectares = dto.areaHectares,
                            soilType = dto.soilType,
                            irrigationSource = dto.irrigationSource,
                            latitude = dto.latitude,
                            longitude = dto.longitude,
                            activeCropName = dto.activeCropName,
                            activeVarietyName = dto.activeVarietyName,
                            currentStage = dto.currentStage ?: "Active Lifecycle",
                            sowingDate = dto.sowingDate
                        )
                    )
                }
            }
        } catch (_: Exception) {
            // Keep Room plots
        }
    }

    suspend fun syncCropsAndVarietiesFromRemote() = withContext(Dispatchers.IO) {
        try {
            val cropsRes = NetworkClient.getService().getCrops()
            if (cropsRes.isSuccessful && cropsRes.body() != null && cropsRes.body()!!.crops.isNotEmpty()) {
                val remoteCrops = cropsRes.body()!!.crops
                val mergedCrops = remoteCrops.map { dto ->
                    val seedCrop = AgronomicSeedData.crops.find { it.id == dto.id }
                    CropItem(
                        id = dto.id,
                        name = dto.name.ifBlank { seedCrop?.name ?: "Crop" },
                        scientificName = dto.scientificName.ifBlank { seedCrop?.scientificName ?: "" },
                        category = dto.category.ifBlank { seedCrop?.category ?: "General" },
                        defaultDurationDays = if (dto.defaultDurationDays > 0) dto.defaultDurationDays else (seedCrop?.defaultDurationDays ?: 120)
                    )
                }
                cropDao.insertCrops(
                    mergedCrops.map {
                        CropEntity(
                            id = it.id,
                            name = it.name,
                            scientificName = it.scientificName,
                            category = it.category,
                            defaultDurationDays = it.defaultDurationDays
                        )
                    }
                )
                cachedCrops = mergedCrops
            }

            val varRes = NetworkClient.getService().getVarieties(null)
            if (varRes.isSuccessful && varRes.body() != null && varRes.body()!!.varieties.isNotEmpty()) {
                val remoteVars = varRes.body()!!.varieties
                val mergedVars = remoteVars.map { dto ->
                    val seedMatch = AgronomicSeedData.varieties.find { it.id == dto.id }
                    VarietyItem(
                        id = dto.id,
                        cropId = dto.cropId,
                        cropName = dto.cropName.ifBlank { seedMatch?.cropName ?: "Crop" },
                        varietyName = dto.varietyName.ifBlank { seedMatch?.varietyName ?: "Variety" },
                        breeder = dto.breeder.ifBlank { seedMatch?.breeder ?: "ICAR / SAU Certified" },
                        durationDays = if (dto.durationDays > 0) dto.durationDays else (seedMatch?.durationDays ?: 120),
                        potentialYieldQHa = if (dto.potentialYieldQHa > 0.0) dto.potentialYieldQHa else (seedMatch?.potentialYieldQHa ?: 25.0),
                        seasonalSuitability = dto.seasonalSuitability.ifEmpty { seedMatch?.seasonalSuitability ?: listOf("Kharif (Monsoon)") },
                        recommendedZones = dto.recommendedZones.ifEmpty { seedMatch?.recommendedZones ?: listOf("Southern Dry Zone") },
                        soilAffinity = dto.soilAffinity.ifEmpty { seedMatch?.soilAffinity ?: listOf("Red Loamy") },
                        waterRequirementLevel = dto.waterRequirement.ifBlank { seedMatch?.waterRequirementLevel ?: "MEDIUM" },
                        resistanceProfile = dto.resistanceProfile.ifBlank { seedMatch?.resistanceProfile ?: "" },
                        seedRateKgHa = seedMatch?.seedRateKgHa ?: "Recommended Package Rate",
                        spacingCm = seedMatch?.spacingCm ?: "Standard Row Spacing",
                        commercialViabilityScore = if (dto.commercialViabilityScore > 0) dto.commercialViabilityScore else (seedMatch?.commercialViabilityScore ?: 90)
                    )
                }
                varietyDao.insertVarieties(
                    mergedVars.map {
                        VarietyEntity(
                            id = it.id,
                            cropId = it.cropId,
                            cropName = it.cropName,
                            varietyName = it.varietyName,
                            breeder = it.breeder,
                            durationDays = it.durationDays,
                            potentialYieldQHa = it.potentialYieldQHa,
                            seasonalSuitability = it.seasonalSuitability.joinToString("|"),
                            recommendedZones = it.recommendedZones.joinToString("|"),
                            soilAffinity = it.soilAffinity.joinToString("|"),
                            waterRequirement = it.waterRequirementLevel,
                            resistanceProfile = it.resistanceProfile,
                            commercialViabilityScore = it.commercialViabilityScore
                        )
                    }
                )
                cachedVarieties = mergedVars
            }
        } catch (_: Exception) {
            // Keep local Room crops & varieties
        }
    }

    suspend fun syncMarketAnalysisFromRemote(cropId: String?, season: String?) = withContext(Dispatchers.IO) {
        try {
            val seasonalParam = if (season == null || season == "All") null else season
            val res = NetworkClient.getService().getMarketAnalysis(cropId, seasonalParam)
            if (res.isSuccessful && res.body() != null && res.body()!!.observations.isNotEmpty()) {
                val obs = res.body()!!.observations
                marketTrendDao.insertTrends(
                    obs.map {
                        MarketTrendEntity(
                            id = it.id,
                            cropId = it.cropId,
                            varietyName = it.varietyName,
                            marketMandi = it.marketMandi,
                            modalPriceQuintal = it.modalPriceQuintal,
                            minPriceQuintal = it.minPriceQuintal,
                            maxPriceQuintal = it.maxPriceQuintal,
                            arrivalVolumeMT = it.arrivalVolumeMT,
                            demandIndex = it.demandIndex,
                            monthYear = it.monthYear,
                            isSampleData = it.isSampleData
                        )
                    }
                )
            }
        } catch (_: Exception) {
            // Keep local Room market observations
        }
    }

    fun getCrops(): List<CropItem> = cachedCrops

    fun getVarieties(): List<VarietyItem> = cachedVarieties

    fun getMarketObservations(cropId: String?, season: String?): List<MarketPriceRecord> {
        return cachedMarketRecords.filter { record ->
            val matchesCrop = cropId == null || record.cropId == cropId
            val matchesSeason = season == null || season == "All" ||
                record.seasonalCycle.contains(season.substringBefore(" "), ignoreCase = true)
            matchesCrop && matchesSeason
        }
    }

    fun evaluateSuitability(
        zone: String,
        season: String,
        landholding: String,
        soilType: String,
        waterAvailability: String = "MEDIUM",
        irrigationSource: String = "Borewell / Drip"
    ): List<SuitabilityResult> {
        return AgronomicSeedData.evaluateVarietiesWithIntercropProof(
            varietiesToEval = cachedVarieties.ifEmpty { AgronomicSeedData.varieties },
            zone = zone,
            season = season,
            landholding = landholding,
            soilType = soilType,
            waterAvailability = waterAvailability,
            irrigationSource = irrigationSource
        )
    }

    suspend fun evaluateSuitabilityRemote(
        zone: String,
        season: String,
        landholding: String,
        soilType: String,
        waterAvailability: String = "MEDIUM",
        irrigationSource: String = "Borewell / Drip"
    ): List<SuitabilityResult> = withContext(Dispatchers.IO) {
        val localFallback = evaluateSuitability(
            zone = zone,
            season = season,
            landholding = landholding,
            soilType = soilType,
            waterAvailability = waterAvailability,
            irrigationSource = irrigationSource
        )
        try {
            val response = NetworkClient.getService().evaluateSuitability(
                SuitabilityRequest(
                    geographicZone = zone,
                    seasonalCycle = season,
                    landholdingScale = landholding,
                    soilType = soilType,
                    waterAvailability = waterAvailability,
                    irrigationSource = irrigationSource
                )
            )
            if (response.isSuccessful && response.body() != null && response.body()!!.recommendations.isNotEmpty()) {
                _connectionState.value = ApiConnectionState.CONNECTED
                response.body()!!.recommendations.map { rec ->
                    val matchedVariety = cachedVarieties.find { it.id == rec.varietyId }
                        ?: AgronomicSeedData.varieties.find { it.id == rec.varietyId }
                        ?: AgronomicSeedData.varieties.first()
                    SuitabilityResult(
                        variety = matchedVariety,
                        suitabilityPercentage = rec.suitabilityScore,
                        zoneScore = rec.landSoilScore,
                        seasonScore = rec.weatherScore,
                        soilScore = rec.waterScore,
                        marketDemandScore = rec.marketScore,
                        suitabilityTier = rec.suitabilityTier,
                        cropCategory = rec.cropCategory,
                        landSoilScore = rec.landSoilScore,
                        waterScore = rec.waterScore,
                        weatherScore = rec.weatherScore,
                        marketScore = rec.marketScore,
                        matchingFactors = rec.matchingFactors,
                        limitingFactors = rec.limitingFactors,
                        intercropSystemName = rec.intercropSystemName,
                        companionCropsList = rec.companionCropsList,
                        landEquivalentRatio = rec.landEquivalentRatio,
                        waterRequirementMm = rec.waterRequirementMm,
                        recommendedIrrigationMethod = rec.recommendedIrrigationMethod,
                        weatherWindowProof = rec.weatherWindowProof,
                        soloCostPerHa = rec.soloCostPerHa,
                        soloGrossPerHa = rec.soloGrossPerHa,
                        soloNetIncomePerHa = rec.soloNetIncomePerHa,
                        intercropNetBonusPerHa = rec.intercropNetBonusPerHa,
                        totalSystemNetIncomePerHa = rec.totalSystemNetIncomePerHa,
                        revenueUpliftPercent = rec.revenueUpliftPercent,
                        scientificProofCitation = rec.scientificProofCitation
                    )
                }
            } else {
                localFallback
            }
        } catch (_: Exception) {
            localFallback
        }
    }

    fun getActiveBlueprint(plotId: String): CultivationBlueprint {
        return blueprintsByPlotId[plotId] ?: run {
            val variety = if (plotId == "plot-002") {
                cachedVarieties.find { it.id == "var-mohitnagar" } ?: cachedVarieties.first()
            } else {
                cachedVarieties.find { it.id == "var-mtu1010" } ?: cachedVarieties.first()
            }
            val bp = AgronomicSeedData.generateBlueprintForVariety(plotId, variety, "2025-02-01")
            blueprintsByPlotId[plotId] = bp
            bp
        }
    }

    suspend fun generateAndSaveBlueprint(
        plotId: String,
        varietyId: String,
        sowingDate: String
    ): CultivationBlueprint = withContext(Dispatchers.IO) {
        val variety = cachedVarieties.find { it.id == varietyId }
            ?: AgronomicSeedData.varieties.find { it.id == varietyId }
            ?: AgronomicSeedData.varieties.first()
        val bp = AgronomicSeedData.generateBlueprintForVariety(plotId, variety, sowingDate)
        blueprintsByPlotId[plotId] = bp

        cultivationTaskDao.deleteTasksForPlot(plotId)
        cultivationTaskDao.insertTasks(
            bp.stages.map { st ->
                CultivationTaskEntity(
                    id = "${bp.id}-stage-${st.stageOrder}",
                    blueprintId = bp.id,
                    plotId = plotId,
                    stageOrder = st.stageOrder,
                    stageName = st.stageName,
                    category = st.category,
                    taskTitle = st.taskTitle,
                    description = st.description,
                    das = st.das,
                    scheduledDate = st.scheduledDate,
                    status = st.status,
                    cultivatorNotes = st.cultivatorNotes
                )
            }
        )

        val existingPlot = plotDao.getPlotById(plotId)
        if (existingPlot != null) {
            plotDao.updatePlot(
                existingPlot.copy(
                    activeCropName = variety.cropName,
                    activeVarietyName = variety.varietyName,
                    currentStage = bp.currentStage,
                    sowingDate = sowingDate
                )
            )
        }

        try {
            NetworkClient.getService().generateBlueprint(
                GenerateBlueprintRequest(plotId = plotId, varietyId = varietyId, sowingDate = sowingDate)
            )
        } catch (_: Exception) {
            // Saved locally in Room
        }

        bp
    }

    suspend fun fetchBlueprintFromRemote(plotId: String): CultivationBlueprint = withContext(Dispatchers.IO) {
        val localBp = getActiveBlueprint(plotId)
        try {
            val response = NetworkClient.getService().getBlueprint(plotId)
            if (response.isSuccessful && response.body()?.blueprint != null) {
                val dto = response.body()!!.blueprint!!
                val stages = dto.tasks.map { t ->
                    CultivationStageTask(
                        stageOrder = t.stageOrder,
                        stageName = t.stageName,
                        startDas = t.das,
                        endDas = t.das + 14,
                        scheduledDateRange = t.scheduledDate,
                        status = t.status,
                        primaryObjective = t.taskTitle,
                        agronomicTasks = listOf(t.description),
                        irrigationTarget = "Maintain optimal root-zone moisture",
                        executionNotes = t.cultivatorNotes,
                        category = t.category,
                        taskTitle = t.taskTitle,
                        description = t.description,
                        das = t.das,
                        scheduledDate = t.scheduledDate,
                        cultivatorNotes = t.cultivatorNotes
                    )
                }
                if (stages.isNotEmpty()) {
                    val completedCount = stages.count { it.status.equals("Completed", ignoreCase = true) }
                    val progress = (completedCount.toFloat() / stages.size.toFloat()).coerceIn(0.1f, 1.0f)
                    val synced = CultivationBlueprint(
                        id = dto.id.ifBlank { localBp.id },
                        plotId = plotId,
                        varietyId = dto.varietyId.ifBlank { localBp.varietyId },
                        cropName = dto.cropName.ifBlank { localBp.cropName },
                        varietyName = dto.varietyName.ifBlank { localBp.varietyName },
                        sowingDate = dto.sowingDate.ifBlank { localBp.sowingDate },
                        estimatedHarvestDate = dto.estimatedHarvestDate.ifBlank { localBp.estimatedHarvestDate },
                        totalDurationDays = if (dto.totalDurationDays > 0) dto.totalDurationDays else localBp.totalDurationDays,
                        currentStage = dto.currentStage.ifBlank { localBp.currentStage },
                        progressPercentage = progress,
                        overallStatus = dto.overallStatus.ifBlank { "Active Lifecycle" },
                        stages = stages
                    )
                    blueprintsByPlotId[plotId] = synced
                    return@withContext synced
                }
            }
        } catch (_: Exception) {
            // Return local Room/cached blueprint
        }
        localBp
    }

    suspend fun updateTaskStatus(
        plotId: String,
        stageOrder: Int,
        newStatus: String,
        notes: String
    ) = withContext(Dispatchers.IO) {
        val current = getActiveBlueprint(plotId)
        val updatedStages = current.stages.map { stage ->
            if (stage.stageOrder == stageOrder) {
                stage.copy(
                    status = newStatus,
                    executionNotes = notes,
                    cultivatorNotes = notes
                )
            } else {
                stage
            }
        }
        val completedCount = updatedStages.count { it.status.equals("Completed", ignoreCase = true) }
        val progress = (completedCount.toFloat() / updatedStages.size.coerceAtLeast(1)).coerceIn(0.05f, 1.0f)
        val activeStageName = updatedStages.firstOrNull { !it.status.equals("Completed", ignoreCase = true) }?.stageName
            ?: "Harvest & Post-Harvest Completed"

        val updatedBp = current.copy(
            currentStage = activeStageName,
            progressPercentage = progress,
            stages = updatedStages
        )
        blueprintsByPlotId[plotId] = updatedBp

        cultivationTaskDao.updateTaskStatus("${current.id}-stage-$stageOrder", newStatus, notes)

        try {
            NetworkClient.getService().updateTaskStatus(
                UpdateTaskStatusRequest(
                    plotId = plotId,
                    stageOrder = stageOrder,
                    status = newStatus,
                    cultivatorNotes = notes
                )
            )
        } catch (_: Exception) {
            // Updated locally in Room
        }
    }

    fun getNutrientSchedule(varietyId: String): List<NutrientScheduleItem> {
        val exact = cachedNutrientItems.filter { it.varietyId == varietyId }
        return if (exact.isNotEmpty()) {
            exact
        } else {
            cachedNutrientItems.filter { it.varietyId == "var-mtu1010" }
        }
    }

    suspend fun syncNutrientScheduleFromRemote(varietyId: String, type: String?) = withContext(Dispatchers.IO) {
        try {
            val res = NetworkClient.getService().getNutrientSchedule(varietyId, type)
            if (res.isSuccessful && res.body() != null && res.body()!!.schedule.isNotEmpty()) {
                val items = res.body()!!.schedule
                nutrientDao.insertSchedules(
                    items.map {
                        NutrientEntity(
                            id = it.id,
                            varietyId = it.varietyId,
                            growthStage = it.growthStage,
                            das = it.das,
                            nutrientType = it.nutrientType,
                            fertilizerName = it.fertilizerName,
                            macronutrientSplit = it.macronutrientSplit,
                            dosage = it.dosage,
                            timing = it.timing,
                            method = it.method,
                            instructions = it.instructions
                        )
                    }
                )
            }
        } catch (_: Exception) {
            // Keep local schedule
        }
    }

    fun getPathologyCatalog(cropId: String?): List<PathologyRecord> {
        return if (cropId == null) {
            cachedPathologyItems
        } else {
            cachedPathologyItems.filter { it.cropId == cropId }
                .ifEmpty { cachedPathologyItems }
        }
    }

    suspend fun syncPathologyCatalogFromRemote(cropId: String?) = withContext(Dispatchers.IO) {
        try {
            val res = NetworkClient.getService().getPathologyCatalog(cropId)
            if (res.isSuccessful && res.body() != null && res.body()!!.catalog.isNotEmpty()) {
                val items = res.body()!!.catalog
                pathologyDao.insertPathology(
                    items.map {
                        PathologyEntity(
                            id = it.id,
                            cropId = it.cropId,
                            pestOrDiseaseName = it.pestOrDiseaseName,
                            pathogenCategory = it.pathogenCategory,
                            visualSymptoms = it.visualSymptoms,
                            criticalStages = it.criticalStages,
                            preventativeSpray = it.preventativeSpray,
                            chemicalTreatment = it.chemicalTreatment,
                            organicTreatment = it.organicTreatment,
                            safetyPrecautions = it.safetyPrecautions
                        )
                    }
                )
            }
        } catch (_: Exception) {
            // Keep local catalog
        }
    }

    suspend fun diagnoseSymptomsRemote(
        cropId: String,
        observedSymptoms: String,
        growthStage: String?
    ): PathologyRecord? = withContext(Dispatchers.IO) {
        try {
            val res = NetworkClient.getService().diagnoseSymptoms(
                DiagnoseSymptomsRequest(
                    cropId = cropId,
                    observedSymptoms = observedSymptoms,
                    growthStage = growthStage
                )
            )
            val dto = res.body()?.primaryMatch ?: res.body()?.matchedRecord
            if (res.isSuccessful && dto != null) {
                return@withContext PathologyRecord(
                    id = dto.id,
                    cropId = dto.cropId,
                    pestOrDiseaseName = dto.pestOrDiseaseName,
                    pathogenCategory = dto.pathogenCategory,
                    visualSymptoms = dto.visualSymptoms,
                    criticalStages = dto.criticalStages,
                    preventativeSpray = dto.preventativeSpray,
                    chemicalTreatment = dto.chemicalTreatment,
                    organicTreatment = dto.organicTreatment,
                    safetyPrecautions = dto.safetyPrecautions
                )
            }
        } catch (_: Exception) {
            // Offline diagnostic fallback
        }
        val pool = getPathologyCatalog(cropId)
        val q = observedSymptoms.trim().lowercase()
        if (q.isBlank()) return@withContext pool.firstOrNull()
        pool.maxByOrNull { record ->
            val haystack = "${record.pestOrDiseaseName} ${record.visualSymptoms} ${record.criticalStages}".lowercase()
            q.split(" ", ",", ";").count { token -> token.length >= 3 && haystack.contains(token) }
        } ?: pool.firstOrNull()
    }

    fun getNotifications(): Flow<List<AdvisoryNotification>> {
        return notificationDao.getAllNotifications().map { list ->
            list.map {
                AdvisoryNotification(
                    id = it.id,
                    title = it.title,
                    message = it.message,
                    category = it.category,
                    severity = if (it.category.contains("Pathology", ignoreCase = true)) "High" else "Normal",
                    createdAt = it.createdAt,
                    isRead = it.isRead,
                    actionRoute = it.actionRoute
                )
            }
        }
    }

    suspend fun syncNotificationsFromRemote() = withContext(Dispatchers.IO) {
        try {
            val res = NetworkClient.getService().getNotifications()
            if (res.isSuccessful && res.body() != null && res.body()!!.notifications.isNotEmpty()) {
                notificationDao.insertNotifications(
                    res.body()!!.notifications.map {
                        NotificationEntity(
                            id = it.id,
                            title = it.title,
                            message = it.message,
                            category = it.category,
                            isRead = it.isRead,
                            actionRoute = it.actionRoute,
                            createdAt = it.createdAt
                        )
                    }
                )
            }
        } catch (_: Exception) {
            // Keep local notifications
        }
    }

    suspend fun markNotificationAsRead(notificationId: String) = withContext(Dispatchers.IO) {
        notificationDao.markAsRead(notificationId)
    }

    fun getPlotHistory(plotId: String): Flow<List<PlotHistoryItem>> {
        return plotHistoryDao.getHistoryForPlot(plotId).map { list ->
            list.map {
                PlotHistoryItem(
                    id = it.id,
                    plotId = it.plotId,
                    pastCropName = it.pastCropName,
                    varietyName = it.varietyName,
                    season = it.season,
                    year = it.year,
                    yieldRealizedQHa = it.yieldRealizedQHa,
                    remarks = it.remarks
                )
            }
        }
    }

    suspend fun addPlotHistory(item: PlotHistoryItem) = withContext(Dispatchers.IO) {
        plotHistoryDao.insertHistory(
            PlotCultivationHistoryEntity(
                id = item.id,
                plotId = item.plotId,
                pastCropName = item.pastCropName,
                varietyName = item.varietyName,
                season = item.season,
                year = item.year,
                yieldRealizedQHa = item.yieldRealizedQHa,
                remarks = item.remarks
            )
        )
    }

    fun getBharatVistaarInfo(): BharatVistaarInfo {
        return BharatVistaarInfo(
            currentPhase = "Phase-I (Deterministic Agronomic Engine + Multi-Tier Intercropping Proof)",
            activePhaseStatus = "ACTIVE — 20 Crops & Multi-Tier Plantation/Row Intercrop Models Live",
            phaseTwoTitle = "Phase-II: Sovereign Bharat-VISTAAR AI Integration",
            plannedCapabilities = listOf(
                "Voice-first Kannada, Hindi & English dialect field advisory over Agri-Stack.",
                "Real-time satellite NDVI canopy stress & Malnad monsoon Phytophthora/Pythium forecasting.",
                "Automated APMC e-NAM mandi price arbitrage & FPO collective lot aggregation.",
                "RAG-backed ICAR / CPCRI / IISR / UAS Bengaluru multi-tier package synthesis."
            ),
            operationalNotice = "Phase-I operates on deterministic ICAR, UAS Bengaluru, CPCRI & IISR agronomic rules with full offline Room persistence. Phase-II sovereign AI adapter endpoints are staged for public digital infrastructure onboarding."
        )
    }
}
