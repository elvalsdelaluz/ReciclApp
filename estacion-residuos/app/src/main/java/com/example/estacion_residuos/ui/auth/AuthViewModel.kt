package com.example.estacion_residuos.ui.auth

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.estacion_residuos.repository.AuthRepository
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.exception.AuthException
import com.example.estacion_residuos.data.exception.SignupException

class AuthViewModel : ViewModel() {
    private val authRepository = AuthRepository()
    private val _loginState = MutableLiveData<LoginState>()
    val loginState: LiveData<LoginState> = _loginState
    private val _signupState = MutableLiveData<LoginState>()
    val signupState: LiveData<LoginState> = _signupState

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
                val message = when (e) {
                    AuthException.InvalidCredentials ->
                        "Usuario o contraseña incorrectos"
                    AuthException.NetworkError ->
                        "No se pudo conectar con el servidor"
                    AuthException.ServerError ->
                        "Error del servidor. Intente más tarde"
                }
                _loginState.value = LoginState.Error(message)
            }
        }
    }

    fun signup(username: String, password: String) {
        viewModelScope.launch {
            _signupState.value = LoginState.Loading

            try {
                val tokens = authRepository.signup(username, password)

                _signupState.value = LoginState.Success(
                    tokens.access,
                    tokens.refresh
                )

            } catch (e: SignupException) {
                _signupState.value = when (e) {
                    SignupException.UserAlreadyExists ->
                        LoginState.Error("El usuario ya existe")

                    SignupException.NetworkError ->
                        LoginState.Error("No se pudo conectar con el servidor")

                    else ->
                        LoginState.Error("Error al registrarse")
                }
            }
        }
    }


}
