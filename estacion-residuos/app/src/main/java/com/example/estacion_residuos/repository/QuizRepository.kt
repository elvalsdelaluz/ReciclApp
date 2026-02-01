package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.local.dao.QuizDao
import com.example.estacion_residuos.data.local.dao.ResiduoEscaneadoDao
import com.example.estacion_residuos.data.local.entities.ResiduoEscaneado
import com.example.estacion_residuos.data.local.relations.Juego
import com.example.estacion_residuos.data.models.EstadoJuego

class QuizRepository(
    private val quizDao: QuizDao,  private val residuoDao: ResiduoEscaneadoDao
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
    suspend fun obtenerEstadoJuego(scan: ResiduoEscaneado): EstadoJuego {
        val ahora = System.currentTimeMillis()
        //val unDia = 24 * 60 * 60 * 1000
        val unDia = 10 * 60 * 1000   //se vence en 10min

        if (ahora > scan.fecha + unDia) {
            val estado = quizDao.estadoJuegoPorScan(scan.id)
            if (estado == null) {
                return EstadoJuego.VENCIDO
            }
        }
        return when (quizDao.estadoJuegoPorScan(scan.id)) {
            true -> EstadoJuego.GANADO
            false -> EstadoJuego.PERDIDO
            null -> EstadoJuego.NO_JUGADO
        }
    }

    suspend fun obtenerPuntaje(userId: Int): Int {
        return quizDao.obtenerPuntajeUsuario(userId) ?: 0
    }

    suspend fun hayPreguntasPendientes(userId: Int): Boolean {
        val ahora = System.currentTimeMillis()
        val unDia = 24 * 60 * 60 * 1000

        val escaneos = residuoDao.getEscaneosUsuarioOnce(userId)

        for (scan in escaneos) {
            val yaJugado = quizDao.estadoJuegoPorScan(scan.id) != null
            val vencido = ahora > scan.fecha + unDia

            if (!yaJugado && !vencido) {
                return true
            }
        }

        return false
    }
}
