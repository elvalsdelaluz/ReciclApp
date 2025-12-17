package com.example.estacion_residuos.ui.fragments.ranking

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.models.TipoResiduo
import com.example.estacion_residuos.data.remote.model.ranking.Ranking
import com.example.estacion_residuos.data.remote.model.ranking.UserRanking
import com.example.estacion_residuos.repository.RankingRepository

class RankingViewModel : ViewModel() {
    private val repository = RankingRepository()
    private val _ranking = MutableLiveData<List<UserRanking>>()
    private val _materiales = MutableLiveData<List<String>>()
    val materiales: LiveData<List<String>> = _materiales
    val ranking: LiveData<List<UserRanking>> = _ranking
    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun cargarMateriales(){
        viewModelScope.launch {
            try{
                var tipo_residuos = TipoResiduo.entries.map { tipoResiduo -> tipoResiduo.toString()}
                _materiales.value = tipo_residuos + "TODO"
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    fun cargarRanking() {
        viewModelScope.launch {
            print("ESTOY EN Ranking VIEWMODEL C:")
            try {
                /* SIMULACIÓN de la API
                val apiResponse = listOf(
                    listOf(
                        UserRanking("reciclador_pro", 1500),
                        UserRanking("eco_amigo", 1200)
                    )
                )
                //val top = apiResponse.first()
                 */
                val apiResponse = repository.obtenerTop10General()

                _ranking.value = apiResponse
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }
}