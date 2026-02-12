package com.example.estacion_residuos.ui.game

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.local.entities.Pregunta
import com.example.estacion_residuos.data.local.entities.Usuario
import com.example.estacion_residuos.data.models.EstadoJuego
import com.example.estacion_residuos.repository.BosqueRepository
import com.example.estacion_residuos.repository.PreguntaRepository
import com.example.estacion_residuos.repository.QuizRepository
import com.example.estacion_residuos.repository.UsuarioRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
class QuizViewModel(
    private val preguntaRepo: PreguntaRepository,
    private val juegoRepo: QuizRepository,
    private val usuarioRepo: UsuarioRepository,
    private val bosqueRepository: BosqueRepository
) : ViewModel() {

    private val _pregunta = MutableLiveData<Pregunta>()
    val pregunta: LiveData<Pregunta> = _pregunta
    private val _juegoFinalizado = MutableLiveData<Boolean>()
    val juegoFinalizado: LiveData<Boolean> = _juegoFinalizado

    private var userId: Int = -1
    private var scanId: Long = -1

    fun iniciarJuego(userId: Int, scanId: Long, tipoResiduo: String) {
        this.userId = userId
        this.scanId = scanId

        viewModelScope.launch {
            val pregunta = preguntaRepo.obtenerPregunta(tipoResiduo)
            _pregunta.postValue(pregunta)
        }
    }

    fun responder(respuestaUsuario: Boolean) {
        val p = _pregunta.value ?: return

        viewModelScope.launch(Dispatchers.IO) {
            val estado = if (respuestaUsuario == p.opcionCorrecta) {
                EstadoJuego.CORRECTA
            } else {
                EstadoJuego.INCORRECTA
            }

            guardarResultado(p, estado)

            if (estado == EstadoJuego.CORRECTA) {
                //Cambio de estado del bosque
                bosqueRepository.actualizarNivelBosque(userId)
            }
            _juegoFinalizado.postValue(true)
        }
    }

    private suspend fun guardarResultado(
        pregunta: Pregunta,
        estado: EstadoJuego
    ) {
        juegoRepo.guardarJuego(
            userId = userId,
            scanId = scanId,
            preguntaId = pregunta.id,
            estado = estado
        )
    }
}
