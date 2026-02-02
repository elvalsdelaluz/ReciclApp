package com.example.estacion_residuos.repository

import android.util.Log
import com.example.estacion_residuos.data.remote.RetrofitClient
import com.example.estacion_residuos.data.remote.model.ranking.Ranking
import com.example.estacion_residuos.data.remote.model.ranking.RankingApi
import com.example.estacion_residuos.data.models.TipoResiduo
import com.example.estacion_residuos.data.remote.model.ranking.UserRanking


class RankingRepository(private val rankingApi: RankingApi = RetrofitClient.rankingApi) {

    suspend fun getRankingSemanal(tipoResiduo: String?): List<UserRanking>{
        return rankingApi.getRankingSemanal( tipoResiduo)
    }

    suspend fun getRankingHistorico(tipoResiduo: String?): List<UserRanking>{
        return rankingApi.getRankingGeneral(tipoResiduo)
    }

}