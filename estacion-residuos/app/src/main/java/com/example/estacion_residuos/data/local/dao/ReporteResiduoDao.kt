package com.example.estacion_residuos.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.estacion_residuos.data.local.entities.ReporteResiduo

@Dao
interface ReporteResiduoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarReporte(reporte: ReporteResiduo)

    @Query("SELECT * FROM reportes_residuos ORDER BY fecha DESC")
    suspend fun obtenerReportes(): List<ReporteResiduo>
}