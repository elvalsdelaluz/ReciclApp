package com.example.estacion_residuos.ui.auth

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.estacion_residuos.repository.AuthRepository
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.exception.AuthException
class AuthViewModel : ViewModel() {
    private val authRepository = AuthRepository()
    private val _loginState = MutableLiveData<LoginState>()
    val loginState: LiveData<LoginState> = _loginState


    fun login(username: String, password: String) {

        viewModelScope.launch {
            _loginState.value = LoginState.Loading
            try {
                val tokens = authRepository.login(username, password)
                _loginState.value = LoginState.Success(
                    tokens.access,
                    tokens.refresh
                )
            } catch (e: AuthException) {
                _loginState.value = when (e) {
                    AuthException.InvalidCredentials ->
                        LoginState.Error("Usuario o contraseña incorrectos")
                    AuthException.NetworkError ->
                        LoginState.Error("No se pudo conectar con el servidor")
                    else ->
                        LoginState.Error("Error del servidor. Intente más tarde")
                }
            }
        }
    }



}
