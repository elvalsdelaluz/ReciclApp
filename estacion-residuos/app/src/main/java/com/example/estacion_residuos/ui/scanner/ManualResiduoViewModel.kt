package com.example.estacion_residuos.ui.scanner

import android.net.Uri
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.local.entities.ReporteResiduo
import com.example.estacion_residuos.data.models.TipoResiduo
import com.example.estacion_residuos.repository.ReporteResiduoRepository
import kotlinx.coroutines.launch

class ManualResiduoViewModel(
    private val reporteResiduoRepository: ReporteResiduoRepository
) : ViewModel() {

    private val _uiState = MutableLiveData<ManualResiduoState>(ManualResiduoState.Idle)
    val uiState: LiveData<ManualResiduoState> = _uiState

    private var imageUri: String? = null
    private var categoria: TipoResiduo? = null
    private var comentario: String? = null
    private var qrRaw: String? = null

    fun onImageSelected(uri: Uri) {
        imageUri = uri.toString()
    }

    fun onCategoriaSelected(tipo: TipoResiduo) {
        categoria = tipo
    }

    fun onComentarioChanged(text: String) {
        comentario = text
    }

    fun setQrRaw(qr: String) {
        qrRaw = qr
    }

    fun onConfirmarClicked() {
        if (imageUri == null) {
            _uiState.value = ManualResiduoState.Error("Debes tomar una foto")
            return
        }
        if (categoria == null) {
            _uiState.value = ManualResiduoState.Error("Selecciona un tipo de residuo")
            return
        }
        val reporte = ReporteResiduo(
            categoria = categoria!!.name,
            comentario = comentario,
            imageUri = imageUri!!,
            fecha = System.currentTimeMillis()
        )
        guardarReporte(reporte)
    }

    private fun guardarReporte(reporte: ReporteResiduo) {
        viewModelScope.launch {
            _uiState.value = ManualResiduoState.Loading

            val result = reporteResiduoRepository.guardarReporte(reporte)

            _uiState.value =
                if (result.isSuccess) ManualResiduoState.Success
                else ManualResiduoState.Error("Error al guardar el reporte")
        }
    }
}