package com.example.estacion_residuos.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.estacion_residuos.data.local.dao.BeneficioDao
import com.example.estacion_residuos.data.local.dao.BosqueDao
import com.example.estacion_residuos.data.local.dao.CanjeDao
import com.example.estacion_residuos.data.local.dao.QuizDao
import com.example.estacion_residuos.data.local.dao.ReporteResiduoDao
import com.example.estacion_residuos.data.local.dao.ResiduoEscaneadoDao
import com.example.estacion_residuos.data.local.dao.UsuarioDao
import com.example.estacion_residuos.data.local.entities.Beneficio
import com.example.estacion_residuos.data.local.entities.Converters
import com.example.estacion_residuos.data.local.entities.Pregunta
import com.example.estacion_residuos.data.local.entities.PreguntaDao
import com.example.estacion_residuos.data.local.entities.ReporteResiduo
import com.example.estacion_residuos.data.local.entities.ResiduoEscaneado
import com.example.estacion_residuos.data.local.relations.Canje
import com.example.estacion_residuos.data.local.relations.Juego
import com.example.estacion_residuos.data.local.entities.Usuario
import com.example.estacion_residuos.data.local.entities.Bosque

@Database(
    entities = [
        Usuario::class,
        Beneficio::class,
        Canje::class,
        ResiduoEscaneado::class,
        ReporteResiduo::class,
        Pregunta::class,
        Juego::class,
        Bosque::class
   ],
    version = 7, exportSchema = false)
@TypeConverters(Converters::class)
abstract class AppDatabase  : RoomDatabase() {
    abstract fun usuarioDao(): UsuarioDao
    abstract fun beneficioDao(): BeneficioDao
    abstract fun canjeDao(): CanjeDao
    abstract fun residuoEscaneadoDao(): ResiduoEscaneadoDao
    abstract fun reporteResiduoDao(): ReporteResiduoDao
    abstract fun juegoDao(): QuizDao
    abstract fun preguntaDao(): PreguntaDao
    abstract fun bosqueDao(): BosqueDao
}