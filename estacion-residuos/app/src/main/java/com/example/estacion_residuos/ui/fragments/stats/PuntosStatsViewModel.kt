package com.example.estacion_residuos.ui.fragments.stats

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.local.dto.EstadisticaPuntosPorOrigen
import com.example.estacion_residuos.data.local.dto.EstadisticaResiduo
import com.example.estacion_residuos.repository.PuntosStatsRepository
import com.example.estacion_residuos.ui.utils.DatePickerHelper
import com.example.estacion_residuos.ui.utils.DateTimeHelper
import kotlinx.coroutines.launch
import java.time.Year

class PuntosStatsViewModel (private val userId: Int, private val repository: PuntosStatsRepository): ViewModel(){
    val puntosPorMaterialHistorico = repository.obtenerHistoricoPuntosPorOrigen(userId).asLiveData()

    private val _puntosPorPeriodoSeleccionado = MutableLiveData<List<EstadisticaPuntosPorOrigen>>()
    val puntosPorPeriodoSeleccionado: LiveData<List<EstadisticaPuntosPorOrigen>> = _puntosPorPeriodoSeleccionado
    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error


    init {
        val (year, month) = DatePickerHelper.obtenerFechaActual()
        val selectedYear = year
        val selectedMonth = month
        cargarDatosPorPeriodo(selectedYear, selectedMonth)
    }

    fun cargarDatosPorPeriodo(selectedYear: Int, selectedMonth: Int){
        viewModelScope.launch {
            try {
                val (inicio, fin) = DateTimeHelper.calcularRangoMes(selectedYear, selectedMonth)
                repository.obtenerEstadisticaPuntosPorOrigenPeriodoMensual(userId, inicio, fin)
                    .collect { estadisticas -> _puntosPorPeriodoSeleccionado.value = estadisticas }
            } catch (e: Exception){
                _error.value = e.message
            }
        }

    }
}

class PuntosStatsViewModelFactory(private val userId: Int, private val repository: PuntosStatsRepository) : ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PuntosStatsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PuntosStatsViewModel(userId, repository) as T
        }
        throw IllegalArgumentException("Unknown viewmodel class")
    }
}