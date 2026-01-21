package com.example.estacion_residuos.ui.scanner
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.local.entities.ResiduoEscaneado
import com.example.estacion_residuos.repository.ResiduoEscaneadoRepository
import com.example.estacion_residuos.repository.ResiduosRepository
import com.example.estacion_residuos.repository.UserDataRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.Date

class ScannerViewModel(
    private val residuosRepo: ResiduosRepository,
    private val escaneosRepo: ResiduoEscaneadoRepository,
    private val userRepo: UserDataRepository
) : ViewModel() {

    private val _qrResult = MutableLiveData<String?>()
    val qrResult: LiveData<String?> = _qrResult

    private val _hasPermission = MutableLiveData(false)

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
        tipo: String,
        puntos: Int
    ) {
        viewModelScope.launch {
            val user = userRepo.userData()
            try {
                residuosRepo.reclamarResiduo(idResiduo)
                val residuoEscaneado = ResiduoEscaneado(userId = user.id, residuoApiId = idResiduo, tipo = tipo, puntos = puntos, fecha = System.currentTimeMillis())
                withContext(Dispatchers.IO) {
                    escaneosRepo.guardarEscaneo(residuoEscaneado)
                }
                _reclamoExitoso.postValue(true)
            } catch (e: Exception) {
                _reclamoExitoso.postValue(false)
            }
        }
    }
}