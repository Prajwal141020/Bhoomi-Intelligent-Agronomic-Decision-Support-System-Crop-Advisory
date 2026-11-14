package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "farmer_profile")
data class FarmerEntity(
    @PrimaryKey val id: String,
    val fullName: String,
    val phoneNumber: String,
    val email: String,
    val geographicZone: String,
    val landholdingScale: String,
    val state: String,
    val district: String,
    val preferredLanguage: String
)

@Entity(tableName = "plots")
data class PlotEntity(
    @PrimaryKey val id: String,
    val plotName: String,
    val surveyNumber: String,
    val areaHectares: Double,
    val soilType: String,
    val irrigationSource: String,
    val latitude: Double,
    val longitude: Double,
    val activeCropName: String?,
    val activeVarietyName: String?,
    val currentStage: String,
    val sowingDate: String?
)

@Entity(tableName = "cultivation_tasks")
data class CultivationTaskEntity(
    @PrimaryKey val id: String,
    val blueprintId: String,
    val plotId: String,
    val stageOrder: Int,
    val stageName: String,
    val category: String,
    val taskTitle: String,
    val description: String,
    val das: Int,
    val scheduledDate: String,
    val status: String, // Upcoming, Due, Completed
    val cultivatorNotes: String
)

@Entity(tableName = "advisory_notifications")
data class NotificationEntity(
    @PrimaryKey val id: String,
    val title: String,
    val message: String,
    val category: String,
    val isRead: Boolean,
    val actionRoute: String,
    val createdAt: String
)

@Entity(tableName = "market_trends")
data class MarketTrendEntity(
    @PrimaryKey val id: String,
    val cropId: String,
    val varietyName: String,
    val marketMandi: String,
    val modalPriceQuintal: Double,
    val minPriceQuintal: Double,
    val maxPriceQuintal: Double,
    val arrivalVolumeMT: Double,
    val demandIndex: Double,
    val monthYear: String,
    val isSampleData: Boolean = true
)

@Entity(tableName = "plot_cultivation_history")
data class PlotCultivationHistoryEntity(
    @PrimaryKey val id: String,
    val plotId: String,
    val pastCropName: String,
    val varietyName: String,
    val season: String,
    val year: Int,
    val yieldRealizedQHa: Double,
    val remarks: String
)

@Entity(tableName = "crops")
data class CropEntity(
    @PrimaryKey val id: String,
    val name: String,
    val scientificName: String,
    val category: String,
    val defaultDurationDays: Int
)

@Entity(tableName = "varieties")
data class VarietyEntity(
    @PrimaryKey val id: String,
    val cropId: String,
    val cropName: String,
    val varietyName: String,
    val breeder: String,
    val durationDays: Int,
    val potentialYieldQHa: Double,
    val seasonalSuitability: String,
    val recommendedZones: String,
    val soilAffinity: String,
    val waterRequirement: String,
    val resistanceProfile: String,
    val commercialViabilityScore: Int
)

@Entity(tableName = "nutrient_schedules")
data class NutrientEntity(
    @PrimaryKey val id: String,
    val varietyId: String,
    val growthStage: String,
    val das: Int,
    val nutrientType: String,
    val fertilizerName: String,
    val macronutrientSplit: String,
    val dosage: String,
    val timing: String,
    val method: String,
    val instructions: String
)

@Entity(tableName = "pathology_catalog")
data class PathologyEntity(
    @PrimaryKey val id: String,
    val cropId: String,
    val pestOrDiseaseName: String,
    val pathogenCategory: String,
    val visualSymptoms: String,
    val criticalStages: String,
    val preventativeSpray: String,
    val chemicalTreatment: String,
    val organicTreatment: String,
    val safetyPrecautions: String
)

