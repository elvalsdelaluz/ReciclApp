package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.remote.RetrofitClient
import com.example.estacion_residuos.data.remote.model.auth.LoginRequest
import com.example.estacion_residuos.data.remote.model.auth.LoginResponse
import com.example.estacion_residuos.data.remote.model.signup.SignupRequest
import retrofit2.Response

class AuthRepository {

    private val api = RetrofitClient.authApi

    suspend fun login(username: String, password: String): Response<LoginResponse> {
        return api.login(LoginRequest(username, password))
    }

    suspend fun signup(username: String, password: String): Response<LoginResponse> {
        return api.signup(SignupRequest(username, password))
    }
}
