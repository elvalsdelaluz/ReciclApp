package com.example.estacion_residuos.data.local.db.seed

import com.example.estacion_residuos.EstacionReciclajeApplication
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

//No se emplea, pero queda a disposición por si llega a eliminarse la BBDD
object DatabaseSeed {
    fun seedPreguntasIfNeeded(application: EstacionReciclajeApplication) {
        val preguntaRepository = application.preguntaRepository
        CoroutineScope(Dispatchers.IO).launch {
            preguntaRepository.seedPreguntasIfNeeded(PreguntasSeed.getPreguntas())
        }
    }
}