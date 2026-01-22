package com.example.estacion_residuos.data.exception

sealed class AuthException : Exception() {
    object InvalidCredentials : AuthException()
    object NetworkError : AuthException()
    object ServerError : AuthException()
}