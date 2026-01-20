package com.example.estacion_residuos.ui.fragments.listScans

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.remote.model.residuos.ResiduoCantidad
import com.example.estacion_residuos.repository.ResiduosRepository
import kotlinx.coroutines.launch

class ListScansViewModel(
    private val repo: ResiduosRepository = ResiduosRepository()
) : ViewModel() {

    private val _resumen = MutableLiveData<List<ResiduoCantidad>>()
    val resumen: LiveData<List<ResiduoCantidad>> = _resumen

    fun cargarResumenGlobal() {
        viewModelScope.launch {
            _resumen.value = repo.obtenerResumenGlobal()
        }
    }

    fun cargarResumenUsuario(idUsuario: Long) {
        viewModelScope.launch {
            _resumen.value = repo.obtenerResumenUsuario(idUsuario)
        }
    }
}