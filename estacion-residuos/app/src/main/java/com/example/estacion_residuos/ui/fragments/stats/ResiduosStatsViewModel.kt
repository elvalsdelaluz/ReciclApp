package com.example.estacion_residuos.ui.fragments.stats

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.remote.model.residuoStat.ResiduoStat
import com.example.estacion_residuos.repository.ResiduoStatRepository
import kotlinx.coroutines.launch

class ResiduosStatsViewModel : ViewModel() {
    private val repository = ResiduoStatRepository()
    private val _totalesTipoResiduo = MutableLiveData<List<ResiduoStat>>()
    val totalesTipoResiduo: LiveData<List<ResiduoStat>> = _totalesTipoResiduo
    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun cargarTiposResiduosStat(){
        viewModelScope.launch {
            try {
                _totalesTipoResiduo.value = repository.getTiposResiduosTotales()
            } catch (e: Exception){
                _error.value = e.message
            }
        }
    }
}