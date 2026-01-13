package com.example.estacion_residuos.ui.scanner

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.estacion_residuos.R
import com.example.estacion_residuos.data.remote.model.residuos.ResiduoCantidad

class ResumenResiduosAdapter :
    ListAdapter<ResiduoCantidad, ResumenResiduosAdapter.ViewHolder>(
        DiffCallback()
    ) {

    // =========================
    // VIEW HOLDER
    // =========================
    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {

        private val imgTipo: ImageView =  view.findViewById(R.id.imgTipo)
        private val tvTipo: TextView = view.findViewById(R.id.tvTipo)
        private val tvCantidad: TextView = view.findViewById(R.id.tvCantidad)

        fun bind(item: ResiduoCantidad) {
            tvTipo.text = item.nombre ?: "Desconocido"
            tvCantidad.text = item.cantidad.toString()

            imgTipo.setImageResource(icono(item.nombre))
        }
    }

    // =========================
    // ADAPTER METHODS
    // =========================
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_residuo_resumen, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    // =========================
    // ICONO SEGÚN TIPO
    // =========================
    private fun icono(tipo: String?): Int {
        return when (tipo?.lowercase()) {
            "papel" -> R.drawable.icon_papel
            "plastico" -> R.drawable.icon_plastico
            "vidrio" -> R.drawable.icon_glass
            "metal" -> R.drawable.icon_metal
            "carton" -> R.drawable.icon_carton
            else -> R.drawable.icon_trash
        }
    }

    // =========================
    // DIFF CALLBACK (CLAVE)
    // =========================
    class DiffCallback : DiffUtil.ItemCallback<ResiduoCantidad>() {

        override fun areItemsTheSame(
            oldItem: ResiduoCantidad,
            newItem: ResiduoCantidad
        ): Boolean {
            return oldItem.nombre == newItem.nombre
        }

        override fun areContentsTheSame(
            oldItem: ResiduoCantidad,
            newItem: ResiduoCantidad
        ): Boolean {
            return oldItem == newItem
        }
    }
}
