package com.example.estacion_residuos.ui.fragments.canjes

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.estacion_residuos.data.local.dto.CanjeConBeneficio
import android.view.LayoutInflater
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import com.example.estacion_residuos.R
import com.example.estacion_residuos.ui.utils.formatDate

class CanjesAdapter (
    private val items: List<CanjeConBeneficio>,
    private val onClick: (CanjeConBeneficio) -> Unit
) : RecyclerView.Adapter<CanjesAdapter.ViewHolder>(){

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view){
        val tvDescripcionCanje = view.findViewById<TextView>(R.id.tvDescriptionCanje)
        val tvPuntosCanje = view.findViewById<TextView>(R.id.tvPuntosCanje)
        val tvTituloCanje = view.findViewById<TextView>(R.id.tvTitleCanje)
        val tvTimestamp = view.findViewById<TextView>(R.id.tvTimestamp)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_canje, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.tvTituloCanje.text = item.titulo
        holder.tvDescripcionCanje.text = item.descripcion
        holder.tvPuntosCanje.text = item.puntosNecesarios.toString()
        holder.tvTimestamp.text = formatDate(item.timestamp)
        holder.itemView.setOnClickListener { onClick(item) }
    }

    override fun getItemCount(): Int {
        return items.size
    }

}