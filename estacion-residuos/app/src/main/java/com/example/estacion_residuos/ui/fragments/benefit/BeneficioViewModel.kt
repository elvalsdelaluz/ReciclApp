package com.example.estacion_residuos.ui.fragments.benefit;

import android.R
import com.example.estacion_residuos.repository.BeneficioRepository;
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.exception.BeneficioException
import com.example.estacion_residuos.data.local.entities.Beneficio
import com.example.estacion_residuos.repository.CanjeRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class BeneficioViewModel(private val userId: Int, private val repository: BeneficioRepository, private val canjeRepository: CanjeRepository): ViewModel(){
    val listaBeneficios: LiveData<List<Beneficio>> = repository.getBeneficiosDisponibles().asLiveData()
    private val _estadoCanje = MutableLiveData<Result<Unit>>()
    val estadoCanje: LiveData<Result<Unit>> = _estadoCanje
    fun realizarCanje(beneficio: Beneficio, email: String){
        viewModelScope.launch {
            try{
                val result = withContext(Dispatchers.IO){
                    canjeRepository.realizarCanje(userId, email, beneficio)
                }
                _estadoCanje.value = result
            } catch (e: BeneficioException){
                _estadoCanje.value = Result.failure(e)
            }

        }
    }
}

class BeneficioViewModelFactory(private val userId: Int, private val repository: BeneficioRepository, private val canjeRepository: CanjeRepository) : ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BeneficioViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return BeneficioViewModel(userId, repository, canjeRepository) as T
        }
        throw IllegalArgumentException("Unknown viewmodel class")
    }
}
