package com.example.estacion_residuos.data.local.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "canjes")
data class Canje (
    @PrimaryKey(autoGenerate = true) val canjeId: Int = 0,
    val timestamp: String,
    val titulo: String?,
    @ColumnInfo(name = "puntos_usados") val puntosUsados: Int,
    val descripcion: String?
)