package com.example.estacion_residuos.ui.fragments.moreOptions

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.estacion_residuos.R
import com.example.estacion_residuos.databinding.FragmentMoreOptionsBinding
import com.example.estacion_residuos.ui.fragments.maps.RecyclingMapActivity

class MoreOptionsFragment : Fragment() {

    private var _binding: FragmentMoreOptionsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMoreOptionsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnRanking.setOnClickListener { findNavController().navigate(R.id.action_moreOptionsFragment_to_rankingFragment) }

        binding.btnEstadisticas.setOnClickListener { findNavController().navigate(R.id.action_moreOptionsFragment_to_StatsFragment) }

        binding.btnPuntosDeReciclaje.setOnClickListener {
            if (findNavController().currentDestination?.id == R.id.moreOptionsFragment) {
                startActivity(Intent(requireContext(), RecyclingMapActivity::class.java))
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null // evita memory leaks
    }
}