package com.example.estacion_residuos.ui.game

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.local.entities.Pregunta
import com.example.estacion_residuos.data.local.entities.Usuario
import com.example.estacion_residuos.repository.PreguntaRepository
import com.example.estacion_residuos.repository.QuizRepository
import com.example.estacion_residuos.repository.UsuarioRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
class QuizViewModel(
    private val preguntaRepo: PreguntaRepository,
    private val juegoRepo: QuizRepository,
    private val usuarioRepo: UsuarioRepository    // << Agrega el repositorio usuario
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
            pregunta?.let { _pregunta.postValue(it) }
        }
    }
    fun responder(respuestaUsuario: Boolean) {
        val p = _pregunta.value ?: return

        viewModelScope.launch(Dispatchers.IO) {
            var usuario = usuarioRepo.getUsuarioById(userId)

            if (usuario == null) {
                usuarioRepo.insertar(
                    Usuario(
                        userId = userId,
                        username = "User$userId",
                        puntos = 0
                    )
                )
                usuario = usuarioRepo.getUsuarioById(userId)
                Log.d("USER_CREATED", usuario.toString())
            }
            juegoRepo.guardarJuego(
                userId = userId,
                scanId = scanId,
                preguntaId = p.id,
                correcta = (respuestaUsuario == p.opcionCorrecta)
            )
       _juegoFinalizado.postValue(true)
        }
    }
}
