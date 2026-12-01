package com.example.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.local.entity.CultivationTaskEntity
import com.example.data.local.entity.FarmerEntity
import com.example.data.local.entity.MarketTrendEntity
import com.example.data.local.entity.NotificationEntity
import com.example.data.local.entity.PlotCultivationHistoryEntity
import com.example.data.local.entity.PlotEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FarmerDao {
    @Query("SELECT * FROM farmer_profile LIMIT 1")
    fun getFarmerProfile(): Flow<FarmerEntity?>

    @Query("SELECT * FROM farmer_profile LIMIT 1")
    suspend fun getFarmerOnce(): FarmerEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdateFarmer(farmer: FarmerEntity)
}

@Dao
interface PlotDao {
    @Query("SELECT * FROM plots")
    fun getAllPlots(): Flow<List<PlotEntity>>

    @Query("SELECT * FROM plots WHERE id = :plotId")
    suspend fun getPlotById(plotId: String): PlotEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlot(plot: PlotEntity)

    @Update
    suspend fun updatePlot(plot: PlotEntity)

    @Query("DELETE FROM plots WHERE id = :plotId")
    suspend fun deletePlot(plotId: String)
}

@Dao
interface CultivationTaskDao {
    @Query("SELECT * FROM cultivation_tasks WHERE plotId = :plotId ORDER BY stageOrder ASC, das ASC")
    fun getTasksForPlot(plotId: String): Flow<List<CultivationTaskEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTasks(tasks: List<CultivationTaskEntity>)

    @Query("UPDATE cultivation_tasks SET status = :status, cultivatorNotes = :notes WHERE id = :taskId")
    suspend fun updateTaskStatus(taskId: String, status: String, notes: String)

    @Query("DELETE FROM cultivation_tasks WHERE plotId = :plotId")
    suspend fun deleteTasksForPlot(plotId: String)
}

@Dao
interface NotificationDao {
    @Query("SELECT * FROM advisory_notifications ORDER BY createdAt DESC")
    fun getAllNotifications(): Flow<List<NotificationEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNotifications(notifications: List<NotificationEntity>)

    @Query("UPDATE advisory_notifications SET isRead = 1 WHERE id = :notificationId")
    suspend fun markAsRead(notificationId: String)
}

@Dao
interface MarketTrendDao {
    @Query("SELECT * FROM market_trends WHERE cropId = :cropId")
    fun getTrendsForCrop(cropId: String): Flow<List<MarketTrendEntity>>

    @Query("SELECT * FROM market_trends")
    suspend fun getAllTrendsOnce(): List<MarketTrendEntity>

    @Query("SELECT * FROM market_trends WHERE cropId = :cropId")
    suspend fun getTrendsForCropOnce(cropId: String): List<MarketTrendEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTrends(trends: List<MarketTrendEntity>)
}

@Dao
interface PlotHistoryDao {
    @Query("SELECT * FROM plot_cultivation_history WHERE plotId = :plotId ORDER BY year DESC")
    fun getHistoryForPlot(plotId: String): Flow<List<PlotCultivationHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistories(histories: List<PlotCultivationHistoryEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistory(history: PlotCultivationHistoryEntity)

    @Query("DELETE FROM plot_cultivation_history WHERE plotId = :plotId")
    suspend fun deleteHistoryForPlot(plotId: String)
}

@Dao
interface CropDao {
    @Query("SELECT * FROM crops")
    fun getAllCrops(): Flow<List<com.example.data.local.entity.CropEntity>>

    @Query("SELECT * FROM crops")
    suspend fun getAllCropsOnce(): List<com.example.data.local.entity.CropEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCrops(crops: List<com.example.data.local.entity.CropEntity>)
}

@Dao
interface VarietyDao {
    @Query("SELECT * FROM varieties")
    fun getAllVarieties(): Flow<List<com.example.data.local.entity.VarietyEntity>>

    @Query("SELECT * FROM varieties")
    suspend fun getAllVarietiesOnce(): List<com.example.data.local.entity.VarietyEntity>

    @Query("SELECT * FROM varieties WHERE cropId = :cropId")
    suspend fun getVarietiesForCropOnce(cropId: String): List<com.example.data.local.entity.VarietyEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVarieties(varieties: List<com.example.data.local.entity.VarietyEntity>)
}

@Dao
interface NutrientDao {
    @Query("SELECT * FROM nutrient_schedules WHERE varietyId = :varietyId")
    suspend fun getSchedulesForVarietyOnce(varietyId: String): List<com.example.data.local.entity.NutrientEntity>

    @Query("SELECT * FROM nutrient_schedules")
    suspend fun getAllSchedulesOnce(): List<com.example.data.local.entity.NutrientEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSchedules(items: List<com.example.data.local.entity.NutrientEntity>)
}

@Dao
interface PathologyDao {
    @Query("SELECT * FROM pathology_catalog")
    suspend fun getAllPathologyOnce(): List<com.example.data.local.entity.PathologyEntity>

    @Query("SELECT * FROM pathology_catalog WHERE cropId = :cropId")
    suspend fun getPathologyForCropOnce(cropId: String): List<com.example.data.local.entity.PathologyEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPathology(items: List<com.example.data.local.entity.PathologyEntity>)
}

