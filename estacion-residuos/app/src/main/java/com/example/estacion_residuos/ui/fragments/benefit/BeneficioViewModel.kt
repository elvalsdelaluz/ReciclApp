package com.example.estacion_residuos.ui.fragments.benefit;

import android.R
import com.example.estacion_residuos.repository.BeneficioRepository;
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.estacion_residuos.data.local.entities.Beneficio

class BeneficioViewModel(private val repository: BeneficioRepository): ViewModel(){
    val listaBeneficios = MutableLiveData<List<Beneficio>>()

    init {
        cargarBeneficios()
    }

    private fun cargarBeneficios(){
        val mockData = listOf(
            Beneficio(
                1,
                "Café con leche",
                "30% descuento",
                50
            ),
            Beneficio(2, "Cuaderno", "", 100),
            Beneficio(3, "Muffin chocolate", "15% descuento", 40),
            Beneficio(4, "Té verde", "2x1", 30)
        )
        listaBeneficios.value = mockData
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
