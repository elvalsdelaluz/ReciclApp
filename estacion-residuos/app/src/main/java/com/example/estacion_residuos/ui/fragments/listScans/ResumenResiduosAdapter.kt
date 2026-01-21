package com.example.estacion_residuos.ui.fragments.listScans
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.estacion_residuos.R
import com.example.estacion_residuos.data.models.TipoResiduo
import com.example.estacion_residuos.data.remote.model.residuos.ResiduoEscaneadoUi

class ResumenResiduosAdapter :
    ListAdapter<ResiduoEscaneadoUi, ResumenResiduosAdapter.ViewHolder>(
        DiffCallback()
    ) {
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val imgResiduo: ImageView = view.findViewById(R.id.imgTipo)
        private val tvTipo: TextView = view.findViewById(R.id.tvTipo)
        private val tvPuntos: TextView = view.findViewById(R.id.tvPuntos)
        private val tvFecha: TextView = view.findViewById(R.id.tvFecha) // opcional
        fun bind(item: ResiduoEscaneadoUi) {
            tvTipo.text = item.tipo.uppercase()
            tvPuntos.text = item.puntos.toString()
            imgResiduo.setImageResource(TipoResiduo.from(item.tipo).iconRes)
            tvFecha.text = item.fecha.toString() // si querés mostrar la fecha
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_scan, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    private class DiffCallback : DiffUtil.ItemCallback<ResiduoEscaneadoUi>() {
        override fun areItemsTheSame(oldItem: ResiduoEscaneadoUi, newItem: ResiduoEscaneadoUi): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: ResiduoEscaneadoUi, newItem: ResiduoEscaneadoUi): Boolean =
            oldItem == newItem
    }
}