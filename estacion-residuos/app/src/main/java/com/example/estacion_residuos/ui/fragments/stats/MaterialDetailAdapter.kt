package com.example.estacion_residuos.ui.fragments.stats

import android.graphics.Color
import android.graphics.Typeface
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.estacion_residuos.data.local.dto.EstadisticaResiduo

class MaterialDetailAdapter : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private var items = listOf<EstadisticaResiduo>()

    companion object {
        private const val TYPE_ITEM = 0
        private const val TYPE_FOOTER = 1
    }

    fun submitList(newList: List<EstadisticaResiduo>) {
        this.items = newList
        notifyDataSetChanged()
    }

    override fun getItemViewType(position: Int): Int {
        return if (position == items.size) TYPE_FOOTER else TYPE_ITEM
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == TYPE_ITEM) {
            // Usamos el layout del sistema que es ligero y estándar
            val view = inflater.inflate(android.R.layout.simple_list_item_2, parent, false)
            ItemViewHolder(view)
        } else {
            val view = inflater.inflate(android.R.layout.simple_list_item_1, parent, false)
            FooterViewHolder(view)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        if (holder is ItemViewHolder) {
            val item = items[position]
            holder.tvMaterial.text = item.tipo.replaceFirstChar { it.uppercase() }
            holder.tvMaterial.setTextColor(Color.BLACK)
            holder.tvCantidad.text = "${item.total} unidad/es"
            holder.tvCantidad.setTextColor(Color.GRAY)
        } else if (holder is FooterViewHolder) {
            val total = items.sumOf { it.total }
            holder.tvTotal.apply {
                text = "TOTAL: $total unidad/es"
                setTypeface(null, Typeface.BOLD)
                textSize = 16f
                setTextColor(Color.BLACK)
            }
        }
    }

    override fun getItemCount(): Int = if (items.isEmpty()) 0 else items.size + 1

    class ItemViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val tvMaterial: TextView = v.findViewById(android.R.id.text1)
        val tvCantidad: TextView = v.findViewById(android.R.id.text2)
    }

    class FooterViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val tvTotal: TextView = v.findViewById(android.R.id.text1)
    }
}