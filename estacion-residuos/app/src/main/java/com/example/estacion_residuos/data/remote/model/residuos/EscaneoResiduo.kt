package com.example.estacion_residuos.data.remote.model.residuos


data class EscaneoResiduo(
    val id_residuo: String,
    val tipo_residuo: String,
    val puntos: Int,
    val fecha: String
)
