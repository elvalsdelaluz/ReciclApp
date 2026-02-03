package com.example.estacion_residuos.data.remote.model.canje

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface CanjeApi {
    @POST("reclamar_beneficio")
    suspend fun reclamarBeneficioPuntos(
        @Body request: CanjeRequest): Response<CanjeResponse>

}