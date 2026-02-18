package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.local.dao.BeneficioDao
import com.example.estacion_residuos.data.local.entities.Beneficio
import kotlinx.coroutines.flow.Flow

class BeneficioRepository (private val beneficioDao: BeneficioDao) {
    fun getBeneficiosDisponibles(): Flow<List<Beneficio>> = beneficioDao.getBeneficiosDisponibles()

    suspend fun seedPreguntasIfNeeded(beneficios: List<Beneficio>){
        if (beneficioDao.count() == 0){
            beneficioDao.insertAll(beneficios)
        }
    }
}