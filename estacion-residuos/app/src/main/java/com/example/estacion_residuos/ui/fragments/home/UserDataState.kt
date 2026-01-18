package com.example.estacion_residuos.ui.fragments.home

import com.example.estacion_residuos.data.remote.model.userData.UserDataResponse

sealed class UserDataState {
    object Loading : UserDataState()
    data class Success(val user: UserDataResponse) : UserDataState()
    data class Error(val message: String) : UserDataState()
}
