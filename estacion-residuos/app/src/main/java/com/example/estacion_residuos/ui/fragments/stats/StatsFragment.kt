package com.example.estacion_residuos.ui.fragments.stats

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.fragment.app.Fragment
import com.example.estacion_residuos.R
import com.google.android.material.chip.Chip
import androidx.fragment.app.commit

class StatsFragment : Fragment(R.layout.fragment_stats){

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val ivBack = view.findViewById<ImageView>(R.id.ivBack)
        ivBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        //Cnofiguramos los chips de selección
        val chipMateriales = view.findViewById<Chip>(R.id.chipTipoMaterial)
        val chipPuntos = view.findViewById<Chip>(R.id.chipPuntosStats)

        chipMateriales.setOnClickListener {
            replaceChildFragment(ResiduosStatsFragment())
        }

        chipPuntos.setOnClickListener {
            replaceChildFragment(PuntosStatsFragment())
        }

        // llamamos por primera vez al método
        if (savedInstanceState == null) {
            replaceChildFragment(ResiduosStatsFragment())
        }


    }
    private fun replaceChildFragment(fragment: Fragment) {
        //encargado de manejar fragmentos dentro de otros fragmentos
        childFragmentManager.commit {
            setReorderingAllowed(true)
            setCustomAnimations(
                android.R.anim.fade_in,
                android.R.anim.fade_out
            )

            replace(R.id.fragmentContainerSubStats, fragment)
        }
    }
}