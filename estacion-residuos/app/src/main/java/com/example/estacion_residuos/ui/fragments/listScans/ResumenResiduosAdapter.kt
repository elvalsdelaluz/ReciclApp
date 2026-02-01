package com.example.estacion_residuos.ui.fragments.listScans
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.view.isVisible
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.estacion_residuos.R
import com.example.estacion_residuos.data.models.EstadoJuego
import com.example.estacion_residuos.data.remote.model.residuos.ResiduoEscaneadoUi
import com.example.estacion_residuos.ui.utils.formatDate
import java.util.Date


class ResumenResiduosAdapter(
    private val onPlayClick: (ResiduoEscaneadoUi) -> Unit
) : ListAdapter<ResiduoEscaneadoUi, ResumenResiduosAdapter.ViewHolder>(DiffCallback()) {

    class ViewHolder(
        view: View,
        private val onPlayClick: (ResiduoEscaneadoUi) -> Unit
    ) : RecyclerView.ViewHolder(view) {

        private val imgTipo: ImageView = view.findViewById(R.id.imgTipo)
        private val tvTipo: TextView = view.findViewById(R.id.tvTipo)
        private val tvFecha: TextView = view.findViewById(R.id.tvFecha)
        private val tvPuntos: TextView = view.findViewById(R.id.tvPuntos)
        private val btnPlay: TextView = view.findViewById(R.id.btnPlay)
        private val tvGanado: TextView = view.findViewById(R.id.tvResultadoGanado)
        private val tvPerdido: TextView = view.findViewById(R.id.tvResultadoPerdido)
        private val tvVencido: TextView = view.findViewById(R.id.tvVencido)


        fun bind(item: ResiduoEscaneadoUi) {

            imgTipo.setImageResource(item.tipo.iconRes)
            tvTipo.text = item.tipo.name
            tvFecha.text = formatDate(Date(item.fecha))
            tvPuntos.text = "+${item.puntos}"

            resetEstados()

            when (item.estadoJuego) {
                EstadoJuego.NO_JUGADO -> {
                    btnPlay.isVisible = true
                    btnPlay.setOnClickListener { onPlayClick(item) }
                }
                EstadoJuego.GANADO -> {
                    tvGanado.isVisible = true
                }
                EstadoJuego.PERDIDO -> {
                    tvPerdido.isVisible = true
                }
                EstadoJuego.VENCIDO -> {
                    tvVencido.isVisible = true
                }
            }
        }

        private fun resetEstados() {
            btnPlay.isVisible = false
            tvGanado.isVisible = false
            tvPerdido.isVisible = false
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_scan, parent, false)
        return ViewHolder(view, onPlayClick)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    private class DiffCallback : DiffUtil.ItemCallback<ResiduoEscaneadoUi>() {
        override fun areItemsTheSame(oldItem: ResiduoEscaneadoUi, newItem: ResiduoEscaneadoUi) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: ResiduoEscaneadoUi, newItem: ResiduoEscaneadoUi) =
            oldItem == newItem
    }
}