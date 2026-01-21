package com.example.estacion_residuos.ui.scanner

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.estacion_residuos.repository.ResiduoEscaneadoRepository
import com.example.estacion_residuos.repository.ResiduosRepository
import com.example.estacion_residuos.repository.UserDataRepository
import com.example.estacion_residuos.repository.UsuarioRepository

class ScannerViewModelFactory(
    private val residuosRepo: ResiduosRepository,
    private val escaneosRepo: ResiduoEscaneadoRepository,
    private val userRepo: UserDataRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ScannerViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ScannerViewModel(
                residuosRepo,
                escaneosRepo,
                userRepo
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
