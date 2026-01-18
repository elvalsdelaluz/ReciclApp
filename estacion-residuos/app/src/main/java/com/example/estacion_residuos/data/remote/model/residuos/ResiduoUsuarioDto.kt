package com.example.estacion_residuos.data.remote.model.residuos

data class ResiduoUsuarioDto(
    val id: String,
    val tipo: String,
    val puntos: Int,
    val fecha: String
)
