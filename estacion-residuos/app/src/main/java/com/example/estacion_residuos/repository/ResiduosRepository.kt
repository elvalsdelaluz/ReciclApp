package com.example.estacion_residuos.repository

import android.util.Log
import com.example.estacion_residuos.data.remote.RetrofitClient
import com.example.estacion_residuos.data.remote.model.residuos.EscaneoResiduo
import com.example.estacion_residuos.data.remote.model.residuos.ReclamarResiduoRequest
import com.example.estacion_residuos.data.remote.model.residuos.ResiduoCantidad
import com.example.estacion_residuos.data.remote.model.residuos.ResiduoUsuarioDto
import com.example.estacion_residuos.data.remote.model.residuos.ResiduosApi
class ResiduosRepository(
    private val api: ResiduosApi = RetrofitClient.residuosApi
) {

    suspend fun reclamarResiduo(idResiduo: String) {
        val r = api.reclamarResiduo(ReclamarResiduoRequest(idResiduo))
        if (!r.isSuccessful) throw Exception(r.message())
    }

    suspend fun obtenerResumenGlobal(): List<ResiduoCantidad> =
        api.getResumenGlobal()

    suspend fun obtenerResumenUsuario(idUsuario: Long): List<ResiduoCantidad> =
        api.getResumenUsuario(idUsuario)
}
