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


class ResumenResiduosAdapter: ListAdapter<ResiduoEscaneadoUi, ResumenResiduosAdapter.ViewHolder>(DiffCallback()) {

    class ViewHolder(
        private val binding: ItemScanBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ResiduoEscaneadoUi) = with(binding) {

            imgTipo.setImageResource(item.tipo.iconRes)
            tvTipo.text = item.tipo.name
            tvFecha.text = formatDate(Date(item.fecha))
            tvPuntos.text = "+${item.puntos}"

            mostrarEstado(item.estadoJuego)
        }

        private fun resetEstados()= with(binding) {
            tvPendiente.isVisible = false
            tvResultadoGanado.isVisible = false
            tvResultadoPerdido.isVisible = false
            tvVencido.isVisible = false
        }

        private fun mostrarEstado(estado: EstadoJuego) = with(binding){
            resetEstados()
            when (estado) {
                EstadoJuego.PENDIENTE -> tvPendiente.isVisible = true
                EstadoJuego.CORRECTA -> tvResultadoGanado.isVisible = true
                EstadoJuego.INCORRECTA -> tvResultadoPerdido.isVisible = true
                EstadoJuego.VENCIDA -> tvVencido.isVisible = true
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemScanBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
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