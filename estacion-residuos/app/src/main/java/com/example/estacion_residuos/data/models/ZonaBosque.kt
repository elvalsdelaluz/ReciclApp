package com.example.estacion_residuos.data.models

import android.graphics.PointF
import androidx.annotation.ColorInt

data class PoligonoNormalizado(
    val puntos: List<PointF>,
    val colorHex: String
)