package com.example.estacion_residuos.ui.fragments.canjes

import android.app.Dialog
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.estacion_residuos.EstacionReciclajeApplication
import com.example.estacion_residuos.R
import com.example.estacion_residuos.ui.utils.Periodo

class CanjesPuntosFragment: Fragment(R.layout.fragment_canjes) {
    private val viewModel: CanjesPuntosViewModel by viewModels {
        CanjesPuntosViewModelFactory((requireActivity().application as EstacionReciclajeApplication).canjeRepository)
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
                tvTituloCanje.text = canje.titulo
                tvDescripcionCanje.text = canje.descripcion
                tvPuntosCanje.text = canje.puntosNecesarios.toString()
                itemView.setOnClickListener {
                    val dialog = cargarDialogo()
                    val tvTitle = dialog.findViewById<TextView>(R.id.tvPopupTitle)
                    val tvDesc = dialog.findViewById<TextView>(R.id.tvPopupDescription)
                    tvTitle.text = canje.titulo
                    tvDesc.text = canje.descripcion
                }
                containerCanjes.addView(itemView)
            }

        }

    }

    fun cargarDialogo(): Dialog {
        val dialog = Dialog(requireContext())
        dialog.setContentView(R.layout.dialog_detalle_alert)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        val btnCerrar = dialog.findViewById<Button>(R.id.btnCerrarPopup)
        btnCerrar.setOnClickListener { dialog.dismiss() }
        dialog.show()

        return dialog
    }

}