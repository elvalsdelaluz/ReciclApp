package com.example.estacion_residuos.data.remote.model.residuos

import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.Response

interface ResiduosApi {
    @POST("api/residuo/reclamar/")
    suspend fun reclamarResiduo(
        @Body body: ReclamarResiduoRequest
    ): Response<ReclamarResiduoResponse>
}
