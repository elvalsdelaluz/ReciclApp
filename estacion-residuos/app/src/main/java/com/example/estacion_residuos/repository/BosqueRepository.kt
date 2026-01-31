package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.local.dao.BosqueDao
import com.example.estacion_residuos.data.local.entities.Bosque

class BosqueRepository(
    private val bosqueDao: BosqueDao
) {
    companion object {
        const val ESTADO_INICIAL = 1
        const val ESTADO_FINAL = 9
    }

    suspend fun obtenerEstado(userId: Int): Int {
        return bosqueDao.obtenerEstado(userId) ?: ESTADO_INICIAL
    }

    suspend fun avanzarBosque(userId: Int) {
        val estadoActual = obtenerEstado(userId)
        if (estadoActual < ESTADO_FINAL) {
            bosqueDao.guardarBosque(
                Bosque(userId, estadoActual + 1)
            )
        }
    }
}
