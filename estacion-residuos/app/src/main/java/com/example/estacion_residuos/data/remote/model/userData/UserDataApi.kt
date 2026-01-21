package com.example.estacion_residuos.data.remote.model.userData

import retrofit2.http.GET

interface UserDataApi {

    @GET("/api/datos_usuario/")
    suspend fun getUserData(): UserDataResponse
}