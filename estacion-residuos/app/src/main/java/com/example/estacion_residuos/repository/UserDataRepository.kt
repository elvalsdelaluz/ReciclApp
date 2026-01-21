package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.remote.RetrofitClient
import com.example.estacion_residuos.data.remote.model.userData.UserDataResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class UserDataRepository{
    private val api = RetrofitClient.userDataApi   //Esto en realidad deberia inyectarse
    private var cachedUser: UserDataResponse? = null

    suspend fun userData (): UserDataResponse {
        return api.getUserData()
    }
    private val _usuario = MutableStateFlow<UserDataResponse?>(null)
    val usuario: StateFlow<UserDataResponse?> = _usuario

    suspend fun getUser(): UserDataResponse {
        if (cachedUser == null) {
            cachedUser = api.getUserData()
        }
        return cachedUser!!
    }
}

