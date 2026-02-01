package com.example.estacion_residuos

import android.app.Application
import com.example.estacion_residuos.data.local.db.DatabaseProvider
import com.example.estacion_residuos.data.remote.model.residuos.ResiduosApi
import com.example.estacion_residuos.repository.BeneficioRepository
import com.example.estacion_residuos.repository.BosqueRepository
import com.example.estacion_residuos.repository.CanjeRepository
import com.example.estacion_residuos.repository.PreguntaRepository
import com.example.estacion_residuos.repository.QuizRepository
import com.example.estacion_residuos.repository.ReporteResiduoRepository
import com.example.estacion_residuos.repository.ResiduoEscaneadoRepository
import com.example.estacion_residuos.repository.ResiduoStatRepository
import com.example.estacion_residuos.repository.ResiduosRepository
import com.example.estacion_residuos.repository.UserDataRepository
import com.example.estacion_residuos.repository.UsuarioRepository
import com.example.estacion_residuos.ui.utils.DatabaseSeed

class EstacionReciclajeApplication : Application() {
    val database by lazy { DatabaseProvider.getDatabase(this) }
    val canjeRepository by lazy { CanjeRepository(database.canjeDao()) }
    val usuarioRepository by lazy { UsuarioRepository(database.usuarioDao()) }
    val escaneosRepository by lazy { ResiduoEscaneadoRepository(database.residuoEscaneadoDao()) }

    val residuosRepository by lazy { ResiduosRepository() }
    val userDataRepository by lazy { UserDataRepository() }
    val bosqueRepository by lazy { BosqueRepository(database.bosqueDao()) }
    val quizGameRepository by lazy { QuizRepository(database.juegoDao(), database.residuoEscaneadoDao()) }
    val preguntaRepository by lazy { PreguntaRepository(database.preguntaDao()) }
    val reportesResiduosRepository by lazy { ReporteResiduoRepository(database.reporteResiduoDao()) }
    val residuoStatRepository by lazy { ResiduoStatRepository(database.residuoEscaneadoDao()) }

    val puntosStatsRepository by lazy { ResiduoStatRepository(database.residuoEscaneadoDao()) }
    val beneficioRepository by lazy { BeneficioRepository(database.beneficioDao()) }


    override fun onCreate() {
        super.onCreate()
        DatabaseSeed.seedPreguntasIfNeeded(this)
    }
}