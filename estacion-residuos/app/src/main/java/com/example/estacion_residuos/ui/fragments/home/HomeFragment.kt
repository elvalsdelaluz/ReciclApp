package com.example.estacion_residuos.ui.fragments.home

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.fragment.app.Fragment
import com.example.estacion_residuos.R
class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val ivProfile = view.findViewById<ImageView>(R.id.ivProfile)

        ivProfile.setOnClickListener {
            ProfileMenuDialog()
                .show(parentFragmentManager, "ProfileMenu")
        }
    }
}

