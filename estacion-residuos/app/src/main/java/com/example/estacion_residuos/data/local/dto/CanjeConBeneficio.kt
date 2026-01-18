package com.example.estacion_residuos.data.local.dto

data class CanjeConBeneficio(
    val beneficioId: Int,
    val titulo: String,
    val descripcion: String,
    val puntosNecesarios: Int,
    val timestamp: String
)
