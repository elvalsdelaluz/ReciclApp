package com.example.estacion_residuos.ui.fragments.listScans

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.estacion_residuos.data.models.EstadoJuego
import com.example.estacion_residuos.data.remote.model.residuos.ResiduoEscaneadoUi
import com.example.estacion_residuos.databinding.ItemScanBinding
import com.example.estacion_residuos.ui.utils.formatDate
import java.util.Date

class ResumenResiduosAdapter(
    private val onPlayClick: (ResiduoEscaneadoUi) -> Unit
) : ListAdapter<ResiduoEscaneadoUi, ResumenResiduosAdapter.ViewHolder>(DiffCallback()) {

    class ViewHolder(
        private val binding: ItemScanBinding,
        private val onPlayClick: (ResiduoEscaneadoUi) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ResiduoEscaneadoUi) = with(binding) {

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
                    tvResultadoGanado.isVisible = true
                }

                EstadoJuego.PERDIDO -> {
                    tvResultadoPerdido.isVisible = true
                }
            }
        }

        private fun resetEstados() = with(binding) {
            btnPlay.isVisible = false
            tvResultadoGanado.isVisible = false
            tvResultadoPerdido.isVisible = false
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemScanBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding, onPlayClick)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    private class DiffCallback : DiffUtil.ItemCallback<ResiduoEscaneadoUi>() {
        override fun areItemsTheSame(
            oldItem: ResiduoEscaneadoUi,
            newItem: ResiduoEscaneadoUi
        ) = oldItem.id == newItem.id

        override fun areContentsTheSame(
            oldItem: ResiduoEscaneadoUi,
            newItem: ResiduoEscaneadoUi
        ) = oldItem == newItem
    }
}