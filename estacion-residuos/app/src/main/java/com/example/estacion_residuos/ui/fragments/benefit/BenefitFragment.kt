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
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.estacion_residuos.EstacionReciclajeApplication
import com.example.estacion_residuos.R
import com.example.estacion_residuos.data.local.entities.Beneficio

class BenefitFragment : Fragment(R.layout.fragment_benefit) {

    private val viewModel: BeneficioViewModel by viewModels{
        BeneficioViewModelFactory((requireActivity().application as EstacionReciclajeApplication).beneficioRepository)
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


    }

    private fun mostrarPopupConfirmacion(beneficio: Beneficio) {
        val builder = AlertDialog.Builder(requireContext())
        val inflater = layoutInflater
        val dialogView = inflater.inflate(R.layout.dialog_confirmacion_beneficio, null)

        builder.setView(dialogView)
        val dialog = builder.create()

        // Configurar los textos del diálogo dinámicamente
        dialogView.findViewById<TextView>(R.id.txtDialogMensaje).text =
            "Vas a canjear '${beneficio.titulo}' por ${beneficio.puntosNecesarios}."

        dialogView.findViewById<Button>(R.id.btnCancelar).setOnClickListener {
            dialog.dismiss()
        }

        dialogView.findViewById<Button>(R.id.btnConfirmar).setOnClickListener {
            // Aquí iría la lógica para descontar puntos en el servidor
            dialog.dismiss()
        }

        // Hacer el fondo del diálogo transparente para respetar las esquinas redondeadas del card
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.show()
    }
}