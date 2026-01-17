package com.example.estacion_residuos.data.models

import android.net.Uri

data class ReporteResiduo(
    val categoriaSugerida: TipoResiduo,
    val comentario: String?,
    val imageUri: Uri,
    val fecha: Long = System.currentTimeMillis()
) {
}