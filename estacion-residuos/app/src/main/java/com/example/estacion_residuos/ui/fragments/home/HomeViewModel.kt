package com.example.estacion_residuos.ui.fragments.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.local.dto.ScanPendiente
import com.example.estacion_residuos.repository.BosqueRepository
import com.example.estacion_residuos.repository.QuizRepository
import com.example.estacion_residuos.repository.UsuarioRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
class HomeViewModel(
    private val bosqueRepo: BosqueRepository,
    private val quizRepo: QuizRepository,
    private val usuarioRepo: UsuarioRepository,
    private val userId: Int
) : ViewModel() {
    private val _estadoBosque = MutableLiveData<Int?>()
    val estadoBosque: LiveData<Int?> = _estadoBosque
    private val _bosqueClickeable = MutableLiveData<Boolean>()
    val bosqueClickeable: LiveData<Boolean> = _bosqueClickeable
    private val _navegarAPregunta = MutableLiveData<NavegacionQuiz?>()
    val navegarAPregunta: LiveData<NavegacionQuiz?> = _navegarAPregunta
    private var scanPendiente: ScanPendiente? = null  //Pregunta pendiente

    fun cargarEstado() {
        viewModelScope.launch {
            // 1. Obtengo los datos (Uso safe call y manejo de nulos)
            val usuario = usuarioRepo.getUsuarioById(userId) ?: return@launch
            val estadoActual = bosqueRepo.obtenerEstado(userId)

            // 2. Muestro el estado inicial
            _estadoBosque.value = estadoActual

            // 3. CALCULO LA DEGRADACION
            // Aquí pasamos la fecha real del usuario
            val nivelDestino = bosqueRepo.obtenerNivelDegradado(usuario.fechaUltimoEscaneo, estadoActual)

            // 4. Lógica de animación secuencial
            if (nivelDestino < estadoActual) {
                // Actualizamos la fecha de escaneo a "ahora" inmediatamente.
                // Esto es para que cuando vuelve a entrar a la app no se vuelva a degradar de nuevo
                usuarioRepo.updateFechaEscaneo(userId, System.currentTimeMillis())

                delay(1200)

                var nivelAnimado = estadoActual
                while (nivelAnimado > nivelDestino) {
                    nivelAnimado--
                    _estadoBosque.value = nivelAnimado
                    delay(800)
                }
                // IMPORTANTE: Guardamos el nivel al que bajó el bosque en la BD
                // Necesitamos un método que guarde el nivel específico (paso 2 abajo)
                bosqueRepo.guardarNivelEspecifico(userId, nivelDestino)
            }

            // 5. Verificamos escaneos pendientes para el parpadeo
            scanPendiente = quizRepo.obtenerScanPendiente(userId)
            _bosqueClickeable.value = scanPendiente != null && estadoActual < BosqueRepository.ESTADO_FINAL
        }
    }
    fun onBosqueClick() {
        scanPendiente?.let {
            _navegarAPregunta.value = NavegacionQuiz(scanId=it.scanId, tipoResiduo=it.tipoResiduo)
        }
    }
    fun onNavegacionConsumida() {
        _navegarAPregunta.value = null
        //Para que desaparezca el parpadeo
        _bosqueClickeable.value = false
    }
    val userUiState: StateFlow<HomeUserUiState> =
        usuarioRepo.observeUsuario(userId)
            .filterNotNull()
            .map { usuario ->
                HomeUserUiState(saludo = "Hola, ${usuario.username}", puntos = usuario.puntos)
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = HomeUserUiState()
            )
}
