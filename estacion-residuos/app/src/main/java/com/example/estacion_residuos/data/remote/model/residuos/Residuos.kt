package com.example.estacion_residuos.data.remote.model.residuos

import com.google.gson.annotations.SerializedName

data class ReclamarResiduoRequest(
    @SerializedName("id_residuo")
    val idResiduo: String
)
data class ReclamarResiduoResponse(
    val success: Boolean,
    val message: String
)

data class ResiduoCantidad(
    @SerializedName("nombre")
    val nombre: String?,
    val cantidad: Int
)