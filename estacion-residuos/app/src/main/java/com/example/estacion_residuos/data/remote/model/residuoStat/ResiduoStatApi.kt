package com.example.estacion_residuos.data.remote.model.residuoStat

import retrofit2.http.GET

interface ResiduoStatApi {
    @GET("/api/residuos/")
    suspend fun getTiposResiduosTotales(): List<ResiduoStat>
}