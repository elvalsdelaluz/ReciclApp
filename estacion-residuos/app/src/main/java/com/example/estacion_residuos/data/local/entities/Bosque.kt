package com.example.estacion_residuos.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bosque")
data class Bosque(
    @PrimaryKey
    val userId: Int,
    val estado: Int  //1 a 9
)
