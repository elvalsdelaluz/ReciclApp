package com.example.estacion_residuos.ui.fragments.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.estacion_residuos.EstacionReciclajeApplication
import com.example.estacion_residuos.R
import com.example.estacion_residuos.data.session.SessionManager
import com.example.estacion_residuos.databinding.FragmentHomeBinding
import com.example.estacion_residuos.ui.fragments.maps.RecyclingMapDialogFragment
import com.getkeepsafe.taptargetview.TapTarget
import com.getkeepsafe.taptargetview.TapTargetView
import kotlinx.coroutines.launch

class HomeFragment : Fragment(R.layout.fragment_home) {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModels {
        val app = requireActivity().application as EstacionReciclajeApplication
        val idUser = SessionManager.getUserId(requireContext())!!
        HomeViewModelFactory(app.usuarioRepository, idUser)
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