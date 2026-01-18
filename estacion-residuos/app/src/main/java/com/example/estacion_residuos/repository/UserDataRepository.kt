package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.remote.RetrofitClient
import com.example.estacion_residuos.data.remote.model.userData.UserDataResponse

class UserDataRepository{
    private val api = RetrofitClient.userDataApi   //Esto en realidad deberia inyectarse

    suspend fun userData (): UserDataResponse {
        return api.getUserData()
    }

}

