package com.example.estacion_residuos.data.local.entities

import androidx.room.TypeConverter
import java.util.Date

/***
 * Sacado de la documentación: https://developer.android.com/training/data-storage/room/referencing-data?hl=es-419#converter-initialization
    Última actualización: 2025-11-17 (UTC)
 */
class Converters {
    @TypeConverter
    fun fromTimestamp(value: Long?): Date?{
        return value?.let {Date(it)}
    }

    @TypeConverter
    fun dateToTimestamp(date: Date?): Long? {
        return date?.time?.toLong()
    }
}

