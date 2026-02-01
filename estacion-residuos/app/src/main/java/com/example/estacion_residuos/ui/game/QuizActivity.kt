package com.example.estacion_residuos.ui.game

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.estacion_residuos.EstacionReciclajeApplication
import com.example.estacion_residuos.R
import com.example.estacion_residuos.data.session.SessionManager
import com.example.estacion_residuos.repository.BosqueRepository
import com.example.estacion_residuos.repository.PreguntaRepository
import com.example.estacion_residuos.repository.QuizRepository
import com.example.estacion_residuos.repository.UsuarioRepository

class QuizViewModelFactory(
    private val preguntaRepo: PreguntaRepository,
    private val juegoRepo: QuizRepository,
    private val usuarioRepo: UsuarioRepository,    // Nuevo parámetro
    private val bosqueRepo: BosqueRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(QuizViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return QuizViewModel(preguntaRepo, juegoRepo, usuarioRepo, bosqueRepo) as T
        }
        throw IllegalArgumentException("Unknown ViewModel")
    }
}

class QuizActivity : AppCompatActivity(R.layout.activity_quiz) {

    private val viewModel: QuizViewModel by viewModels {
        val app = application as EstacionReciclajeApplication
        QuizViewModelFactory(
            app.preguntaRepository,
            app.quizGameRepository,
            app.usuarioRepository,
            app.bosqueRepository
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val tipoResiduo = intent.getStringExtra("TIPO_RESIDUO")
            ?: return finish()

        val scanId = intent.getLongExtra("SCAN_ID", -1)
            .takeIf { it != -1L } ?: return finish()

        val userId = SessionManager.getUserId(this)
            ?: return finish()

        val tvPregunta = findViewById<TextView>(R.id.tvPregunta)

        viewModel.pregunta.observe(this) {
            tvPregunta.text = it.pregunta
        }

        viewModel.juegoFinalizado.observe(this) {
            if (it) {
                setResult(RESULT_OK)
                finish()
            }
        }

        viewModel.iniciarJuego(userId, scanId, tipoResiduo)

        findViewById<Button>(R.id.btnVerdadero)
            .setOnClickListener { viewModel.responder(true) }

        findViewById<Button>(R.id.btnFalso)
            .setOnClickListener { viewModel.responder(false) }
    }
}