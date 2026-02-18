package com.example.estacion_residuos.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.estacion_residuos.data.local.entities.Beneficio
import kotlinx.coroutines.flow.Flow

@Dao
interface BeneficioDao {

    @Query("SELECT * FROM beneficios")
    fun getBeneficiosDisponibles(): Flow<List<Beneficio>>

    @Insert
    fun insert(beneficio: Beneficio): Long

    @Insert
    fun insertAll(beneficios: List<Beneficio>)

    @Query("SELECT COUNT(*) FROM beneficios")
    fun count(): Int
}