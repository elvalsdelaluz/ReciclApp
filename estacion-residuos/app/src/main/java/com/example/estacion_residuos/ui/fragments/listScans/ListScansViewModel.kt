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
    private val repository: ResiduoEscaneadoRepository,
    private val userRepo: UserDataRepository
) : ViewModel() {

    private val _escaneos = MutableLiveData<List<ResiduoEscaneadoUi>>()
    val escaneos: LiveData<List<ResiduoEscaneadoUi>> = _escaneos

    init {
        viewModelScope.launch {
            val userId = userRepo.userData().id
            repository.obtenerEscaneosUsuario(userId)
                .map { list -> list.map { it.toUi() } }
                .collect { _escaneos.value = it }
        }
    }
}
