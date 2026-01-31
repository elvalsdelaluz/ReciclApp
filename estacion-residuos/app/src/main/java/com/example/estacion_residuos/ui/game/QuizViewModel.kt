package com.example.estacion_residuos.ui.game

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.local.entities.Pregunta
import com.example.estacion_residuos.repository.PreguntaRepository
import com.example.estacion_residuos.repository.QuizRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class QuizViewModel(
    private val preguntaRepo: PreguntaRepository,
    private val juegoRepo: QuizRepository,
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
        val esCorrecta = respuestaUsuario == p.opcionCorrecta
        viewModelScope.launch(Dispatchers.IO) { guardarResultado(p, esCorrecta) }
       _juegoFinalizado.postValue(true)
    }

    private suspend fun guardarResultado(
        pregunta: Pregunta,
        esCorrecta: Boolean
    ) {
        juegoRepo.guardarJuego(
            userId = userId,
            scanId = scanId,
            preguntaId = pregunta.id,
            correcta = esCorrecta
        )
    }
}