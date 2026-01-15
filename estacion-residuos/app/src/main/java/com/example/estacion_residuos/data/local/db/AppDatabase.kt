package com.example.estacion_residuos.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.estacion_residuos.data.local.dao.CanjeDao
import com.example.estacion_residuos.data.local.entities.Canje

@Database(entities = [
                        Canje::class
                     ], version = 1, exportSchema = false)
abstract class AppDatabase  : RoomDatabase() {
    abstract fun canjeDao(): CanjeDao
}