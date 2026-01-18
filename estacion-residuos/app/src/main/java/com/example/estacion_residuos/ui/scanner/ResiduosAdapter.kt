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
import com.example.estacion_residuos.data.remote.model.residuos.ResiduoUsuarioDto

class ResiduosAdapter :
    ListAdapter<ResiduoUsuarioDto, ResiduosAdapter.ViewHolder>(DiffCallback()) {

    class DiffCallback : DiffUtil.ItemCallback<ResiduoUsuarioDto>() {
        override fun areItemsTheSame(a: ResiduoUsuarioDto, b: ResiduoUsuarioDto) = a.id == b.id
        override fun areContentsTheSame(a: ResiduoUsuarioDto, b: ResiduoUsuarioDto) = a == b
    }

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {

        private val imgTipo: ImageView = view.findViewById(R.id.imgTipo)
        private val tvTipo: TextView = view.findViewById(R.id.tvTipo)
        private val tvPuntos: TextView = view.findViewById(R.id.tvPoints)
        //private val tvFecha: TextView = view.findViewById(R.id.F)

        fun bind(item: ResiduoUsuarioDto) {
            tvTipo.text = item.tipo ?: "Desconocido"
            tvPuntos.text = "+${item.puntos} pts"
            // tvFecha.text = item.fecha ?: "Fecha no disponible"

            imgTipo.setImageResource(iconoPorTipo(item.tipo))
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_residuo_usuario, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    private fun iconoPorTipo(tipo: String?): Int {
        return when (tipo?.lowercase()) {
            "carton" -> R.drawable.icon_carton
            "metal" -> R.drawable.icon_metal
            "papel" -> R.drawable.icon_papel
            "plastico" -> R.drawable.icon_plastico
            else -> R.drawable.icon_trash
        }
    }
}
