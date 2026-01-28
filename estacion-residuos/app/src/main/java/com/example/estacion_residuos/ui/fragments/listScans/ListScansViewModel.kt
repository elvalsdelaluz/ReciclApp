package com.example.estacion_residuos.ui.fragments.listScans
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.remote.model.residuos.ResiduoEscaneadoUi
import com.example.estacion_residuos.repository.QuizRepository
import com.example.estacion_residuos.repository.ResiduoEscaneadoRepository
import com.example.estacion_residuos.ui.utils.toUi
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
class ListScansViewModel(
    private val escaneosRepo: ResiduoEscaneadoRepository,
    private val quizRepo: QuizRepository
) : ViewModel() {

    private val _escaneos = MutableLiveData<List<ResiduoEscaneadoUi>>()
    val escaneos: LiveData<List<ResiduoEscaneadoUi>> = _escaneos
    private var scansJob: Job? = null

    fun loadScans(userId: Int) {
        scansJob?.cancel()

        scansJob = viewModelScope.launch {
            escaneosRepo.obtenerEscaneosUsuario(userId)
                .map { scans ->
                    scans.map { scan ->
                        val estado = quizRepo.obtenerEstadoJuego(scan.id)
                        scan.toUi(estado)
                    }
                }
                .collect { _escaneos.value = it }
        }
    }
}
