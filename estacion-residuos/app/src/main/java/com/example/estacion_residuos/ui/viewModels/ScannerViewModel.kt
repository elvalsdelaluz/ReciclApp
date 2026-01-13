package com.example.estacion_residuos.ui.viewModels

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.remote.RetrofitClient.residuosApi
import com.example.estacion_residuos.data.remote.model.residuos.ReclamarResiduoRequest
import com.example.estacion_residuos.repository.ResiduosRepository
import kotlinx.coroutines.launch
class ScannerViewModel(
    private val residuosRepository: ResiduosRepository = ResiduosRepository()
) : ViewModel() {

    private val _qrResult = MutableLiveData<String?>()
    val qrResult: LiveData<String?> = _qrResult

    private val _hasPermission = MutableLiveData(false)
    val hasPermission: LiveData<Boolean> = _hasPermission

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error
    private val _reclamoExitoso = MutableLiveData<Boolean>()
    val reclamoExitoso: LiveData<Boolean> = _reclamoExitoso
    private var scanned = false

    fun onQrDetected(result: String) {
        if (!scanned) {
            scanned = true
            _qrResult.value = result
        }
    }

    fun onPermissionGranted() {
        _hasPermission.value = true
    }


    fun reclamarResiduo(idResiduo: String) {
        viewModelScope.launch {
            try {
                val response = residuosApi.reclamarResiduo(
                    ReclamarResiduoRequest(idResiduo)
                )

                if (response.isSuccessful) {
                    val body = response.body()

                    if (body?.success == true) {
                        _reclamoExitoso.postValue(true)
                    } else {
                        _error.postValue(
                            body?.message ?: "Respuesta inválida del servidor"
                        )
                        _reclamoExitoso.postValue(false)
                    }
                } else {
                    // Error HTTP real
                    val errorMsg = response.errorBody()?.string()
                    _error.postValue(
                        errorMsg ?: "Error ${response.code()}"
                    )
                    _reclamoExitoso.postValue(false)
                }

            } catch (e: Exception) {
                _error.postValue(e.localizedMessage ?: "Error de red")
                _reclamoExitoso.postValue(false)
            }
        }
    }

}


   /* suspend fun reclamarResiduo(idResiduo: String): Boolean {
        try {
            val response = residuosApi.reclamarResiduo(
                ReclamarResiduoRequest(idResiduo)
            )
            if (!response.success) {
                throw Exception(response.message)
            }
            return true
        } catch (e: retrofit2.HttpException) {
            val errorBody = e.response()?.errorBody()?.string()
            Log.e("POST_RECLAMO", "HTTP ${e.code()} → $errorBody")
            throw e
        }
    }
    */

