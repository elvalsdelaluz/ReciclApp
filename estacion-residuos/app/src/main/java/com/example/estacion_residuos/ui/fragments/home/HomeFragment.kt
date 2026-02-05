package com.example.estacion_residuos.ui.fragments.home

import android.app.Activity
import android.content.Intent
import android.graphics.PointF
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
import com.example.estacion_residuos.data.models.PoligonoNormalizado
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

    private val viewModel: HomeViewModel by viewModels {
        val app = requireActivity().application as EstacionReciclajeApplication
        val userId = SessionManager.getUserId(requireContext())
            ?: throw IllegalStateException("Usuario no logueado")

        HomeViewModelFactory(
            bosqueRepository = app.bosqueRepository,
            quizRepository = app.quizGameRepository,
            usuarioRepo= app.usuarioRepository,
            userId=userId
        )
    }
    private val quizLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                viewModel.cargarEstado()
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

        //Muestro el menu con las opciones de ver insignias y  cerrar sesion
        binding.header.ivProfile.setOnClickListener {
            ProfileMenuDialog().show(
                parentFragmentManager,
                ProfileMenuDialog::class.java.simpleName
            )
        }

        //Para el bosque
        viewModel.cargarEstado()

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

        //Ilumino una parte del bosque
        val lagoPoligono = PoligonoNormalizado( listOf(
                PointF(0.2734375f, 0.6953125f),
                PointF(0.3154297f, 0.6738281f),
                PointF(0.3291016f, 0.6513672f),
                PointF(0.3710938f, 0.6396484f),
                PointF(0.3798828f, 0.6220703f),
                PointF(0.4023438f, 0.609375f),
                PointF(0.40625f,   0.59375f),
                PointF(0.3994141f, 0.5732422f),
                PointF(0.4023438f, 0.5439453f),
                PointF(0.3955078f, 0.5263672f),
                PointF(0.3867188f, 0.5175781f),
                PointF(0.4003906f, 0.4912109f),
                PointF(0.4003906f, 0.4755859f),
                PointF(0.3925781f, 0.4638672f),
                PointF(0.3710938f, 0.4550781f),
                PointF(0.3623047f, 0.4482422f),
                PointF(0.390625f,  0.4423828f),
                PointF(0.4111328f, 0.4560547f),
                PointF(0.4443359f, 0.4619141f),
                PointF(0.4619141f, 0.4648438f),
                PointF(0.5048828f, 0.4824219f),
                PointF(0.5244141f, 0.4912109f),
                PointF(0.53125f,   0.5039063f),
                PointF(0.5175781f, 0.5205078f),
                PointF(0.5107422f, 0.5400391f),
                PointF(0.5117188f, 0.5595703f),
                PointF(0.5263672f, 0.5732422f),
                PointF(0.5507813f, 0.5820313f),
                PointF(0.59375f,   0.5849609f),
                PointF(0.6025391f, 0.5869141f),
                PointF(0.6132813f, 0.5996094f),
                PointF(0.6308594f, 0.6074219f),
                PointF(0.6669922f, 0.6113281f),
                PointF(0.6845703f, 0.6220703f),
                PointF(0.7226563f, 0.6357422f),
                PointF(0.7207031f, 0.65625f),
                PointF(0.7294922f, 0.6689453f),
                PointF(0.7519531f, 0.6796875f),
                PointF(0.7695313f, 0.6914063f),
                PointF(0.7558594f, 0.7021484f),
                PointF(0.6914063f, 0.7353516f),
                PointF(0.6621094f, 0.7509766f),
                PointF(0.6005859f, 0.7783203f),
                PointF(0.5419922f, 0.8115234f),
                PointF(0.5205078f, 0.8203125f),
                PointF(0.5019531f, 0.8232422f),
                PointF(0.4736328f, 0.8095703f),
                PointF(0.4238281f, 0.7802734f),
                PointF(0.3505859f, 0.7402344f)
            )
        )


        binding.lagoInteractivo.setPuntosNormalizados(lagoPoligono.puntos)
        binding.lagoInteractivo.startParpadeo()

        binding.lagoInteractivo.onPoligonoClick = {
            binding.lagoInteractivo.stopParpadeo()
            viewModel.onBosqueClick()
        }

        //Hago clicleable al bosque
        /*
       viewModel.bosqueClickeable.observe(viewLifecycleOwner) { clickeable ->
           binding.ivBosque.isClickable = clickeable
           binding.ivBosque.alpha = if (clickeable) 1f else 0.6f
       }

       binding.ivBosque.setOnClickListener {
           // Navego a la Pregunta
           viewModel.onBosqueClick()
       }
       */
        viewModel.navegarAPregunta.observe(viewLifecycleOwner) { nav ->
            nav ?: return@observe

            val intent = Intent(requireContext(), QuizActivity::class.java).apply {
                putExtra("SCAN_ID", nav.scanId)
                putExtra("TIPO_RESIDUO", nav.tipoResiduo.name)   //solo anda con el name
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
