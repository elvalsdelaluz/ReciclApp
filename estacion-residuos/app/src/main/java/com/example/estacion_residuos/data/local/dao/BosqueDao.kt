package com.example.estacion_residuos.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.estacion_residuos.data.local.entities.Bosque

@Dao
interface BosqueDao {

    @Query("SELECT estado FROM bosque WHERE userId = :userId")
    suspend fun obtenerEstado(userId: Int): Int?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardarBosque(bosque: Bosque)
}
