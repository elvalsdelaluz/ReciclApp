package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.local.dao.ReporteResiduoDao
import com.example.estacion_residuos.data.local.entities.ReporteResiduo
class ReporteResiduoRepository(
    private val dao: ReporteResiduoDao
) {

    suspend fun guardarReporte(reporte: ReporteResiduo): Result<Unit> {
        return try {
            val entity = ReporteResiduo(
                categoria = reporte.categoria,
                comentario = reporte.comentario,
                imageUri = reporte.imageUri,
                fecha = reporte.fecha
            )
            dao.insertarReporte(entity)
            // Log.d("REPORTES", obtenerReportes().toString())
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    suspend fun obtenerReportes(): List<ReporteResiduo> {
        return dao.obtenerReportes()
    }
}
