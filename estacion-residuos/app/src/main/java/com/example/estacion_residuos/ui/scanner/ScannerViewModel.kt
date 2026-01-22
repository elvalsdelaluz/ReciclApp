package com.example.estacion_residuos.ui.scanner
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.models.TipoResiduo
import com.example.estacion_residuos.repository.ResiduoEscaneadoRepository
import com.example.estacion_residuos.repository.ResiduosRepository
import com.example.estacion_residuos.repository.UserDataRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ScannerViewModel(
    private val residuosRepo: ResiduosRepository,
    private val escaneosRepo: ResiduoEscaneadoRepository,
    private val userRepo: UserDataRepository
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

    fun reclamarResiduo(
        idResiduo: String,
        tipo: TipoResiduo,
        puntos: Int
    ) {
        viewModelScope.launch {
            val user = userRepo.userData()
            try {
                residuosRepo.reclamarResiduo(idResiduo)
                withContext(Dispatchers.IO) {
                    escaneosRepo.guardarEscaneo(
                        userId = user.id,
                        residuoApiId = idResiduo,
                        tipo = tipo,
                        puntos = puntos
                    )
                }
                _reclamoExitoso.postValue(true)
            } catch (e: Exception) {
                _reclamoExitoso.postValue(false)
            }
        }
    }
}