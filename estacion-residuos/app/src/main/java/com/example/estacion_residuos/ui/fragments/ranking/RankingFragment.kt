package com.example.estacion_residuos.ui.fragments.ranking

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.estacion_residuos.R

class RankingFragment: Fragment(R.layout.fragment_ranking) {
    private val viewModel: RankingViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?){
        super.onViewCreated(view, savedInstanceState)
        val tvRanking = view.findViewById<TextView>(R.id.tvRanking)

        viewModel.ranking.observe(viewLifecycleOwner) { texto ->
            tvRanking.text = texto
        }
        viewModel.cargarRanking()
    }
}