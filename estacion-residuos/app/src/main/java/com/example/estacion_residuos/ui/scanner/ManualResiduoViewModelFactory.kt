package com.example.estacion_residuos.ui.scanner

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.estacion_residuos.repository.ReporteResiduoRepository

class ManualResiduoViewModelFactory(
    private val reporteResiduoRepository: ReporteResiduoRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ManualResiduoViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ManualResiduoViewModel(reporteResiduoRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}