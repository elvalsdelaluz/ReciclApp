package com.example.estacion_residuos.ui.auth

sealed class LoginState {
    object Loading : LoginState()
    data class Success(
        val accessToken: String,
        val refreshToken: String
    ) : LoginState()
    data class Error(val message: String) : LoginState()
}
