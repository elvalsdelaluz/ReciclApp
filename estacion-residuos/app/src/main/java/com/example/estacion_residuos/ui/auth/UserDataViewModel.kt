package com.example.estacion_residuos.ui.auth

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.exception.UserDataException
import com.example.estacion_residuos.repository.UserDataRepository
import com.example.estacion_residuos.repository.UsuarioRepository
import kotlinx.coroutines.launch

class UserDataViewModel(private val usuarioRepository: UsuarioRepository,
                        private val userDataRepository: UserDataRepository
) : ViewModel() {
    //Recupero los datos del usuario y guardo los datos en las SHARED PREFERENCE
    private val _userDataState = MutableLiveData<UserDataState>()
    val userDataState: LiveData <UserDataState> = _userDataState

    fun userData() {
        _userDataState.value = UserDataState.Loading

        viewModelScope.launch {
            try {
                val user = userDataRepository.userData()
                saveUserInRoom(id = user.id, username = user.username)
                // Notifico a la UI
                _userDataState.value =
                    UserDataState.Success(user.username, user.id)

            } catch (e: UserDataException) {
                _userDataState.value = when (e) {
                    UserDataException.Unauthorized ->
                        UserDataState.Error("Tu sesión expiró")

                    UserDataException.NetworkError ->
                        UserDataState.Error("No hay conexión con el servidor")

                    UserDataException.ServerError ->
                        UserDataState.Error("Error del servidor")

                    else ->
                        UserDataState.Error("Error desconocido")
                }
            }
        }
    }

    fun saveUserInRoom(id: Int, username: String) {
        viewModelScope.launch {
            usuarioRepository.insertToRoom(id, username)
        }
    }
}