package com.example.estacion_residuos.data.remote.model.residuos

import com.example.estacion_residuos.data.models.ReporteResiduo
import okhttp3.Call
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.Response
import retrofit2.http.Multipart
import retrofit2.http.Part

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

    @Multipart
    @POST("reportes/clasificacion/")
    suspend fun enviarReporte(
        @Part imagen: MultipartBody.Part,
        @Part("tipo_sugerido") tipo: RequestBody,
        @Part("comentario") comentario: RequestBody,
        @Part("timestamp") timestamp: RequestBody
    ): Response<Unit>

}
