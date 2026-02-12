package com.example.estacion_residuos.ui.scanner
import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.models.TipoResiduo
import com.example.estacion_residuos.repository.ResiduoEscaneadoRepository
import com.example.estacion_residuos.repository.ResiduosRepository
import com.example.estacion_residuos.repository.UsuarioRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ScannerViewModel(
    private val residuosRepo: ResiduosRepository, // API
    private val escaneosRepo: ResiduoEscaneadoRepository, //ROOM
    private val usuarioRepo: UsuarioRepository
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
        userId: Int,
        idResiduo: String,
        tipo: TipoResiduo,
        puntos: Int
    ) {
        viewModelScope.launch {
            try {
                residuosRepo.reclamarResiduo(idResiduo)
                withContext(Dispatchers.IO) {
                    escaneosRepo.guardarEscaneo(
                        userId = userId,
                        residuoApiId = idResiduo,
                        tipo = tipo,
                        puntos = puntos
                    )
                    //Sumamos los puntos
                    usuarioRepo.addPoints(userId, puntos)
                    // Actualizamos la fecha para que el bosque sepa que hoy reciclamos.
                    usuarioRepo.updateFechaEscaneo(userId, System.currentTimeMillis())
                }
                _reclamoExitoso.postValue(true)
            } catch (e: Exception) {
                _reclamoExitoso.postValue(false)
            }
        }
    }
}