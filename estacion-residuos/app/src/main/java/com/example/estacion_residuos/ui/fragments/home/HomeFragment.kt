package com.example.estacion_residuos.ui.fragments.home

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.estacion_residuos.R
class HomeFragment : Fragment(R.layout.fragment_home) {
    private val viewModel: HomeViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val ivProfile = view.findViewById<ImageView>(R.id.ivProfile)
        val tvUsername = view.findViewById<TextView>(R.id.tvUsername)

        ivProfile.setOnClickListener {
            ProfileMenuDialog()
                .show(parentFragmentManager, "ProfileMenu")
        }
        // Pedimos los datos
        viewModel.loadUserData()

        // Observamos cambios
        viewModel.userDataState.observe(viewLifecycleOwner) { state ->
            when (state) {
                is UserDataState.Loading -> {
                    tvUsername.text = "Cargando..."
                }
                is UserDataState.Success -> {
                    tvUsername.text = state.user.username
                }
                is UserDataState.Error -> {
                    tvUsername.text = "Error"
                }
            }
        }
    }
}

