package com.example.estacion_residuos.data.remote.model.residuos

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.Response
interface ResiduosApi {

    @POST("api/residuos/reclamar/")
    suspend fun reclamarResiduo(
        @Body body: ReclamarResiduoRequest
    ): Response<ReclamarResiduoResponse>

    // GLOBAL
    @GET("api/residuos/")
    suspend fun getResumenGlobal(): List<ResiduoCantidad>

    // POR USUARIO
    @GET("api/residuos/{id_usuario}")
    suspend fun getResumenUsuario(
        @Path("id_usuario") idUsuario: Long
    ): List<ResiduoCantidad>
}
