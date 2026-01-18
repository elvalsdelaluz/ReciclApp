package com.example.estacion_residuos.ui.fragments.moreOptions

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import com.example.estacion_residuos.R
import com.example.estacion_residuos.ui.fragments.ranking.RankingFragment
import com.example.estacion_residuos.ui.fragments.stats.ResiduosStatsFragment

class MoreOptionsFragment : Fragment(R.layout.fragment_more_options) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnRanking = view.findViewById<Button>(R.id.btnRanking)
        val btnEstadisticas = view.findViewById<Button>(R.id.btnEstadisticas)
        val btnPuntos = view.findViewById<Button>(R.id.btnPuntosDeReciclaje)

        btnRanking.setOnClickListener {
            navigateTo(RankingFragment())
        }

        btnEstadisticas.setOnClickListener {
            navigateTo(ResiduosStatsFragment())
        }
    }

    private fun navigateTo(fragment: Fragment) {
        parentFragmentManager.beginTransaction()
            .replace(R.id.frame_layout, fragment)
            .addToBackStack(null)   //con esto vuelvo de nuevo al menú de opciones
            .commit()
    }
}