package com.example.estacion_residuos

import android.app.Application
import com.example.estacion_residuos.data.local.db.DatabaseProvider
import com.example.estacion_residuos.repository.CanjeRepository

class EstacionReciclajeApplication : Application() {
    val database by lazy { DatabaseProvider.getDatabase(this) }
    val canjeRepository by lazy { CanjeRepository(database.canjeDao()) }

}