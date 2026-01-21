package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.local.dao.CanjeDao
import com.example.estacion_residuos.data.local.dto.CanjeConBeneficio
import com.example.estacion_residuos.data.local.relations.Canje
import kotlinx.coroutines.flow.Flow
import java.util.Date

class CanjeRepository (private val canjeDao: CanjeDao){

    fun getCanjesHistorico(userId: Int): Flow<List<CanjeConBeneficio>> = canjeDao.getHistorialCanjes(userId)

    fun getCanjesPorPeriodo(userId: Int, desde: Date, hasta: Date): Flow<List<CanjeConBeneficio>> = canjeDao.getCanjesEntreFechas(userId, desde, hasta)
}
