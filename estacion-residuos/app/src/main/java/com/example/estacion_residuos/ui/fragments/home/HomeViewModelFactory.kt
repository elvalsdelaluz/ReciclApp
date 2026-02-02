package com.example.estacion_residuos.ui.fragments.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.estacion_residuos.repository.BosqueRepository
import com.example.estacion_residuos.repository.QuizRepository
import com.example.estacion_residuos.repository.UsuarioRepository

class HomeViewModelFactory(
    private val bosqueRepository : BosqueRepository,
    private val quizRepository : QuizRepository,
    private val usuarioRepo: UsuarioRepository,
    private val userId: Int
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            return HomeViewModel(bosqueRepository, quizRepository, usuarioRepo, userId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
