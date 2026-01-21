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
import com.example.estacion_residuos.data.remote.model.residuos.ResiduoEscaneadoUi

class ResumenResiduosAdapter :
    ListAdapter<ResiduoEscaneadoUi, ResumenResiduosAdapter.ViewHolder>(
        DiffCallback()
    ) {
    // =========================
    // VIEW HOLDER
    // =========================
    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val imgTipo: ImageView = view.findViewById(R.id.imgTipo)
        private val tvTipo: TextView = view.findViewById(R.id.tvTipo)
        private val tvFecha: TextView = view.findViewById(R.id.tvFecha)

        fun bind(item: ResiduoEscaneadoUi) {
            tvTipo.text = item.tipo.uppercase()
            tvFecha.text = formatoFecha(item.fecha)
            imgTipo.setImageResource(icono(item.tipo))
        }
        private fun formatoFecha(timestamp: Long): String {
            val sdf = java.text.SimpleDateFormat("dd-MM-yyyy", java.util.Locale.getDefault())
            val date = java.util.Date(timestamp)
            return sdf.format(date)
        }
    }

    // =========================
    // ADAPTER METHODS
    // =========================
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_scan, parent, false)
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
            "plastico" -> R.drawable.icon_plastic
            "vidrio" -> R.drawable.icon_glass
            "metal" -> R.drawable.icon_metal
            "carton" -> R.drawable.icon_carton
            else -> R.drawable.icon_trash
        }
    }

    // =========================
    // DIFF CALLBACK

    // =========================
    class DiffCallback : DiffUtil.ItemCallback<ResiduoEscaneadoUi>() {

        override fun areItemsTheSame(
            oldItem: ResiduoEscaneadoUi,
            newItem: ResiduoEscaneadoUi
        ): Boolean = oldItem.id == newItem.id

        override fun areContentsTheSame(
            oldItem: ResiduoEscaneadoUi,
            newItem: ResiduoEscaneadoUi
        ): Boolean = oldItem == newItem
    }
}
