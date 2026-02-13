package com.example.estacion_residuos.data.local.db

import android.content.Context
import androidx.room.Room

object DatabaseProvider {
    @Volatile
    private var INSTANCE: AppDatabase? = null

    fun getDatabase(context: Context): AppDatabase {
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "estacion_reciclaje_database"
            ).createFromAsset("estacion_reciclaje_database")
             .build()
            INSTANCE = instance
            instance
        }
    }
}