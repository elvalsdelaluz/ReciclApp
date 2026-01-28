package com.example.estacion_residuos.data.local.dto

data class EstadisticaPuntosPorOrigen(
    val origen: String,
    val totalPuntos: Int
): PieStat{
    override val label = origen
    override val value = totalPuntos.toFloat()
}
