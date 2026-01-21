package com.example.estacion_residuos.ui.fragments.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.repository.UserDataRepository
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    private val repository = UserDataRepository()

    private val _userDataState = MutableLiveData<UserDataState>()
    val userDataState: LiveData<UserDataState> = _userDataState

    fun loadUserData() {
        _userDataState.value = UserDataState.Loading

        viewModelScope.launch {
            try {
                val response = repository.userData()
                _userDataState.value = UserDataState.Success(response)
            } catch (e: Exception) {
                _userDataState.value =
                    UserDataState.Error(e.message ?: "Error al cargar usuario")
            }
        }
    }
}