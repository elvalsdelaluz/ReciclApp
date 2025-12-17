package com.example.estacion_residuos.data.remote.model.signup

data class SignupRequest(  //Tengo que chequear los datos con los de Swagger
    val username: String,
    val password: String
)