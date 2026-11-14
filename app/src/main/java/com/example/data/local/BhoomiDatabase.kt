package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.local.dao.CropDao
import com.example.data.local.dao.CultivationTaskDao
import com.example.data.local.dao.FarmerDao
import com.example.data.local.dao.MarketTrendDao
import com.example.data.local.dao.NotificationDao
import com.example.data.local.dao.NutrientDao
import com.example.data.local.dao.PathologyDao
import com.example.data.local.dao.PlotDao
import com.example.data.local.dao.PlotHistoryDao
import com.example.data.local.dao.VarietyDao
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

@Database(
    entities = [
        FarmerEntity::class,
        PlotEntity::class,
        CultivationTaskEntity::class,
        NotificationEntity::class,
        MarketTrendEntity::class,
        PlotCultivationHistoryEntity::class,
        CropEntity::class,
        VarietyEntity::class,
        NutrientEntity::class,
        PathologyEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class BhoomiDatabase : RoomDatabase() {
    abstract fun farmerDao(): FarmerDao
    abstract fun plotDao(): PlotDao
    abstract fun plotHistoryDao(): PlotHistoryDao
    abstract fun cultivationTaskDao(): CultivationTaskDao
    abstract fun notificationDao(): NotificationDao
    abstract fun marketTrendDao(): MarketTrendDao
    abstract fun cropDao(): CropDao
    abstract fun varietyDao(): VarietyDao
    abstract fun nutrientDao(): NutrientDao
    abstract fun pathologyDao(): PathologyDao

    companion object {
        @Volatile
        private var INSTANCE: BhoomiDatabase? = null

        fun getInstance(context: Context): BhoomiDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    BhoomiDatabase::class.java,
                    "bhoomi_agri_local.db"
                ).fallbackToDestructiveMigration()
                 .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
