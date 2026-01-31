package com.example.estacion_residuos.ui.fragments.benefit
import android.app.AlertDialog
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.estacion_residuos.EstacionReciclajeApplication
import com.example.estacion_residuos.R
import com.example.estacion_residuos.data.local.entities.Beneficio
import com.example.estacion_residuos.data.session.SessionManager
import com.example.estacion_residuos.ui.utils.showGreenOkayDialog

class BenefitFragment : Fragment(R.layout.fragment_benefit) {

    private val viewModel: BeneficioViewModel by viewModels{
        val userId = SessionManager.getUserId(requireContext()) ?: 0
        val app = requireActivity().application as EstacionReciclajeApplication
        BeneficioViewModelFactory(userId, app.beneficioRepository, app.canjeRepository)
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        //Control del header
        view.findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            parentFragmentManager.popBackStack()
        }
        view.findViewById<ImageButton>(R.id.btnHistorialCanjes).setOnClickListener {
            findNavController()
                .navigate(R.id.action_benefitFragment_to_canjesPuntosFragment)
        }

        val recycler = view.findViewById<RecyclerView>(R.id.recyclerBeneficios)
        val listaVaciaView = view.findViewById<View>(R.id.listaVaciaBeneficios)
        listaVaciaView.findViewById<TextView>(R.id.emptyStateTitle).text = "No hay beneficios disponibles en este momento"

        recycler.layoutManager = GridLayoutManager(context, 2)

        viewModel.listaBeneficios.observe(viewLifecycleOwner){
            beneficios ->
            if (beneficios.isNullOrEmpty()){
                recycler.visibility = View.GONE
                listaVaciaView.visibility = View.VISIBLE
            } else {
                val adapter = BeneficiosAdapter(beneficios){
                        beneficio -> mostrarPopupConfirmacion(beneficio)
                }
                recycler.adapter = adapter
                recycler.visibility = View.VISIBLE
                listaVaciaView.visibility = View.GONE
            }
        }

        viewModel.estadoCanje.observe(viewLifecycleOwner) { result ->
            result.onSuccess {
                showGreenOkayDialog(requireContext(), "¡Canje de puntos realizado!", "No te olvides de chequear la carpeta de spam :)")
            }.onFailure { //TODO(ui-dialogo-error): falta hacer la card
                Toast.makeText(requireContext(),
                    it.message ?: "Error al realizar canje",
                    Toast.LENGTH_LONG).show()
            }
        }


    }

    private fun mostrarPopupConfirmacion(beneficio: Beneficio) {
        val builder = AlertDialog.Builder(requireContext())
        val inflater = layoutInflater
        val dialogView = inflater.inflate(R.layout.dialog_confirmacion_beneficio, null)

        builder.setView(dialogView)
        val dialog = builder.create()

        dialogView.findViewById<TextView>(R.id.txtDialogMensaje).text =
            "Vas a canjear '${beneficio.titulo}' por ${beneficio.puntosNecesarios}."

        dialogView.findViewById<Button>(R.id.btnCancelar).setOnClickListener {
            dialog.dismiss()
        }

        dialogView.findViewById<Button>(R.id.btnConfirmar).setOnClickListener {
            viewModel.realizarCanje(beneficio)
            dialog.dismiss()
        }

        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.show()
    }
}