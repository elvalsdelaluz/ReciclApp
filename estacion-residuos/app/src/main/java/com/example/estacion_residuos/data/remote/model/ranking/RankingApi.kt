package com.example.estacion_residuos.data.remote.model.ranking

import com.example.estacion_residuos.data.models.TipoResiduo
import retrofit2.http.GET
import retrofit2.Response
import retrofit2.http.Path
import retrofit2.http.Query


interface RankingApi {

    @GET("/api/ranking/")
    suspend fun getRankingGeneral(
        @Query("tipo_residuo") tipo_residuo: String?
    ): List<UserRanking>


    @GET("/api/ranking/semanal/")
    suspend fun getRankingSemanal(@Query("tipo_residuo") tipo_residuo: String?): List<UserRanking>
}