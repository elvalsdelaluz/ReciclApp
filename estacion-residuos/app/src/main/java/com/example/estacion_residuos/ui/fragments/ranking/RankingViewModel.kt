package com.example.estacion_residuos.ui.fragments.ranking

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.models.TipoResiduo
import com.example.estacion_residuos.data.remote.model.ranking.Ranking
import com.example.estacion_residuos.data.remote.model.ranking.UserRanking
import com.example.estacion_residuos.repository.RankingRepository

class RankingViewModel : ViewModel(){
    private val repository = RankingRepository()
    private val _ranking = MutableLiveData<List<UserRanking>>()
    val ranking: LiveData<List<UserRanking>> = _ranking
    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading



    fun cargarRanking(semanal: Boolean, material: TipoResiduo?){
        _isLoading.value = true
        viewModelScope.launch {
            try {
                val materialString = material?.toString()
                if (semanal){
                    _ranking.value = repository.getRankingSemanal(materialString)
                } else
                    _ranking.value = repository.getRankingHistorico(materialString)
            } catch (e: Exception){
                _error.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }

}