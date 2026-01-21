package com.example.estacion_residuos.data.local.dto

import java.util.Date

data class CanjeConBeneficio(
    val beneficioId: Int,
    val titulo: String,
    val descripcion: String,
    val puntosNecesarios: Int,
    val timestamp: Date
)
