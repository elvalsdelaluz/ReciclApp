package com.example.estacion_residuos.ui.fragments.home

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.estacion_residuos.EstacionReciclajeApplication
import com.example.estacion_residuos.R
import com.example.estacion_residuos.data.session.SessionManager
import com.example.estacion_residuos.databinding.FragmentHomeBinding
import com.example.estacion_residuos.ui.game.QuizActivity

class HomeFragment : Fragment(R.layout.fragment_home) {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModels {
        val app = requireActivity().application as EstacionReciclajeApplication
        HomeViewModelFactory(
            bosqueRepository = app.bosqueRepository,
            quizRepository = app.quizGameRepository
        )
    }
    private val quizLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                SessionManager.getUserId(requireContext())
                    ?.let(viewModel::cargarEstado)
            }
        }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val ivProfile = view.findViewById<ImageView>(R.id.ivProfile)
        val tvUsername = view.findViewById<TextView>(R.id.tvUsername)
        ivProfile.setOnClickListener {
            ProfileMenuDialog()
                .show(parentFragmentManager, "ProfileMenu") }

        //Saco los datos del usuario de la SHARED PREFERENCE
        val username = SessionManager.getUsername(requireContext())
        tvUsername.text = "$username"

        //Muestro el menu con las opciones de ver insignias y  cerrar sesion
        binding.header.ivProfile.setOnClickListener {
            ProfileMenuDialog().show(
                parentFragmentManager,
                ProfileMenuDialog::class.java.simpleName
            )
        }

        val userId = SessionManager.getUserId(requireContext()) ?: return

        //Para el bosque
        viewModel.cargarEstado(userId)

        viewModel.estadoBosque.observe(viewLifecycleOwner) { estado ->
            val imagenRes = when (estado) {
                1 -> R.drawable.bosque1
                2 -> R.drawable.bosque2
                3 -> R.drawable.bosque3
                4 -> R.drawable.bosque4
                5 -> R.drawable.bosque5
                6 -> R.drawable.bosque6
                7 -> R.drawable.bosque7
                8 -> R.drawable.bosque8
                else -> R.drawable.bosque9
            }
            binding.ivBosque.setImageResource(imagenRes)
        }

        viewModel.bosqueClickeable.observe(viewLifecycleOwner) { clickeable ->
            binding.ivBosque.isClickable = clickeable
            binding.ivBosque.alpha = if (clickeable) 1f else 0.6f
        }

        binding.ivBosque.setOnClickListener {
            // Navego a la Pregunta
            viewModel.onBosqueClick()
        }

        viewModel.navegarAPregunta.observe(viewLifecycleOwner) { nav ->
            nav ?: return@observe

            val intent = Intent(requireContext(), QuizActivity::class.java).apply {
                putExtra("SCAN_ID", nav.scanId)
                putExtra("TIPO_RESIDUO", nav.tipoResiduo.name)   //le saque el name
            }

            quizLauncher.launch(intent)
            viewModel.onNavegacionConsumida()
        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
