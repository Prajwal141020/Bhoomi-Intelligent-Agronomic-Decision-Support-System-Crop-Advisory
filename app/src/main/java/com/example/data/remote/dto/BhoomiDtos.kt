package com.example.data.remote.dto

data class HealthResponse(
    val status: String = "OK",
    val api: String = "UP",
    val database: String = "CONNECTED",
    val activePhase: String = "Phase-I"
)

data class RegisterRequest(
    val fullName: String,
    val phoneNumber: String,
    val email: String,
    val password: String,
    val geographicZone: String,
    val landholdingScale: String,
    val state: String,
    val district: String,
    val preferredLanguage: String = "en"
)

data class LoginRequest(
    val phoneNumber: String,
    val password: String
)

data class UserDto(
    val id: String = "",
    val fullName: String = "",
    val phoneNumber: String = "",
    val email: String = "",
    val geographicZone: String = "",
    val landholdingScale: String = "",
    val state: String = "",
    val district: String = "",
    val preferredLanguage: String = "en"
)

data class AuthResponse(
    val status: String = "SUCCESS",
    val token: String = "",
    val cultivator: UserDto? = null,
    val user: UserDto? = null,
    val message: String? = null
)

data class PlotDto(
    val id: String = "",
    val plotName: String = "",
    val surveyNumber: String = "",
    val areaHectares: Double = 1.0,
    val soilType: String = "Red Sandy Loam",
    val irrigationSource: String = "Borewell / Drip",
    val latitude: Double = 12.5218,
    val longitude: Double = 76.8951,
    val activeCropName: String? = null,
    val activeVarietyName: String? = null,
    val currentStage: String? = null,
    val sowingDate: String? = null
)

data class PlotsResponse(
    val status: String = "SUCCESS",
    val count: Int = 0,
    val plots: List<PlotDto> = emptyList()
)

data class CropDto(
    val id: String = "",
    val name: String = "",
    val scientificName: String = "",
    val category: String = "",
    val defaultDurationDays: Int = 120
)

data class CropsResponse(
    val status: String = "SUCCESS",
    val count: Int = 0,
    val crops: List<CropDto> = emptyList()
)

data class VarietyDto(
    val id: String = "",
    val cropId: String = "",
    val cropName: String = "",
    val varietyName: String = "",
    val breeder: String = "",
    val durationDays: Int = 120,
    val potentialYieldQHa: Double = 40.0,
    val seasonalSuitability: List<String> = emptyList(),
    val recommendedZones: List<String> = emptyList(),
    val soilAffinity: List<String> = emptyList(),
    val waterRequirement: String = "Medium",
    val resistanceProfile: String = "",
    val commercialViabilityScore: Int = 85,
    val intercropSystemName: String = "Multi-Crop Companion System",
    val companionCropsList: List<String> = emptyList(),
    val landEquivalentRatio: Double = 1.35,
    val waterRequirementMm: Int = 650,
    val recommendedIrrigationMethod: String = "Drip / Furrow Irrigation",
    val weatherWindowProof: String = "",
    val soloCostPerHa: Int = 55000,
    val soloGrossPerHa: Int = 145000,
    val soloNetIncomePerHa: Int = 90000,
    val intercropNetBonusPerHa: Int = 42000,
    val totalSystemNetIncomePerHa: Int = 132000,
    val revenueUpliftPercent: Double = 46.7,
    val scientificProofCitation: String = ""
)

data class VarietiesResponse(
    val status: String = "SUCCESS",
    val count: Int = 0,
    val varieties: List<VarietyDto> = emptyList()
)

data class MarketObservationDto(
    val id: String = "",
    val cropId: String = "",
    val varietyName: String = "",
    val marketMandi: String = "",
    val modalPriceQuintal: Double = 0.0,
    val minPriceQuintal: Double = 0.0,
    val maxPriceQuintal: Double = 0.0,
    val arrivalVolumeMT: Double = 0.0,
    val demandIndex: Double = 80.0,
    val seasonalCycle: String = "Kharif",
    val monthYear: String = "",
    val isSampleData: Boolean = true
)

data class MarketAnalysisResponse(
    val status: String = "SUCCESS",
    val count: Int = 0,
    val observations: List<MarketObservationDto> = emptyList()
)

data class SuitabilityRequest(
    val geographicZone: String,
    val seasonalCycle: String,
    val landholdingScale: String,
    val soilType: String,
    val waterAvailability: String = "MEDIUM",
    val irrigationSource: String = "Borewell / Drip"
)

data class SuitabilityRecommendationDto(
    val varietyId: String = "",
    val cropId: String = "",
    val cropName: String = "",
    val cropCategory: String = "All",
    val varietyName: String = "",
    val breeder: String = "",
    val durationDays: Int = 120,
    val potentialYieldQHa: Double = 40.0,
    val suitabilityScore: Int = 85,
    val landSoilScore: Int = 22,
    val waterScore: Int = 21,
    val weatherScore: Int = 21,
    val marketScore: Int = 21,
    val suitabilityTier: String = "Highly Suitable",
    val matchingFactors: List<String> = emptyList(),
    val limitingFactors: List<String> = emptyList(),
    val intercropSystemName: String = "Multi-Crop Companion System",
    val companionCropsList: List<String> = emptyList(),
    val landEquivalentRatio: Double = 1.35,
    val waterRequirementMm: Int = 650,
    val recommendedIrrigationMethod: String = "Drip / Furrow Irrigation",
    val weatherWindowProof: String = "",
    val soloCostPerHa: Int = 55000,
    val soloGrossPerHa: Int = 145000,
    val soloNetIncomePerHa: Int = 90000,
    val intercropNetBonusPerHa: Int = 42000,
    val totalSystemNetIncomePerHa: Int = 132000,
    val revenueUpliftPercent: Double = 46.7,
    val scientificProofCitation: String = ""
)

data class SuitabilityResponse(
    val status: String = "SUCCESS",
    val recommendations: List<SuitabilityRecommendationDto> = emptyList()
)

data class GenerateBlueprintRequest(
    val plotId: String,
    val varietyId: String,
    val sowingDate: String
)

data class CultivationTaskDto(
    val id: String = "",
    val stageOrder: Int = 1,
    val stageName: String = "",
    val category: String = "",
    val taskTitle: String = "",
    val description: String = "",
    val das: Int = 0,
    val scheduledDate: String = "",
    val status: String = "Upcoming",
    val cultivatorNotes: String = ""
)

data class BlueprintDto(
    val id: String = "",
    val plotId: String = "",
    val varietyId: String = "",
    val cropName: String = "",
    val varietyName: String = "",
    val sowingDate: String = "",
    val estimatedHarvestDate: String = "",
    val totalDurationDays: Int = 120,
    val overallStatus: String = "Active Lifecycle",
    val currentStage: String = "",
    val tasks: List<CultivationTaskDto> = emptyList()
)

data class BlueprintResponse(
    val status: String = "SUCCESS",
    val blueprint: BlueprintDto? = null
)

data class UpdateTaskStatusRequest(
    val plotId: String,
    val stageOrder: Int,
    val status: String,
    val cultivatorNotes: String = ""
)

data class UpdateTaskStatusResponse(
    val status: String = "SUCCESS",
    val message: String = ""
)

data class NutrientScheduleItemDto(
    val id: String = "",
    val varietyId: String = "",
    val growthStage: String = "",
    val das: Int = 0,
    val nutrientType: String = "Chemical",
    val fertilizerName: String = "",
    val macronutrientSplit: String = "",
    val dosage: String = "",
    val timing: String = "",
    val method: String = "",
    val instructions: String = ""
)

data class NutrientScheduleResponse(
    val status: String = "SUCCESS",
    val count: Int = 0,
    val schedule: List<NutrientScheduleItemDto> = emptyList()
)

data class PathologyItemDto(
    val id: String = "",
    val cropId: String = "",
    val pestOrDiseaseName: String = "",
    val pathogenCategory: String = "",
    val visualSymptoms: String = "",
    val criticalStages: String = "",
    val preventativeSpray: String = "",
    val chemicalTreatment: String = "",
    val organicTreatment: String = "",
    val safetyPrecautions: String = ""
)

data class PathologyCatalogResponse(
    val status: String = "SUCCESS",
    val count: Int = 0,
    val catalog: List<PathologyItemDto> = emptyList()
)

data class DiagnoseSymptomsRequest(
    val cropId: String,
    val observedSymptoms: String,
    val growthStage: String? = null
)

data class PathologyDiagnosisResponse(
    val status: String = "SUCCESS",
    val confidenceLevel: String = "High",
    val primaryMatch: PathologyItemDto? = null,
    val matchedRecord: PathologyItemDto? = null
)

data class NotificationDto(
    val id: String = "",
    val title: String = "",
    val message: String = "",
    val category: String = "",
    val isRead: Boolean = false,
    val actionRoute: String = "dashboard",
    val createdAt: String = ""
)

data class NotificationsResponse(
    val status: String = "SUCCESS",
    val count: Int = 0,
    val notifications: List<NotificationDto> = emptyList()
)

data class BharatVistaarQueryRequest(
    val queryText: String,
    val languageCode: String = "en",
    val plotId: String? = null
)
