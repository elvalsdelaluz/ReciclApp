package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.exception.AuthException
import com.example.estacion_residuos.data.exception.SignupException
import com.example.estacion_residuos.data.remote.RetrofitClient
import com.example.estacion_residuos.data.remote.model.auth.AuthApi
import com.example.estacion_residuos.data.remote.model.auth.LoginRequest
import com.example.estacion_residuos.data.remote.model.auth.LoginResponse
import com.example.estacion_residuos.data.remote.model.signup.SignupRequest
import com.example.estacion_residuos.data.remote.model.signup.SignupResponse
import java.io.IOException

class AuthRepository {

    private val api: AuthApi = RetrofitClient.authApi

    suspend fun login(username: String, password: String): LoginResponse {
        try {
            val response = api.login(LoginRequest(username, password))

            if (response.isSuccessful && response.body() != null) {
                return response.body()!!
            } else {
                // Backend respondió pero con error
                when (response.code()) {
                    400, 401 -> throw AuthException.InvalidCredentials
                    else -> throw AuthException.ServerError
                }
            }
        } catch (e: IOException) {
            // No hay conexión / servidor caído
            throw AuthException.NetworkError
        }
    }

    suspend fun signup(username: String, password: String): SignupResponse {
        try {
            val response = api.signup(SignupRequest(username, password))

            if (response.isSuccessful && response.body() != null) {
                return response.body()!!
            } else {
                when (response.code()) {
                    400 -> throw SignupException.UserAlreadyExists
                    else -> throw SignupException.ServerError
                }
            }
        } catch (e: IOException) {
            throw SignupException.NetworkError
        }
    }

}
