package com.example.estacion_residuos.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reportes_residuos")
data class ReporteResiduo(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val categoria: String,
    val comentario: String?,
    val imageUri: String,
    val fecha: Long
)