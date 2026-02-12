package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.local.dao.BosqueDao
import com.example.estacion_residuos.data.local.entities.Bosque

class BosqueRepository(private val bosqueDao: BosqueDao) {
    companion object {
        const val ESTADO_INICIAL = 1
        const val ESTADO_FINAL = 9
    }
    suspend fun obtenerEstado(userId: Int): Int {
        return bosqueDao.obtenerEstado(userId) ?: ESTADO_INICIAL
    }
    suspend fun actualizarNivelBosque(userId: Int) {
        val estadoActual = obtenerEstado(userId)
        if (estadoActual < ESTADO_FINAL) {
            bosqueDao.guardarBosque(
                Bosque(userId, estadoActual + 1)
            )
        }
    }
    // Método para guardar un nivel exacto (útil para la degradación)
    suspend fun guardarNivelEspecifico(userId: Int, nuevoNivel: Int) {
        bosqueDao.guardarBosque(Bosque(userId, nuevoNivel))
    }
    // Esta función hace el cálculo "frío"
    fun obtenerNivelDegradado(ultimoEscaneoMillis: Long, nivelActual: Int): Int {
        val ahora = System.currentTimeMillis()
        val diferenciaMillis = ahora - ultimoEscaneoMillis
        val diasTranscurridos = (diferenciaMillis / 86400000L).toInt()

        if (diasTranscurridos < 2) return nivelActual

        val nivelesABajar = diasTranscurridos - 1
        val resultado = nivelActual - nivelesABajar

        return if (resultado < 1) 1 else resultado
    }
}
