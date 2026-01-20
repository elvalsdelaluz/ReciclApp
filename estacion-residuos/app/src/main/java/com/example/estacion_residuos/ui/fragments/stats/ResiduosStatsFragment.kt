package com.example.estacion_residuos.ui.fragments.stats

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.core.content.ContextCompat
import com.example.estacion_residuos.R
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.estacion_residuos.data.remote.model.residuoStat.ResiduoStat
import com.example.estacion_residuos.ui.utils.ColorMapper
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import androidx.navigation.fragment.findNavController

class ResiduosStatsFragment : Fragment(R.layout.fragment_stat){
    private val viewModel: ResiduosStatsViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val barChart = view.findViewById<BarChart>(R.id.barChart)
        val ivBack = view.findViewById<ImageView>(R.id.ivBack)

        ivBack.setOnClickListener {
            findNavController().popBackStack()
        }

        viewModel.totalesTipoResiduo.observe(viewLifecycleOwner){
            listaStats ->
            actualizarGraficoBarras(listaStats, barChart)
        }
        viewModel.cargarTiposResiduosStat()
    }

    private fun actualizarGraficoBarras(stats: List<ResiduoStat>, chart: BarChart) {
        if (stats.isEmpty()) return // TODO: Agregar algún mensaje de retroalimentación al usuario así sabe por qué no se puede obtener la data

        val entradas = stats.mapIndexed { index, stat ->
            BarEntry(index.toFloat(), stat.cantidad.toFloat())
        }

        val listaDeColores = stats.map { stat -> ColorMapper.getColorPorResiduo(requireContext(), stat.nombre) }

        val dataSet = BarDataSet(entradas, null).apply {
            colors = listaDeColores
            //valueTextSize = 12f
        }

        val barData = BarData(dataSet)
        chart.data = barData

        // 3. Configurar el Eje X (Nombres de los residuos)
        chart.xAxis.apply {
            valueFormatter = IndexAxisValueFormatter(stats.map { it.nombre })
            position = XAxis.XAxisPosition.BOTTOM
            setDrawGridLines(false)
            granularity = 1f
        }

        // 4. Ajustes finales del gráfico
        chart.apply {
            legend.isEnabled = false
            axisRight.isEnabled = false // Oculta el eje derecho para mayor limpieza
            description.isEnabled = false
            animateY(1000)
            invalidate() // Obliga a refrescar el dibujo
        }
    }
}