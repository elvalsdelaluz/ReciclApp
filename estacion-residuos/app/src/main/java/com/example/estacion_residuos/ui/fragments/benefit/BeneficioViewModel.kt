package com.example.estacion_residuos.ui.fragments.benefit;

import android.R
import com.example.estacion_residuos.repository.BeneficioRepository;
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.local.entities.Beneficio
import kotlinx.coroutines.launch

class BeneficioViewModel(private val repository: BeneficioRepository): ViewModel(){
    val listaBeneficios: LiveData<List<Beneficio>> = repository.getBeneficiosDisponibles().asLiveData()

    fun realizarCanje(beneficio: Beneficio){
        viewModelScope.launch {
            //Lógica para cuando el usuario confirme
        }
    }
}

class BeneficioViewModelFactory(private val repository: BeneficioRepository) : ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BeneficioViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return BeneficioViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown viewmodel class")
    }
}
