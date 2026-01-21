package com.example.estacion_residuos.ui.fragments.listScans
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.liveData
import com.example.estacion_residuos.data.remote.model.residuos.ResiduoEscaneadoUi
import com.example.estacion_residuos.repository.ResiduoEscaneadoRepository
import com.example.estacion_residuos.repository.UserDataRepository
import com.example.estacion_residuos.ui.utils.toUi
import kotlinx.coroutines.flow.map
class ListScansViewModel(
    private val repository: ResiduoEscaneadoRepository,
    private val userRepo: UserDataRepository
) : ViewModel() {
    val escaneos: LiveData<List<ResiduoEscaneadoUi>> = liveData {
        val user = userRepo.userData()
        repository.obtenerEscaneosUsuario(user.id)
            .map { it.map { it.toUi() } }
            .asLiveData()
            .also { emitSource(it) }
    }

    fun getEscaneosUsuario(userId: Int): LiveData<List<ResiduoEscaneadoUi>> =
        repository.obtenerEscaneosUsuario(userId)
            .map { list -> list.map { it.toUi() } }
            .asLiveData()
}