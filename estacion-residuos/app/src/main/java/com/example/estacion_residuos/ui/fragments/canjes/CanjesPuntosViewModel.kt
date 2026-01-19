package com.example.estacion_residuos.ui.fragments.canjes

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.local.dto.CanjeConBeneficio
import com.example.estacion_residuos.repository.CanjeRepository
import com.example.estacion_residuos.ui.utils.DateTimeHelper
import com.example.estacion_residuos.ui.utils.Periodo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flatMapLatest

class CanjesPuntosViewModel (private val repository: CanjeRepository) : ViewModel() {

    /*
    private val _canjes = MutableLiveData<List<Canje>>()
    val canjes: LiveData<List<Canje>> = _canjes

     */
    private val dTHelper = DateTimeHelper()
    private val filtroPeriodo = MutableStateFlow<Periodo>(Periodo.HISTORICO)
    //val canjes: LiveData<List<CanjeConBeneficio>> = repository.getCanjesHistorico(1).asLiveData()
    val canjes: LiveData<List<CanjeConBeneficio>> = filtroPeriodo.flatMapLatest { periodo ->
        when (periodo){
            Periodo.HOY -> repository.getCanjesPorPeriodo(1, dTHelper.inicioHoy(), dTHelper.ahora())
            Periodo.SEMANA -> repository.getCanjesPorPeriodo(1, dTHelper.inicioSemana(), dTHelper.ahora())
            Periodo.MES -> repository.getCanjesPorPeriodo(1, dTHelper.inicioMes(), dTHelper.ahora())
            Periodo.HISTORICO -> repository.getCanjesHistorico(1)
        }
    }.asLiveData()

    fun cargarCanjesPorPeriodo(periodo: Periodo){
        filtroPeriodo.value = periodo
    }
    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    /*
    fun cargarCanjes(){
        viewModelScope.launch {
            try{
                //Acá llamamos a lo del repository
                _canjes.value = repository.getCanjesHistorico()
            } catch (e: Exception){
                _error.value = e.message
            }
        }
    }
     */

    /*
    fun cargarCanjesPorPeriodo(periodo: String){
        viewModelScope.launch {
            try {
                val filtrados = repository.getCanjesPorPeriodo(periodo)
                /*
                _canjes.value = filtrados

                 */
            } catch (e: Exception){
                _error.value = e.message
            }
        }
    }

     */
}

class CanjesPuntosViewModelFactory(private val repository: CanjeRepository) : ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CanjesPuntosViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CanjesPuntosViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown viewmodel class")
    }
}