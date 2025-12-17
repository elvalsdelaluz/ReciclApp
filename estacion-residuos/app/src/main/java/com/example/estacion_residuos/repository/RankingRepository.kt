package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.remote.RetrofitClient
import com.example.estacion_residuos.data.remote.model.ranking.Ranking
import com.example.estacion_residuos.data.remote.model.ranking.RankingApi
import com.example.estacion_residuos.data.models.TipoResiduo
import com.example.estacion_residuos.data.remote.model.ranking.UserRanking


class RankingRepository(private val rankingApi: RankingApi = RetrofitClient.rankingApi) {
    suspend fun obtenerTop10General(): List<UserRanking>{
        return rankingApi.getRankingGeneral(TipoResiduo.PLASTICO.toString()); // NOTE: hay que cambiar esto
    }
}