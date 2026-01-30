package com.example.estacion_residuos.data.remote.model.residuos

import com.example.estacion_residuos.data.models.EstadoJuego
import com.example.estacion_residuos.data.models.TipoResiduo

data class ResiduoEscaneadoUi(
    val id: Long,
    val tipo: TipoResiduo,
    val puntos: Int,
    val fecha: Long,
    val estadoJuego: EstadoJuego

)
