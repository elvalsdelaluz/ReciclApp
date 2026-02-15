package com.example.estacion_residuos.data.local.db.seed

import com.example.estacion_residuos.data.local.db.AppDatabase

object DatabaseSeed {
     suspend fun seedDatabase(database: AppDatabase) {
        val dao = database.preguntaDao()
        if (dao.count() == 0) {
            dao.insertAll(PreguntasSeed.getPreguntas())
        }
    }
}