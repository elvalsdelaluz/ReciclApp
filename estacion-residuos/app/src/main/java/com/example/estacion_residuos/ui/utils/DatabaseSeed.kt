package com.example.estacion_residuos.ui.utils

import com.example.estacion_residuos.EstacionReciclajeApplication
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object DatabaseSeed {

    fun seedPreguntasIfNeeded(application: EstacionReciclajeApplication) {
        val preguntaRepository = application.preguntaRepository

        CoroutineScope(Dispatchers.IO).launch {
            preguntaRepository.seedPreguntasIfNeeded(
                PreguntasSeed.getPreguntas()
            )
        }
    }
}
