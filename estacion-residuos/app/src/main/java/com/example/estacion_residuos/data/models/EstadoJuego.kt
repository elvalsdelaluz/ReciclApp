package com.example.estacion_residuos.data.models

enum class EstadoJuego {
    PENDIENTE,    // Se escaneó el residuo pero todavía no se respondió la pregunta
    CORRECTA,     // Respondió y fue correcta
    INCORRECTA,   // Respondió y fue incorrecta
    VENCIDA;       // No respondió dentro del tiempo permitido

    fun esJugable(): Boolean = this == PENDIENTE
}