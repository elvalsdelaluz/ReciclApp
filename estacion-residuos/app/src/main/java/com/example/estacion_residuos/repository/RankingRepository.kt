package com.example.estacion_residuos.repository

import android.util.Log
import com.example.estacion_residuos.data.remote.RetrofitClient
import com.example.estacion_residuos.data.remote.model.ranking.Ranking
import com.example.estacion_residuos.data.remote.model.ranking.RankingApi
import com.example.estacion_residuos.data.models.TipoResiduo
import com.example.estacion_residuos.data.remote.model.ranking.UserRanking


class RankingRepository(private val rankingApi: RankingApi = RetrofitClient.rankingApi) {
    suspend fun obtenerTop10General(): List<UserRanking>{
        return rankingApi.getRankingGeneral(null); // NOTE: hay que cambiar esto
    }


    suspend fun obtenerTop10SegunMaterial(tipoResiduo: String): List<UserRanking>{
        try{
            val validType = TipoResiduo.aValidType(tipoResiduo)
            if (validType){
                return rankingApi.getRankingGeneral(tipoResiduo)
            }
            return emptyList()
        } catch (e: Exception){
            Log.d("ERROR API", "${e.message}")
            throw Exception("Valor no válido. Intente nuevamente")
        }
    }


}