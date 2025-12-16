package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.remote.RetrofitClient
import com.example.estacion_residuos.data.remote.model.ranking.Ranking
import com.example.estacion_residuos.data.remote.model.ranking.RankingApi
import com.example.estacion_residuos.data.models.TipoResiduo


class RankingRepository(private val rankingApi: RankingApi = RetrofitClient.rankingApi) {
    suspend fun obtenerTop10General(): Ranking{
        return rankingApi.getRankingGeneral(TipoResiduo.PLASTICO); // NOTE: hay que cambiar esto
    }
}