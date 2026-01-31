package com.example.estacion_residuos.ui.fragments.benefit

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.estacion_residuos.R
import com.example.estacion_residuos.data.local.entities.Beneficio

class BeneficiosAdapter (
    private val items: List<Beneficio>,
    private val onClick: (Beneficio) -> Unit
) : RecyclerView.Adapter<BeneficiosAdapter.ViewHolder>(){

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view){
        val img: ImageView = view.findViewById(R.id.imgProductoBeneficio)
        val titulo: TextView = view.findViewById<TextView>(R.id.txtTituloBeneficio)
        val descripcion: TextView = view.findViewById<TextView>(R.id.txtDescripcionBeneficio)
        val puntosNeccesarios : TextView = view.findViewById<TextView>(R.id.txtPuntosNecesarioBeneficio)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_beneficio, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.titulo.text = item.titulo
        holder.descripcion.text = item.descripcion
        holder.puntosNeccesarios.text = item.puntosNecesarios.toString()
        holder.img.setImageResource(R.drawable.img_menu_beneficio) //TODO("add este campo a beneficio")
        holder.itemView.setOnClickListener { onClick(item) }
    }

    override fun getItemCount() = items.size
}