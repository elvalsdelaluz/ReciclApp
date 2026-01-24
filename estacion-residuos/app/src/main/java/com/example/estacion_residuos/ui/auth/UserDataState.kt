package com.example.estacion_residuos.ui.auth

sealed class UserDataState {
    object Loading : UserDataState()
    data class Success(
        val username: String,
        val id: Int
    ): UserDataState()
    data class Error(val message: String) : UserDataState()
}