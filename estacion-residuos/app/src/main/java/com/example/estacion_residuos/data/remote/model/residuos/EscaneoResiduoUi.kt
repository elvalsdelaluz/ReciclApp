package com.example.estacion_residuos.data.remote.model.residuos

// ui/scanner/model/ResiduoEscaneadoUi.kt no debe usarse en room
data class ResiduoEscaneadoUi(
    val id: Long,
    val tipo: String,
    val puntos: Int,
    val fecha: Long
)
