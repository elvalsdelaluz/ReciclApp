package com.example.estacion_residuos.ui.fragments.listScans

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.estacion_residuos.R
import com.example.estacion_residuos.ui.scanner.ResumenResiduosAdapter
import com.example.estacion_residuos.ui.viewModels.HomeViewModel

class ListScansFragment : Fragment() {

    private val viewModel: HomeViewModel by viewModels()
    private lateinit var adapter: ResumenResiduosAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_list_scans, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recycler = view.findViewById<RecyclerView>(R.id.recyclerResiduos)

        adapter = ResumenResiduosAdapter()

        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = adapter

        viewModel.resumen.observe(viewLifecycleOwner) {
            adapter.submitList(it)
        }

        viewModel.cargarResumenGlobal()
    }
}