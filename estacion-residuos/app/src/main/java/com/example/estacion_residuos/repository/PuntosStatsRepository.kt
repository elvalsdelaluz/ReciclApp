package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.local.dao.ResiduoEscaneadoDao
import com.example.estacion_residuos.data.local.dto.EstadisticaPuntosPorOrigen
import kotlinx.coroutines.flow.Flow

class PuntosStatsRepository (private val residuosEscaneadosLocal: ResiduoEscaneadoDao){

    fun obtenerEstadisticaPuntosPorOrigenPeriodoMensual(userId: Int, fechaInicio: Long, fechaFin: Long
    ): Flow<List<EstadisticaPuntosPorOrigen>> {
        return residuosEscaneadosLocal.getPuntosPorTipoDeMaterialEnPeriodo(userId, fechaInicio, fechaFin)
    }

    fun obtenerHistoricoPuntosPorOrigen(userId: Int): Flow<List<EstadisticaPuntosPorOrigen>>{
        return residuosEscaneadosLocal.getPuntosPorTipoMaterialHistorico(userId)
    }
}