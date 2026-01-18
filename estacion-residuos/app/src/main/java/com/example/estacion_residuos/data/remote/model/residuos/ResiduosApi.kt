package com.example.estacion_residuos.data.remote.model.residuos

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.Response
interface ResiduosApi {
    @POST("api/residuo/reclamar/")
    suspend fun reclamarResiduo(
        @Body body: ReclamarResiduoRequest
    ): Response<ReclamarResiduoResponse>

    @GET("api/residuos/")
    suspend fun getResumenGlobal(): List<ResiduoCantidad>

    @GET("api/residuos/{id_usuario}")
    suspend fun getResumenUsuario(
        @Path("id_usuario") idUsuario: Long
    ): List<ResiduoCantidad>
}
