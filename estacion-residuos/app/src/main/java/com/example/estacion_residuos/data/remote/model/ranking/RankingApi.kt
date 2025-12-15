package com.example.estacion_residuos.data.remote.model.ranking

import retrofit2.http.GET
import retrofit2.Response

interface RankingApi {

    @GET("ranking/{tipo_modelo}")
    suspend fun getRanking(): Response<Ranking>

}