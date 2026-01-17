package com.example.estacion_residuos.data.remote.model.residuoStat

import com.example.estacion_residuos.data.remote.model.ranking.UserRanking
import retrofit2.http.GET
import retrofit2.http.Query

interface ResiduoStatApi {
    @GET("/api/residuos/")
    suspend fun getTiposResiduosTotales(): List<ResiduoStat>
}