package com.example.estacion_residuos.ui.scanner
sealed class ManualResiduoState {
    object Idle : ManualResiduoState()
    object Loading : ManualResiduoState()
    object Success : ManualResiduoState()
    data class Error(val message: String) : ManualResiduoState()
}
