package com.example.glo4.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SalonDao {
    // Récupérer tous les salons en temps réel sous forme de Flow
    @Query("SELECT * FROM salons")
    fun getAllSalons(): Flow<List<SalonEntity>>

    // Insérer un ou plusieurs salons (remplace en cas de doublon)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSalons(salons: List<SalonEntity>)

    // Effacer tous les salons
    @Query("DELETE FROM salons")
    suspend fun deleteAllSalons()
}