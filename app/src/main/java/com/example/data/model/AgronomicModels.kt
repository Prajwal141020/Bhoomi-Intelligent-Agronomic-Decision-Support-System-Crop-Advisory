package com.example.data.model

enum class GeographicZone(val displayName: String, val annualRainfallMm: String) {
    SOUTHERN_DRY("Southern Dry Zone", "670 - 890 mm"),
    EASTERN_DRY("Eastern Dry Zone", "680 - 880 mm"),
    CENTRAL_DRY("Central Dry Zone", "455 - 715 mm"),
    NORTHERN_TRANSITION("Northern Transition Zone", "620 - 1300 mm"),
    COASTAL_HIGH_RAINFALL("Coastal & Malnad Zone", "2500 - 3800 mm");

    companion object {
        val MALNAD_HILLY: GeographicZone
            get() = COASTAL_HIGH_RAINFALL
    }
}

enum class SeasonalCycle(val displayName: String, val months: String) {
    KHARIF("Kharif (Monsoon)", "June – October"),
    RABI("Rabi (Winter)", "October – March"),
    ZAID("Zaid (Summer)", "March – June"),
    PERENNIAL("Perennial (Year-Round)", "12-Month Multi-Tier Canopy")
}

enum class LandholdingScale(val displayName: String, val hectareRange: String) {
    MARGINAL("Marginal (< 1.0 ha)", "0.1 - 1.0 ha"),
    SMALL("Small (1.0 – 2.0 ha)", "1.0 - 2.0 ha"),
    SEMI_MEDIUM("Semi-Medium (2.0 – 4.0 ha)", "2.0 - 4.0 ha"),
    MEDIUM("Medium (4.0 – 10.0 ha)", "4.0 - 10.0 ha")
}

enum class SoilType(val displayName: String, val pHRange: String) {
    RED_SANDY_LOAM("Red Sandy Loam", "pH 6.0 - 7.2"),
    BLACK_COTTON("Black Cotton (Vertisol)", "pH 7.2 - 8.4"),
    ALLUVIAL_CLAY("Alluvial Clay Loam", "pH 6.5 - 7.5"),
    LATERITIC("Lateritic Acidic Soil", "pH 5.2 - 6.3")
}

data class FarmerProfile(
    val id: String = "FARMER-KA-2025",
    val fullName: String = "Ramesh Gowda",
    val phoneNumber: String = "+91 98450 67890",
    val email: String = "ramesh.gowda@bhoomi.ag",
    val geographicZone: String = GeographicZone.SOUTHERN_DRY.displayName,
    val landholdingScale: String = LandholdingScale.SMALL.displayName,
    val state: String = "Karnataka",
    val district: String = "Mandya",
    val preferredLanguage: String = "en"
)

data class PlotProfile(
    val id: String,
    val plotName: String,
    val surveyNumber: String,
    val areaHectares: Double,
    val soilType: String,
    val irrigationSource: String,
    val latitude: Double,
    val longitude: Double,
    val activeCropName: String? = null,
    val activeVarietyName: String? = null,
    val currentStage: String = "Awaiting Crop Selection",
    val sowingDate: String? = null
)

data class PlotHistoryItem(
    val id: String,
    val plotId: String,
    val pastCropName: String,
    val varietyName: String = "",
    val season: String,
    val year: Int,
    val yieldRealizedQHa: Double,
    val remarks: String
)

data class CropItem(
    val id: String,
    val name: String,
    val scientificName: String,
    val category: String,
    val supportedSeasons: List<String> = emptyList(),
    val primaryZones: List<String> = emptyList(),
    val waterRequirementMm: String = "",
    val baseDurationDays: Int = 120,
    val description: String = "",
    val defaultDurationDays: Int = baseDurationDays
) {
    val cropName: String
        get() = name
}

data class VarietyItem(
    val id: String,
    val cropId: String,
    val cropName: String,
    val varietyName: String,
    val breeder: String,
    val durationDays: Int,
    val potentialYieldQHa: Double,
    val waterRequirementLevel: String,
    val grainOrProduceQuality: String = "",
    val resistanceProfile: String,
    val suitableZones: List<String> = emptyList(),
    val suitableSeasons: List<String> = emptyList(),
    val suitableLandholdings: List<String> = emptyList(),
    val soilAffinity: List<String> = emptyList(),
    val seedRateKgHa: String = "",
    val spacingCm: String = "",
    val commercialViabilityScore: Int = 88,
    val seasonalSuitability: List<String> = suitableSeasons,
    val recommendedZones: List<String> = suitableZones
) {
    val waterRequirement: String
        get() = waterRequirementLevel
    val potentialYieldQuintalsPerHa: Double
        get() = potentialYieldQHa
    val description: String
        get() = buildString {
            if (grainOrProduceQuality.isNotBlank()) append("$grainOrProduceQuality • ")
            append("Resistance: $resistanceProfile")
            if (seedRateKgHa.isNotBlank()) append(" • Seed/Planting: $seedRateKgHa")
            if (spacingCm.isNotBlank()) append(" • Spacing: $spacingCm")
        }
}

data class MarketPriceRecord(
    val id: String,
    val cropId: String,
    val cropName: String,
    val varietyName: String,
    val marketMandi: String,
    val state: String,
    val seasonalCycle: String,
    val month: String,
    val year: Int,
    val minPriceQuintal: Double,
    val maxPriceQuintal: Double,
    val modalPriceQuintal: Double,
    val arrivalVolumeMT: Double,
    val demandIndex: Int,
    val isSampleData: Boolean = true
) {
    val mandiName: String
        get() = marketMandi
    val apmcMarketName: String
        get() = marketMandi
    val monthLabel: String
        get() = "$month $year"
    val monthYear: String
        get() = "$month $year"
    val season: String
        get() = seasonalCycle
    val minPriceInrQuintal: Int
        get() = minPriceQuintal.toInt()
    val maxPriceInrQuintal: Int
        get() = maxPriceQuintal.toInt()
    val modalPriceInrQuintal: Int
        get() = modalPriceQuintal.toInt()
    val minPricePerQuintal: Double
        get() = minPriceQuintal
    val maxPricePerQuintal: Double
        get() = maxPriceQuintal
    val modalPricePerQuintal: Double
        get() = modalPriceQuintal
    val arrivalTonnes: Int
        get() = arrivalVolumeMT.toInt()
    val arrivalQuintals: Int
        get() = (arrivalVolumeMT * 10).toInt()
    val volatilityIndex: Double
        get() = if (modalPriceQuintal > 0) {
            ((maxPriceQuintal - minPriceQuintal) / modalPriceQuintal).coerceIn(0.05, 0.45)
        } else 0.12
    val demandTrend: String
        get() = when {
            demandIndex >= 85 -> "High"
            demandIndex >= 70 -> "Moderate"
            else -> "Stable"
        }
}

data class SuitabilityResult(
    val variety: VarietyItem,
    val suitabilityPercentage: Int,
    val zoneScore: Int,
    val seasonScore: Int,
    val soilScore: Int,
    val marketDemandScore: Int,
    val suitabilityTier: String,
    val cropCategory: String = "All",
    val landSoilScore: Int = zoneScore,
    val waterScore: Int = soilScore,
    val weatherScore: Int = seasonScore,
    val marketScore: Int = marketDemandScore,
    val matchingFactors: List<String>,
    val limitingFactors: List<String>,
    val intercropSystemName: String = "Multi-Crop Companion System",
    val companionCropsList: List<String> = emptyList(),
    val landEquivalentRatio: Double = 1.35,
    val waterRequirementMm: Int = 650,
    val recommendedIrrigationMethod: String = "Drip / Furrow Irrigation",
    val weatherWindowProof: String = "Optimal temperature 20–32°C & RH 60–80%",
    val soloCostPerHa: Int = 55000,
    val soloGrossPerHa: Int = 145000,
    val soloNetIncomePerHa: Int = 90000,
    val intercropNetBonusPerHa: Int = 42000,
    val totalSystemNetIncomePerHa: Int = 132000,
    val revenueUpliftPercent: Double = 46.7,
    val scientificProofCitation: String = "ICAR / UAS Bengaluru & CPCRI Kasaragod Multi-Tier Cropping Trials"
) {
    val scientificProofSummary: String
        get() = scientificProofCitation
}

typealias CultivationTaskStage = CultivationStageTask

data class CultivationStageTask(
    val stageOrder: Int,
    val stageName: String,
    val startDas: Int = 0,
    val endDas: Int = 15,
    val scheduledDateRange: String = "Day $startDas - Day $endDas",
    val status: String = "Upcoming",
    val primaryObjective: String = "",
    val agronomicTasks: List<String> = emptyList(),
    val irrigationTarget: String = "",
    val executionNotes: String = "",
    val category: String = "Agronomic Care & Intercrop Execution",
    val taskTitle: String = primaryObjective.ifBlank { stageName },
    val description: String = if (agronomicTasks.isNotEmpty()) agronomicTasks.joinToString(" • ") else primaryObjective,
    val das: Int = startDas,
    val scheduledDate: String = scheduledDateRange,
    val cultivatorNotes: String = executionNotes
) {
    val stageTitle: String
        get() = stageName
    val dayRange: String
        get() = scheduledDateRange
    val actionRequired: String
        get() = if (agronomicTasks.isNotEmpty()) agronomicTasks.joinToString(". ") else primaryObjective
    val recommendedInputs: String
        get() = primaryObjective.ifBlank { description }
    val farmerNotes: String
        get() = executionNotes
}

data class CultivationBlueprint(
    val id: String,
    val plotId: String,
    val varietyId: String,
    val cropName: String,
    val varietyName: String,
    val sowingDate: String,
    val estimatedHarvestDate: String,
    val totalDurationDays: Int,
    val currentStage: String,
    val progressPercentage: Float = 0.35f,
    val overallStatus: String = "Active Lifecycle",
    val stages: List<CultivationStageTask> = emptyList()
) {
    val tasks: List<CultivationStageTask>
        get() = stages
    val expectedYieldPerHectare: String
        get() = "55–68 Q/ha (ICAR Verified)"
}

data class NutrientScheduleItem(
    val id: String,
    val varietyId: String,
    val splitOrder: Int = 1,
    val growthStage: String,
    val das: Int,
    val nutrientType: String,
    val fertilizerName: String,
    val macronutrientSplit: String,
    val dosage: String,
    val method: String,
    val timing: String,
    val instructions: String
) {
    val inputName: String
        get() = "$fertilizerName ($macronutrientSplit)"
    val dosagePerHectare: String
        get() = dosage
    val targetDaysAfterSowing: Int
        get() = das
    val applicationMethod: String
        get() = "$method • $timing"
    val microNutrientNotes: String
        get() = instructions
}

data class PathologyRecord(
    val id: String,
    val cropId: String,
    val cropName: String = "",
    val pathogenCategory: String,
    val pestOrDiseaseName: String,
    val scientificName: String = "",
    val affectedParts: List<String> = emptyList(),
    val visualSymptoms: String,
    val criticalStages: String,
    val preventativeSpray: String,
    val chemicalTreatment: String,
    val organicTreatment: String,
    val safetyPrecautions: String
) {
    val name: String
        get() = pestOrDiseaseName
    val category: String
        get() = pathogenCategory
    val symptoms: String
        get() = visualSymptoms
    val susceptibleStage: String
        get() = criticalStages
    val preventiveMeasures: String
        get() = preventativeSpray
    val chemicalControl: String
        get() = chemicalTreatment
    val organicControl: String
        get() = organicTreatment
}

data class AdvisoryNotification(
    val id: String,
    val title: String,
    val message: String,
    val category: String,
    val severity: String = "Normal",
    val timestamp: String = "Today",
    val plotName: String = "",
    val isRead: Boolean = false,
    val createdAt: String = timestamp,
    val actionRoute: String = when {
        category.contains("Pathology", ignoreCase = true) -> "pathology"
        category.contains("Market", ignoreCase = true) -> "market_analysis"
        category.contains("Nutrient", ignoreCase = true) -> "nutrient_schedule"
        else -> "cultivation_blueprint"
    }
) {
    val dateLabel: String
        get() = timestamp
}

data class BharatVistaarInfo(
    val currentPhase: String,
    val activePhaseStatus: String,
    val phaseTwoTitle: String,
    val plannedCapabilities: List<String>,
    val operationalNotice: String
)
