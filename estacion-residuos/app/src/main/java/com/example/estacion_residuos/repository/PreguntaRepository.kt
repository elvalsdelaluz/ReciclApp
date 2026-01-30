package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.local.entities.Pregunta
import com.example.estacion_residuos.data.local.entities.PreguntaDao

class PreguntaRepository(
    private val preguntaDao: PreguntaDao
) {

    suspend fun obtenerPregunta(tipoResiduo: String): Pregunta? {
        return preguntaDao.obtenerPreguntaPorTipo(tipoResiduo)
    }

    suspend fun seedPreguntasIfNeeded(preguntas: List<Pregunta>) {
        if (preguntaDao.count() == 0) {
            preguntaDao.insertAll(preguntas)
        }
    }
}
