package com.example.estacion_residuos.ui.fragments.listScans

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.estacion_residuos.EstacionReciclajeApplication
import com.example.estacion_residuos.R
import com.example.estacion_residuos.data.local.db.DatabaseProvider
import com.example.estacion_residuos.data.session.SessionManager
import com.example.estacion_residuos.repository.QuizRepository
import com.example.estacion_residuos.repository.ResiduoEscaneadoRepository
import com.example.estacion_residuos.ui.game.QuizActivity
class ListScansViewModelFactory(
    private val escaneosRepo: ResiduoEscaneadoRepository,
    private val quizRepository: QuizRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ListScansViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ListScansViewModel(escaneosRepo = escaneosRepo, quizRepo = quizRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

class ListScansFragment : Fragment(R.layout.fragment_list_scans) {

    private val viewModel: ListScansViewModel by viewModels {
        val app = requireActivity().application as EstacionReciclajeApplication
        ListScansViewModelFactory(
            escaneosRepo = app.escaneosRepository,
            quizRepository = app.quizGameRepository
        )
    }

    private val adapter = ResumenResiduosAdapter()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recycler = view.findViewById<RecyclerView>(R.id.recyclerResiduos)
        recycler.adapter = adapter
        recycler.layoutManager = LinearLayoutManager(requireContext())

        viewModel.escaneos.observe(viewLifecycleOwner, adapter::submitList)

        SessionManager.getUserId(requireContext())
            ?.let(viewModel::loadScans)
    }
}