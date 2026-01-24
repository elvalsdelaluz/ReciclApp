package com.example.estacion_residuos.ui.signup

sealed class SignupState {
    object Loading : SignupState()
    data class Success(
        val accessToken: String,
        val refreshToken: String
    ) : SignupState()
    data class Error(val message: String) : SignupState()
}
