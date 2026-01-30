package com.example.estacion_residuos.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "preguntas")
data class Pregunta(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val tipoResiduo: String, // PLASTICO, VIDRIO, PAPEL
    val pregunta: String,
    val opcionCorrecta: Boolean, // true / false
    val puntos: Int
)
