package com.example.estacion_residuos.ui.auth

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.estacion_residuos.data.remote.model.auth.LoginResponse
import com.example.estacion_residuos.repository.AuthRepository

class AuthViewModel : ViewModel() {

    private val repository = AuthRepository()

    private val _loginResult = MutableLiveData<Resource<LoginResponse>>()
    val loginResult: LiveData<Resource<LoginResponse>> = _loginResult

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _loginResult.value = Resource.Loading()

            try {
                val response = repository.login(username, password)
                if (response.isSuccessful) {
                    _loginResult.value = Resource.Success(response.body()!!)
                } else {
                    _loginResult.value = Resource.Error("Error en login")
                }
            } catch (e: Exception) {
                _loginResult.value = Resource.Error(e.message ?: "Error")
            }
        }
    }
}
