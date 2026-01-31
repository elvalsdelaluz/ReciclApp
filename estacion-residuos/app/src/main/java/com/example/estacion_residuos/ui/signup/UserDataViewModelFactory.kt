package com.example.estacion_residuos.ui.signup

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.estacion_residuos.data.remote.RetrofitClient
import com.example.estacion_residuos.repository.UserDataRepository
import com.example.estacion_residuos.repository.UsuarioRepository
import com.example.estacion_residuos.ui.auth.UserDataViewModel
class UserDataViewModelFactory(
    private val usuarioRepository: UsuarioRepository,
    private val userDataRepository: UserDataRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(UserDataViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return UserDataViewModel(
                usuarioRepository,
                userDataRepository
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
