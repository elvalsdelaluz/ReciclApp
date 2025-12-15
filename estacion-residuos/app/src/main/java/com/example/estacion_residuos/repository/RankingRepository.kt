package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.remote.model.ranking.Ranking


interface RankingRepository {
    suspend fun obtenerTop10(): List<Ranking>
}