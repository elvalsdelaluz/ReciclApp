package com.example.estacion_residuos.ui.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.estacion_residuos.repository.PreguntaRepository
import com.example.estacion_residuos.repository.QuizRepository

class QuizViewModelFactory(
    private val preguntaRepo: PreguntaRepository,
    private val juegoRepo: QuizRepository,
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(QuizViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return QuizViewModel(preguntaRepo, juegoRepo) as T
        }
        throw IllegalArgumentException("Unknown ViewModel")
    }
}

