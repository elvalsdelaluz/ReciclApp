package com.example.estacion_residuos.ui.fragments.canjes

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.estacion_residuos.EstacionReciclajeApplication
import com.example.estacion_residuos.R
import com.example.estacion_residuos.data.session.SessionManager
import com.example.estacion_residuos.ui.utils.Periodo
import com.example.estacion_residuos.ui.utils.formatDate
import com.example.estacion_residuos.ui.utils.showGreenOkayDialog

class CanjesPuntosFragment: Fragment(R.layout.fragment_canjes) {
    private val viewModel: CanjesPuntosViewModel by viewModels {
        val userId = SessionManager.getUserId(requireContext()) ?: 0
        CanjesPuntosViewModelFactory(userId, (requireActivity().application as EstacionReciclajeApplication).canjeRepository)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val containerCanjes = view.findViewById<LinearLayout>(R.id.containerCanjes)
        val vistaFiltro = view.findViewById<View>(R.id.filtroPeriodo)
        val chipGroup = view.findViewById<com.google.android.material.chip.ChipGroup>(R.id.chipGroupPeriodo)

        chipGroup.setOnCheckedStateChangeListener { _, checkedIds ->
            val id = checkedIds.firstOrNull()
            when(id){
                R.id.chipHoy -> viewModel.cargarCanjesPorPeriodo(Periodo.HOY)
                R.id.chipSemana -> viewModel.cargarCanjesPorPeriodo(Periodo.SEMANA)
                R.id.chipMes -> viewModel.cargarCanjesPorPeriodo(Periodo.MES)
                R.id.chipHistorico -> viewModel.cargarCanjesPorPeriodo(Periodo.HISTORICO)
            }
        }

        viewModel.canjes.observe(viewLifecycleOwner){ canjes ->
            containerCanjes.removeAllViews()
            canjes.forEach { canje ->
                val itemView = layoutInflater.inflate(R.layout.item_canje, containerCanjes, false)
                val tvDescripcionCanje = itemView.findViewById<TextView>(R.id.tvDescriptionCanje)
                val tvPuntosCanje = itemView.findViewById<TextView>(R.id.tvPuntosCanje)
                val tvTituloCanje = itemView.findViewById<TextView>(R.id.tvTitleCanje)
                val tvTimestamp = itemView.findViewById<TextView>(R.id.tvTimestamp)

                tvTituloCanje.text = canje.titulo
                tvDescripcionCanje.text = canje.descripcion
                tvPuntosCanje.text = canje.puntosNecesarios.toString()
                tvTimestamp.text = formatDate(canje.timestamp)

                itemView.setOnClickListener {
                    showGreenOkayDialog(requireContext(), canje.titulo, canje.descripcion)
                }
                containerCanjes.addView(itemView)
            }

        }

    }

}