package com.example.estacion_residuos.data.models

enum class EstadoJuego {
    NO_JUGADO,
    PERDIDO,
    GANADO,
    VENCIDO;

    fun esJugable(): Boolean = this == NO_JUGADO
}