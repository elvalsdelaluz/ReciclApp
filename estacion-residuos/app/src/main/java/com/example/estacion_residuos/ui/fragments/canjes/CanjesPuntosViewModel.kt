package com.example.estacion_residuos.ui.fragments.canjes

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.remote.model.canje.Canje
import com.example.estacion_residuos.repository.CanjeRepository

class CanjesPuntosViewModel : ViewModel() {
    private val repository = CanjeRepository()
    private val _canjes = MutableLiveData<List<Canje>>()
    val canjes: LiveData<List<Canje>> = _canjes
    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun cargarCanjes(){
        viewModelScope.launch {
            try{
                //Acá llamamos a lo del repository
                _canjes.value = repository.getCanjesHistorico()
            } catch (e: Exception){
                _error.value = e.message
            }
        }
    }
}