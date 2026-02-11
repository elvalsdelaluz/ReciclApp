package com.example.estacion_residuos.ui.utils

import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.LiveData

fun Fragment.setupLoading(
    isLoading: LiveData<Boolean>,
    loadingIndicator: View,
    contentView: View? = null
) {
    isLoading.observe(viewLifecycleOwner) { loading ->
        loadingIndicator.visibility = if (loading) View.VISIBLE else View.GONE
        contentView?.alpha = if (loading) 0.5f else 1.0f //Esto para que el listado se muestre con menos opacidad
    }
}