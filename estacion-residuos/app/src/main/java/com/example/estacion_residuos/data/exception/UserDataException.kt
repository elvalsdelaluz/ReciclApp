package com.example.estacion_residuos.data.exception

sealed class UserDataException : Exception() {
    object Unauthorized : UserDataException()      // token vencido
    object NetworkError : UserDataException()       // no hay conexión
    object ServerError : UserDataException()        // 5xx
    object Unknown : UserDataException()
}
