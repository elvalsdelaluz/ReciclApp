package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.local.dao.CanjeDao
import com.example.estacion_residuos.data.local.dto.CanjeConBeneficio
import com.example.estacion_residuos.data.local.relations.Canje
import kotlinx.coroutines.flow.Flow

class CanjeRepository (private val canjeDao: CanjeDao){

    fun getCanjesHistorico(userId: Int): Flow<List<CanjeConBeneficio>> = canjeDao.getHistorialCanjes(userId)

    suspend fun getCanjesPorPeriodo(periodo: String): List<CanjeConBeneficio>{
        return emptyList()
    }
}
