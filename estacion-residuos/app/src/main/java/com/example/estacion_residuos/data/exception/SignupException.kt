package com.example.estacion_residuos.data.exception

sealed class SignupException : Exception() {
    object UserAlreadyExists : SignupException()
    object NetworkError : SignupException()
    object ServerError : SignupException()
}