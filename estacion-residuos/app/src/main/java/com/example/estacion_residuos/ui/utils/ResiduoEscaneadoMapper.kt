package com.example.estacion_residuos.ui.utils

import com.example.estacion_residuos.data.local.entities.ResiduoEscaneado
import com.example.estacion_residuos.data.models.EstadoJuego
import com.example.estacion_residuos.data.remote.model.residuos.ResiduoEscaneadoUi

fun ResiduoEscaneado.toUi(
    estadoJuego: EstadoJuego
): ResiduoEscaneadoUi {
    return ResiduoEscaneadoUi(
        id = id,
        tipo = tipo,
        puntos = puntos,
        fecha = fecha,
        estadoJuego = estadoJuego
    )
}