package com.example.estacion_residuos.data.remote.model.ranking

import com.example.estacion_residuos.data.models.TipoResiduo
import retrofit2.http.GET
import retrofit2.Response
import retrofit2.http.Path
import retrofit2.http.Query


interface RankingApi {

    /*
    TODO: es necesario corregir lo de los parámetros en la solicitud GET para usar el ENUM
     */

    @GET("/api/ranking/")
    suspend fun getRankingGeneral(
        @Query("tipo_residuo") tipoResiduo: String? = null
    ): List<UserRanking>


}