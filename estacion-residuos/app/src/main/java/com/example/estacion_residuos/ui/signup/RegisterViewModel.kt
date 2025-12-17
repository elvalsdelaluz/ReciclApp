package com.example.estacion_residuos.ui.signup

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.repository.AuthRepository
import com.example.estacion_residuos.ui.auth.LoginState
import kotlinx.coroutines.launch

class RegisterViewModel: ViewModel() {
    private val repository = AuthRepository()
    /*
    private val _loginState = MutableLiveData<LoginState>()
    val loginState: LiveData<LoginState> = _loginState

    fun signup(username: String, password: String) {
        _loginState.value = LoginState.Loading
        viewModelScope.launch {
            try {
                val response = repository.signup(username, password)
                if (response.isSuccessful && response.body() != null) {
                    val accessToken = response.body()!!.access
                    _loginState.value = LoginState.Success(accessToken)
                } else {
                     _loginState.value = LoginState.Error("Datos de usuario inválidos.")
                }
            } catch (e: Exception) {
                _loginState.value = LoginState.Error(e.message ?: "Error desconocido")
            }
        }
    }
    */

}