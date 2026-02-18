package com.example.estacion_residuos.data.local.db.seed

import com.example.estacion_residuos.EstacionReciclajeApplication
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object DatabaseSeed {
    fun seedPreguntasIfNeeded(application: EstacionReciclajeApplication) {
        val preguntaRepository = application.preguntaRepository
        val beneficioRepository = application.beneficioRepository

        CoroutineScope(Dispatchers.IO).launch {
            preguntaRepository.seedPreguntasIfNeeded(PreguntasSeed.getPreguntas())
            beneficioRepository.seedPreguntasIfNeeded(BeneficiosSeed.getBeneficios())
        }
    }
}