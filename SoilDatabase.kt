package com.gedion.soilintelligence.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [SoilAnalysisEntity::class],
    version = 1,
    exportSchema = false
)
abstract class SoilDatabase : RoomDatabase() {
    abstract fun soilAnalysisDao(): SoilAnalysisDao

    companion object {
        @Volatile
        private var INSTANCE: SoilDatabase? = null

        fun getInstance(context: Context): SoilDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    SoilDatabase::class.java,
                    "gedion_soil_database.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
