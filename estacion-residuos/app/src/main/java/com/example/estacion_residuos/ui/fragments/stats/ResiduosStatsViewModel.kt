package com.example.estacion_residuos.ui.fragments.stats

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.local.dto.EstadisticaResiduo
import com.example.estacion_residuos.data.remote.model.residuoStat.ResiduoStat
import com.example.estacion_residuos.repository.ResiduoStatRepository
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.ZoneId

class ResiduosStatsViewModel (private val userId: Int, private val repository: ResiduoStatRepository): ViewModel() {

    private val _totalesTipoResiduo = MutableLiveData<List<ResiduoStat>>()
    val totalesTipoResiduo: LiveData<List<ResiduoStat>> = _totalesTipoResiduo
    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error
    private val _estadisticasMensuales = MutableLiveData<List<EstadisticaResiduo>>()
    val estadisticasMensuales: LiveData<List<EstadisticaResiduo>> = _estadisticasMensuales


    fun cargarPuntosStat(year: Int, month: Int){
        viewModelScope.launch {
            try {
                _totalesTipoResiduo.value = emptyList()
            } catch (e: Exception){
                _error.value = e.message
            }
        }
    }

    fun cargarPuntosPersonalStat(){
        viewModelScope.launch {
            _estadisticasMensuales.value = emptyList()
        }
    }

    fun cargarTiposResiduosPersonalStat(){
        viewModelScope.launch {
            try {
                _totalesTipoResiduo.value = repository.getTiposResiduosPorUsuario(userId)
            } catch (e: Exception){
                _error.value = e.message
            }
        }
    }

    fun cargarEstadisticasMensual(
        year: Int,
        month: Int
    ) {
        viewModelScope.launch {
            try {
                val (inicio, fin) = calcularRangoMes(year, month)
                repository.obtenerEstadisticaResiduosMensuales(userId, inicio, fin).collect { estadisticas -> _estadisticasMensuales.value = estadisticas }
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    /* -------- UTILS -------- */

    private fun calcularRangoMes(year: Int, month: Int): Pair<Long, Long> {
        val zone = ZoneId.systemDefault()

        val inicio = LocalDate.of(year, month, 1)
            .atStartOfDay(zone)
            .toInstant()
            .toEpochMilli()

        val fin = LocalDate.of(year, month, 1)
            .plusMonths(1)
            .atStartOfDay(zone)
            .toInstant()
            .toEpochMilli() - 1

        return inicio to fin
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