package com.example.estacion_residuos.data.local.dto

import com.example.estacion_residuos.data.models.TipoResiduo

data class ScanPendiente(
    val scanId: Long,
    val tipoResiduo: TipoResiduo
)
