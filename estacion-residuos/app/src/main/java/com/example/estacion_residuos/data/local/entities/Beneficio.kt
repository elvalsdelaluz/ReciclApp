package com.example.estacion_residuos.data.local.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "beneficios")
data class Beneficio (
    @PrimaryKey(autoGenerate = true) val beneficioId: Int,
    val titulo: String,
    val descripcion: String,
    @ColumnInfo(name = "puntos_necesarios") val puntosNecesarios: Int,
    @ColumnInfo(name="img_url") val imgUrl: String? = null
)