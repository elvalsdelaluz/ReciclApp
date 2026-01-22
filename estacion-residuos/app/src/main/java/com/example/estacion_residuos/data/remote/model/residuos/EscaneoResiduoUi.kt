package com.example.estacion_residuos.data.remote.model.residuos

import com.example.estacion_residuos.data.models.TipoResiduo

// ui/scanner/model/ResiduoEscaneadoUi.kt no debe usarse en room
data class ResiduoEscaneadoUi(
    val id: Long,
    val tipo: TipoResiduo,
    val puntos: Int,
    val fecha: Long
)
