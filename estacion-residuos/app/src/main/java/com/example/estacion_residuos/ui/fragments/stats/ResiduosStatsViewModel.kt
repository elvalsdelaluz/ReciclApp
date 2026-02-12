package com.example.estacion_residuos.ui.fragments.stats

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.local.dto.EstadisticaResiduo
import com.example.estacion_residuos.data.remote.model.residuoStat.ResiduoStat
import com.example.estacion_residuos.repository.ResiduoStatRepository
import com.example.estacion_residuos.ui.utils.DatePickerHelper
import com.example.estacion_residuos.ui.utils.DateTimeHelper
import kotlinx.coroutines.launch

class ResiduosStatsViewModel (private val userId: Int, private val repository: ResiduoStatRepository): ViewModel() {

    private val _totalesTipoResiduo = MutableLiveData<List<ResiduoStat>>()
    val totalesTipoResiduo: LiveData<List<ResiduoStat>> = _totalesTipoResiduo
    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    private val _estadisticasMensuales = MutableLiveData<List<EstadisticaResiduo>>()
    val estadisticasMensuales: LiveData<List<EstadisticaResiduo>> = _estadisticasMensuales

    init {
        val (year, month) = DatePickerHelper.obtenerFechaActual()
        val selectedYear = year
        val selectedMonth = month
        cargarEstadisticasMensual(selectedYear, selectedMonth)
    }

    fun cargarTiposResiduosPersonalStat(){
        _isLoading.value = true
        viewModelScope.launch {
            try {
                _totalesTipoResiduo.value = repository.getTiposResiduosPorUsuario(userId)
            } catch (e: Exception){
                _error.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun cargarEstadisticasMensual(
        year: Int,
        month: Int
    ) {
        viewModelScope.launch {
            try {
                val (inicio, fin) = DateTimeHelper.calcularRangoMes(year, month)
                repository.obtenerEstadisticaResiduosMensuales(userId, inicio, fin)
                    .collect { estadisticas -> _estadisticasMensuales.value = estadisticas }
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }
}

class ResiduosStatsViewModelFactory(private val userId: Int, private val residuosRepository: ResiduoStatRepository) : ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ResiduosStatsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ResiduosStatsViewModel(userId, residuosRepository) as T
        }
        throw IllegalArgumentException("Unknown viewmodel class")
    }
}