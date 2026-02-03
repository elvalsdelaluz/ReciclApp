package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.remote.ServicioMailBeneficiosRetrofit
import com.example.estacion_residuos.data.remote.model.canje.CanjeApi
import com.example.estacion_residuos.data.remote.model.canje.CanjeRequest
import com.example.estacion_residuos.data.remote.model.canje.CanjeResponse
import java.io.IOException

class CanjeApiRepository(private val canjeApi: CanjeApi = ServicioMailBeneficiosRetrofit.canjeApi) {

    suspend fun reclamarBeneficioPuntos(email: String): CanjeResponse{
        try {
            val response = canjeApi.reclamarBeneficioPuntos(CanjeRequest(email))
            if (response.isSuccessful){
                return response.body()!!
            } else if (response.code() == 500) throw Exception(response.message())
            else throw Exception("2do caso")
        } catch (e: IOException){
            throw Exception("Error desconocidx")
        }
    }
}