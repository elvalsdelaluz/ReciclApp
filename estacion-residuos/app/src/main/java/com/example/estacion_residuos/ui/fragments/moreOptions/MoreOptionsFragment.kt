package com.example.estacion_residuos.ui.fragments.moreOptions

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.estacion_residuos.R

class MoreOptionsFragment : Fragment(R.layout.fragment_more_options) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnRanking = view.findViewById<Button>(R.id.btnRanking)
        val btnEstadisticas = view.findViewById<Button>(R.id.btnEstadisticas)
        val btnPuntos = view.findViewById<Button>(R.id.btnPuntosDeReciclaje)


        btnRanking.setOnClickListener {
            findNavController()
                .navigate(R.id.action_moreOptionsFragment_to_rankingFragment)
        }

        btnEstadisticas.setOnClickListener {
            findNavController()
                .navigate(R.id.action_moreOptionsFragment_to_residuosStatsFragment)
        }

        //btnMapa

    }
}