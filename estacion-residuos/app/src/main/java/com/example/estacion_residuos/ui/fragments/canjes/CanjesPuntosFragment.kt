package com.example.estacion_residuos.ui.fragments.canjes

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.estacion_residuos.R
import com.example.estacion_residuos.data.local.db.DatabaseProvider
import com.example.estacion_residuos.repository.CanjeRepository

class CanjesPuntosFragment: Fragment(R.layout.fragment_canjes) {
    private val repository: CanjeRepository by lazy {
        val db = DatabaseProvider.getDatabase(requireContext())
        CanjeRepository(db.canjeDao())
    }

    private val viewModel: CanjesPuntosViewModel by viewModels {
        CanjesPuntosViewModelFactory(repository)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val containerCanjes = view.findViewById<LinearLayout>(R.id.containerCanjes)

        val vistaFiltro = view.findViewById<View>(R.id.filtroPeriodo)
        val chipGroup = view.findViewById<com.google.android.material.chip.ChipGroup>(R.id.chipGroupPeriodo)

        chipGroup.setOnCheckedStateChangeListener { _, checkedIds ->
            val id = checkedIds.firstOrNull()
            when(id){
                R.id.chipHoy -> viewModel.cargarCanjesPorPeriodo("hoy")
                R.id.chipSemana -> viewModel.cargarCanjesPorPeriodo("semana")
                R.id.chipMes -> viewModel.cargarCanjesPorPeriodo("mes")
                R.id.chipHistorico -> viewModel.cargarCanjes()
            }
        }

        viewModel.canjes.observe(viewLifecycleOwner){ canjes ->
            containerCanjes.removeAllViews()
            canjes.forEach { canje ->
                val itemView = layoutInflater.inflate(R.layout.item_canje, containerCanjes, false)
                val tvDescripcionCanje = itemView.findViewById<TextView>(R.id.tvDescriptionCanje)
                val tvPuntosCanje = itemView.findViewById<TextView>(R.id.tvPuntosCanje)
                tvDescripcionCanje.text = canje.descripcion
                tvPuntosCanje.text = canje.puntosUsados.toString()
                containerCanjes.addView(itemView)
            }

        }
        viewModel.cargarCanjes()
    }

}