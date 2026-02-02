package com.example.estacion_residuos.ui.fragments.home

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.estacion_residuos.EstacionReciclajeApplication
import com.example.estacion_residuos.R
import com.example.estacion_residuos.data.session.SessionManager
import com.example.estacion_residuos.databinding.FragmentHomeBinding
import com.example.estacion_residuos.repository.UsuarioRepository
import com.example.estacion_residuos.ui.game.QuizActivity
import com.example.estacion_residuos.ui.fragments.maps.RecyclingMapDialogFragment
import com.getkeepsafe.taptargetview.TapTarget
import com.getkeepsafe.taptargetview.TapTargetView
import kotlinx.coroutines.launch

class HomeFragment : Fragment(R.layout.fragment_home) {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    val idUser = SessionManager.getUserId(requireContext())!!

    private val viewModel: HomeViewModel by viewModels {
        val app = requireActivity().application as EstacionReciclajeApplication
        HomeViewModelFactory(
            bosqueRepository = app.bosqueRepository,
            quizRepository = app.quizGameRepository,
            usuarioRepo= app.usuarioRepository,
            userId=idUser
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
        //Mensaje de bienvenida al usuario (si recién inicia sesión)
        view.post { showWelcomeOverlay() }

        binding.header.ivProfile.setOnClickListener {
            ProfileMenuDialog().show(
                parentFragmentManager, ProfileMenuDialog::class.java.simpleName
            )
        }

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


        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.userUiState.collect { state ->
                    binding.header.tvUsername.text = state.saludo
                    binding.header.tvPoints.text = "${state.puntos} ★"
                }
            }
        }
        // Mapa con puntos de reciclaje
        binding.btnRecyclingPoints.setOnClickListener {
            val mapDialog = RecyclingMapDialogFragment()
            mapDialog.show(parentFragmentManager, "recycling_map_dialog")
        }
    }

    private fun getScanButton(): View? {
        return requireActivity().findViewById(R.id.fabScanner)
    }

    private fun showWelcomeOverlay() {
        if (SessionManager.recentlyLogged(requireContext())) {
            val scanButton = getScanButton() ?: return
            TapTargetView.showFor(
                activity,
                TapTarget.forView(
                    scanButton,
                    "¡Escaneá desde acá! ♻️",
                    "Usá el botón central para escanear residuos.\n" +
                            "Cada escaneo genera una trivia 🧠\n" +
                            "Respondé bien y ganá puntos ⭐"
                )
                    .outerCircleColor(R.color.basura_verde)
                    .targetCircleColor(android.R.color.white)
                    .titleTextSize(26)
                    .descriptionTextSize(18)
                    .textColor(android.R.color.white)
                    .drawShadow(true)
                    .cancelable(true)
                    .tintTarget(false),
                object : TapTargetView.Listener() {
                    override fun onOuterCircleClick(view: TapTargetView) { this.onTargetCancel(view) }
                    override fun onTargetCancel(view: TapTargetView?) {
                        SessionManager.markFirstLoginDone(requireContext())
                        super.onTargetCancel(view)
                    }
                }
            )
        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
