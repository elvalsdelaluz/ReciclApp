package com.example.estacion_residuos.ui.utils

import android.content.Context
import androidx.core.content.ContextCompat
import com.example.estacion_residuos.data.models.TipoResiduo
import com.example.estacion_residuos.R

object ColorMapper {

    fun getColorPorResiduo(context: Context, nombreResiduo: String): Int{
        val tipoResiduoEnum = try {
            TipoResiduo.valueOf(nombreResiduo.uppercase())
        } catch (e: Exception) {
            null
        }


        val colorResiduoHex = when (tipoResiduoEnum){
            TipoResiduo.BASURA -> R.color.basura_verde
            TipoResiduo.CARTON -> R.color.carton_marron
            TipoResiduo.METAL -> R.color.metal_lila
            TipoResiduo.PAPEL -> R.color.papel_amarillo
            TipoResiduo.PLASTICO -> R.color.plastico_naranja
            TipoResiduo.VIDRIO -> R.color.vidrio_celeste
            else -> R.color.purple_500
        }
        return ContextCompat.getColor(context, colorResiduoHex)
    }
}