package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.local.dao.QuizDao
import com.example.estacion_residuos.data.local.relations.Juego
import com.example.estacion_residuos.data.models.EstadoJuego

class QuizRepository(
    private val quizDao: QuizDao
) {
    suspend fun guardarJuego(
        userId: Int,
        scanId: Long,
        preguntaId: Long,
        correcta: Boolean
    ) {
        quizDao.insertJuego(
            Juego(
                userId = userId,
                scanId = scanId,
                preguntaId = preguntaId,
                respondioCorrecto = correcta
            )
        )
    }
    suspend fun obtenerEstadoJuego(scanId: Long): EstadoJuego {
        return when (quizDao.estadoJuegoPorScan(scanId)) {
            null -> EstadoJuego.NO_JUGADO
            true -> EstadoJuego.GANADO
            false -> EstadoJuego.PERDIDO
        }
    }

    suspend fun obtenerPuntaje(userId: Int): Int {
        return quizDao.obtenerPuntajeUsuario(userId) ?: 0
    }
}
