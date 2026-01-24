package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.exception.UserDataException
import com.example.estacion_residuos.data.remote.RetrofitClient
import com.example.estacion_residuos.data.remote.model.userData.UserDataResponse
import java.io.IOException

class UserDataRepository{
    private val api = RetrofitClient.userDataApi   //Esto en realidad deberia inyectarse

    suspend fun userData(): UserDataResponse {
        try {
            val response = api.getUserData()

            return when {
                response.isSuccessful && response.body() != null ->
                    response.body()!!

                response.code() == 401 ->
                    throw UserDataException.Unauthorized

                response.code() in 500..599 ->
                    throw UserDataException.ServerError

                else ->
                    throw UserDataException.Unknown
            }

        } catch (e: IOException) {
            throw UserDataException.NetworkError
        }
    }

}

