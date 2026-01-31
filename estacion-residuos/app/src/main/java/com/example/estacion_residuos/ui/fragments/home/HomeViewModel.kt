package com.example.estacion_residuos.ui.fragments.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.repository.UsuarioRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class HomeViewModel(
    usuarioRepo: UsuarioRepository,
    userId: Int
) : ViewModel() {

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
