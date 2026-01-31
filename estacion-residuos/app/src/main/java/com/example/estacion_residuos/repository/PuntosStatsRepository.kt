package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.local.dao.ResiduoEscaneadoDao
import com.example.estacion_residuos.data.local.dto.EstadisticaPuntosPorOrigen
import kotlinx.coroutines.flow.Flow

class PuntosStatsRepository (
    private val residuosEscaneadosLocal: ResiduoEscaneadoDao,
    //private val triviasDao: TriviasDao -> TODO: Reemplazar por el DAO de las preguntas y respuestas
    ){

    fun obtenerEstadisticaPuntosPorOrigenPeriodoMensual(userId: Int, fechaInicio: Long, fechaFin: Long
    ): Flow<List<EstadisticaPuntosPorOrigen>> {
        val residuosFlow = residuosEscaneadosLocal.getPuntosPorTipoDeMaterialEnPeriodo(userId, fechaInicio, fechaFin)

        /*
        Esto es para cuando tenga habilitado la sección de preguntas.
        val triviasFlow = triviasDao.obtenerPuntosTriviasEnPeriodo(userId, fechaInicio, fechaFin)
        return combine(residuosFlow, triviasFlow){
            residuos, trivias -> (residuos+trivias)
            .groupBy{it.origen}
            .map { (origen, lista) ->
                EstadisticaPuntosPorOrigen(origen = origen, totalPuntos = lista.sumOf { it.totalPuntos }) }
        }
         */
        return residuosFlow
    }
}