package com.example.estacion_residuos.ui.fragments.listScans

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.estacion_residuos.R
import com.example.estacion_residuos.data.local.db.DatabaseProvider
import com.example.estacion_residuos.data.session.SessionManager
import com.example.estacion_residuos.repository.ResiduoEscaneadoRepository
import com.example.estacion_residuos.repository.UserDataRepository
import com.example.estacion_residuos.ui.scanner.ResumenResiduosAdapter
class ListScansViewModelFactory(
    private val repository: ResiduoEscaneadoRepository,
) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(ListScansViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return ListScansViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }

// FRAGMENT
class ListScansFragment : Fragment(R.layout.fragment_list_scans) {
    private val viewModel: ListScansViewModel by viewModels {
        ListScansViewModelFactory(
            ResiduoEscaneadoRepository(
                DatabaseProvider
                    .getDatabase(requireContext())
                    .residuoEscaneadoDao()
            ),
        )
    }

    private lateinit var adapter: ResumenResiduosAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recycler = view.findViewById<RecyclerView>(R.id.recyclerResiduos)
        adapter = ResumenResiduosAdapter()

        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = adapter

        viewModel.escaneos.observe(viewLifecycleOwner) { lista -> adapter.submitList(lista) }
        SessionManager.getUserId(requireContext())
            ?.let(viewModel::loadScans)
    }
}
