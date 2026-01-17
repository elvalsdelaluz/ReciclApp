package com.example.estacion_residuos.ui.viewModels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.repository.ResiduosRepository
import kotlinx.coroutines.launch

class ScannerViewModel(
    private val residuosRepository: ResiduosRepository = ResiduosRepository()
) : ViewModel() {

    private val _qrResult = MutableLiveData<String?>()
    val qrResult: LiveData<String?> = _qrResult

    private val _hasPermission = MutableLiveData(false)
    val hasPermission: LiveData<Boolean> = _hasPermission

    private val _reclamoExitoso = MutableLiveData<Boolean>()
    val reclamoExitoso: LiveData<Boolean> = _reclamoExitoso

    private var scanned = false

    fun onQrDetected(result: String) {
        if (!scanned) {
            scanned = true
            _qrResult.value = result
        }
    }

    fun resetScanner() {
        scanned = false
        _qrResult.value = null
    }

    fun onPermissionGranted() {
        _hasPermission.value = true
    }

    fun reclamarResiduo(idResiduo: String) {
        viewModelScope.launch {
            try {
                residuosRepository.reclamarResiduo(idResiduo)
                _reclamoExitoso.postValue(true)
            } catch (e: Exception) {
                _reclamoExitoso.postValue(false)
            }
        }
    }
}
