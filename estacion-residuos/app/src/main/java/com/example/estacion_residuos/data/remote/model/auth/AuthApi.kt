package com.example.estacion_residuos.data.remote.model.auth

import com.example.estacion_residuos.data.remote.model.signup.SignupRequest
import com.example.estacion_residuos.data.remote.model.signup.SignupResponse
import retrofit2.Response
import retrofit2.http.*

interface AuthApi {

    @POST("api/login/")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>

    @POST("api/signup/")
    suspend fun signup(
        @Body request: SignupRequest
    ): Response<SignupResponse>
    @POST("api/token/refresh/")
    suspend fun refreshToken(@Body request: RefreshRequest): Response<RefreshResponse>
}
