package com.example.estacion_residuos.ui.auth

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.estacion_residuos.repository.AuthRepository
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope

class AuthViewModel : ViewModel() {
    private val repository = AuthRepository()
    private val _loginState = MutableLiveData<LoginState>()
    val loginState: LiveData<LoginState> = _loginState
    private val _signupState = MutableLiveData<LoginState>()
    val signupState: LiveData<LoginState> = _signupState

    fun login(username: String, password: String) {
        _loginState.value = LoginState.Loading

        viewModelScope.launch {
            print("ESTOY EN AUTHVIEWMODEL C:")
            try {
                val response = repository.login(username, password)
                if (response.isSuccessful && response.body() != null) {
                    val accessToken = response.body()!!.access
                    _loginState.value = LoginState.Success(accessToken)
                } else {
                    _loginState.value = LoginState.Error("Usuario o contraseña incorrectos")
                }
            } catch (e: Exception) {
                _loginState.value = LoginState.Error(e.message ?: "Error desconocido")
            }
        }
    }

    fun signup(username: String, password: String) {
        _signupState.value = LoginState.Loading

        viewModelScope.launch {
            try {
                val response = repository.signup(username, password)
                if (response.isSuccessful && response.body() != null) {
                    _signupState.value =
                        LoginState.Success(response.body()!!.access)
                } else {
                    _signupState.value =
                        LoginState.Error("Datos de usuario inválidos")
                }
            } catch (e: Exception) {
                _signupState.value =
                    LoginState.Error(e.message ?: "Error desconocido")
            }
        }
    }
}
