package com.gedion.soilintelligence.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SoilAnalysisDao {
    @Query("SELECT * FROM soil_analyses ORDER BY timestampMillis DESC")
    fun observeAll(): Flow<List<SoilAnalysisEntity>>

    @Query("SELECT * FROM soil_analyses WHERE id = :id LIMIT 1")
    suspend fun getById(id: Long): SoilAnalysisEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: SoilAnalysisEntity): Long

    @Query("DELETE FROM soil_analyses WHERE id = :id")
    suspend fun deleteById(id: Long)
}
