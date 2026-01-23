package com.example.estacion_residuos.ui.fragments.listScans
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.remote.model.residuos.ResiduoEscaneadoUi
import com.example.estacion_residuos.repository.ResiduoEscaneadoRepository
import com.example.estacion_residuos.repository.UserDataRepository
import com.example.estacion_residuos.ui.utils.toUi
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
class ListScansViewModel(
    private val repository: ResiduoEscaneadoRepository
) : ViewModel() {

    private val _escaneos = MutableLiveData<List<ResiduoEscaneadoUi>>()
    val escaneos: LiveData<List<ResiduoEscaneadoUi>> = _escaneos

    fun loadScans(userId: Int) {
        viewModelScope.launch {
            repository.obtenerEscaneosUsuario(userId)
                .map { list -> list.map { it.toUi() } }
                .collect { escaneosUi ->
                    _escaneos.value = escaneosUi
                }
        }
    }
}
