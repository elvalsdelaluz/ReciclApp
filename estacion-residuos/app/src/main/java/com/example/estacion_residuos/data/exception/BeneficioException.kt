package com.example.estacion_residuos.data.exception

sealed class BeneficioException(val msg: String) : Exception(msg) {
    object ServerError : BeneficioException("Error de conexión con el proveedor") // para errores +500
    object DatabaseError: BeneficioException("Error al registrar el cambio") // No se pudo completar la acción de forma local
    object PuntosInsuficientes: BeneficioException("Puntos insuficientes para realizar el canje.") // el usuario no posee los puntos q se requieren
}