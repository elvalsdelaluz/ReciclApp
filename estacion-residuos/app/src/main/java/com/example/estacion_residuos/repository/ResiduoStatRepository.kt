package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.remote.RetrofitClient
import com.example.estacion_residuos.data.remote.model.residuoStat.ResiduoStat
import com.example.estacion_residuos.data.remote.model.residuoStat.ResiduoStatApi

class ResiduoStatRepository (private val residuoStatApi: ResiduoStatApi = RetrofitClient.residuoStatApi){
    suspend fun getTiposResiduosTotales(): List<ResiduoStat>{
        return residuoStatApi.getTiposResiduosTotales()
    }
}