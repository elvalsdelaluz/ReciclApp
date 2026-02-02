package com.example.estacion_residuos.ui.fragments.home

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.DialogFragment
import com.example.estacion_residuos.R
import androidx.fragment.app.activityViewModels
import com.example.estacion_residuos.databinding.DialogMenuProfileBinding
import com.example.estacion_residuos.ui.auth.AuthViewModel

class ProfileMenuDialog : DialogFragment(R.layout.dialog_menu_profile) {

    private var _binding: DialogMenuProfileBinding? = null
    private val binding get() = _binding!!

    private val authViewModel: AuthViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = DialogMenuProfileBinding.bind(view)

        binding.ivClose.setOnClickListener {
            dismiss()
        }

        binding.tvLogout.setOnClickListener {
            authViewModel.logout(requireContext())
            dismissAllowingStateLoss()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
