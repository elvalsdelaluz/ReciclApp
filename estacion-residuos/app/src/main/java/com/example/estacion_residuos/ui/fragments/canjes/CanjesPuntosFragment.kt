package com.example.estacion_residuos.ui.fragments.canjes

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.estacion_residuos.R

class CanjesPuntosFragment: Fragment(R.layout.fragment_canjes) {
    private val viewModel: CanjesPuntosViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val containerCanjes = view.findViewById<LinearLayout>(R.id.containerCanjes)

        viewModel.canjes.observe(viewLifecycleOwner){ canjes ->
            containerCanjes.removeAllViews() // Esto sirve para eliminar los hijos del elemento
            Log.d("CANJESSSSSSSSSSS", "ENTRÓ AL OBSERVE")
            canjes.forEach { canje ->
                val itemView = layoutInflater.inflate(R.layout.item_canje, containerCanjes, false)
                val tvDescripcionCanje = itemView.findViewById<TextView>(R.id.tvDescriptionCanje)
                val tvPuntosCanje = itemView.findViewById<TextView>(R.id.tvPuntosCanje)
                tvDescripcionCanje.text = canje.descripcion
                tvPuntosCanje.text = canje.puntos_gastados.toString()
                containerCanjes.addView(itemView)
            }

        }
        viewModel.cargarCanjes()
    }

}