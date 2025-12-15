package com.example.estacion_residuos.data.remote.model.auth

data class SigupRequest(  //Tengo que chequear los datos con los de Swagger
    val username: String,
    val password: String
)
