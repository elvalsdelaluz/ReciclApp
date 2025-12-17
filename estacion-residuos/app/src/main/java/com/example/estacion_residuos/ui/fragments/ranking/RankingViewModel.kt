package com.example.estacion_residuos.ui.fragments.ranking

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.remote.model.ranking.Ranking
import com.example.estacion_residuos.data.remote.model.ranking.UserRanking
import com.example.estacion_residuos.repository.RankingRepository

class RankingViewModel : ViewModel() {
    private val repository = RankingRepository()
    private val _ranking = MutableLiveData<String>()
    val ranking: LiveData<String> = _ranking
    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun cargarRanking() {
        viewModelScope.launch {
            print("ESTOY EN Ranking VIEWMODEL C:")
            try {
                // SIMULACIÓN de la API
                val apiResponse = listOf(
                    listOf(
                        UserRanking("reciclador_pro", 1500),
                        UserRanking("eco_amigo", 1200)
                    )
                )

                // Normalmente usarías el primer elemento
                val top = apiResponse.first()

                // Convertimos a texto para la UI
                val texto = top.joinToString(separator = "\n") { user ->
                    "${user.username}: ${user.totalPuntos} pts"
                }

                _ranking.value = texto
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }
}