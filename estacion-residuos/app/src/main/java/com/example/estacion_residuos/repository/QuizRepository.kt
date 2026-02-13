package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.local.dao.QuizDao
import com.example.estacion_residuos.data.local.dao.ResiduoEscaneadoDao
import com.example.estacion_residuos.data.local.dto.ScanPendiente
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
        estado: EstadoJuego
    ) {
        quizDao.insertJuego(
            Juego(
                userId = userId,
                scanId = scanId,
                preguntaId = preguntaId,
                estado = estado
            )
        )
    }
    suspend fun obtenerEstadoJuego(scan: ResiduoEscaneado): EstadoJuego {
        val ahora = System.currentTimeMillis()
        //val unDia = 24 * 60 * 60 * 1000
        val unDia = 2 * 60 * 1000   //se vence en 2min
        val estado = quizDao.estadoJuegoPorScan(scan.id)

        // Nunca se jugó y ya venció
        if (estado == null && ahora > scan.fecha + unDia) {
            return EstadoJuego.VENCIDA
        }

        // Si hay estado guardado, lo devuelvo
        return (estado ?: EstadoJuego.PENDIENTE) as EstadoJuego
        /*

        if (ahora > scan.fecha + unDia) {
            val estado = quizDao.estadoJuegoPorScan(scan.id)
            if (estado == null) {
                return EstadoJuego.VENCIDA
            }
        }
        return when (quizDao.estadoJuegoPorScan(scan.id)) {
            true -> EstadoJuego.CORRECTA
            false -> EstadoJuego.INCORRECTA
            null -> EstadoJuego.PENDIENTE
        }
         */
    }


    suspend fun obtenerPuntaje(userId: Int): Int {
        return quizDao.obtenerPuntajeUsuario(userId) ?: 0
    }

    suspend fun obtenerScanPendiente(userId: Int): ScanPendiente? {
        val ahora = System.currentTimeMillis()
        //val unDia = 24 * 60 * 60 * 1000
        val unDia = 2 * 60 * 1000   //se vence en 2min

        //Retorno el la pregunta más vieja
        val escaneos = residuoDao.getEscaneosUsuarioOnce(userId).sortedBy { it.fecha }

        for (scan in escaneos) {
            val yaJugado = quizDao.estadoJuegoPorScan(scan.id) != null
            val vencido = ahora > scan.fecha + unDia

            if (!yaJugado && !vencido){
                return ScanPendiente(
                    scanId =scan.id,
                    tipoResiduo=scan.tipo
                )


            }
        }
        return null
    }

}
