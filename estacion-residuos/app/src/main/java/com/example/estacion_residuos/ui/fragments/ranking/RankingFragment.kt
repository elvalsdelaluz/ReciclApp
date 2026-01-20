package com.example.estacion_residuos.ui.fragments.ranking

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Spinner
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.estacion_residuos.R
import androidx.navigation.fragment.findNavController
class RankingFragment: Fragment(R.layout.fragment_ranking) {
    private val viewModel: RankingViewModel by viewModels()
    private var fistSelection = true

    override fun onViewCreated(view: View, savedInstanceState: Bundle?){
        super.onViewCreated(view, savedInstanceState)
        val ivBack = view.findViewById<ImageView>(R.id.ivBack)

        val containerRanking = view.findViewById<LinearLayout>(R.id.containerRanking)

        val spinner = view.findViewById<Spinner>(R.id.spinnerMaterial)

        ivBack.setOnClickListener {
            findNavController().popBackStack()
        }

        viewModel.materiales.observe(viewLifecycleOwner){
            material ->

            if (material.isNotEmpty()) {
                val adapter = ArrayAdapter(
                    requireContext(),
                    android.R.layout.simple_spinner_item,
                    material
                )
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                spinner.adapter = adapter
            }

        }

        viewModel.ranking.observe(viewLifecycleOwner) { lista ->
                containerRanking.removeAllViews()
                Log.d("RANKING", "ENTRÓ AL OBSERVE")
                lista.forEach { usuario ->
                    val itemView = layoutInflater.inflate(R.layout.item_ranking, containerRanking, false)
                    val tvNombre = itemView.findViewById<TextView>(R.id.tvUsername)
                    val tvPuntos = itemView.findViewById<TextView>(R.id.tvPoints)
                    val tvPosicion = itemView.findViewById<TextView>(R.id.tvPosition)
                    tvPosicion.text = (lista.indexOf(usuario) + 1).toString()
                    tvNombre.text = usuario.username
                    tvPuntos.text = usuario.total_puntos.toString()

                    containerRanking.addView(itemView)
                }
        }

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener{
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                val materialSeleccionado = parent?.getItemAtPosition(position).toString()
                viewModel.cargarRankingSegunMaterial(materialSeleccionado)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
        viewModel.cargarRanking()
        viewModel.cargarMateriales()
    }
}