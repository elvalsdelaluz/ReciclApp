package com.example.estacion_residuos.ui.fragments.stats

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.estacion_residuos.EstacionReciclajeApplication
import com.example.estacion_residuos.R
import com.example.estacion_residuos.data.local.dto.EstadisticaPuntosPorOrigen
import com.example.estacion_residuos.data.session.SessionManager
import com.example.estacion_residuos.ui.utils.ColorMapper
import com.example.estacion_residuos.ui.utils.DatePickerHelper
import com.example.estacion_residuos.ui.utils.setupLoading
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.formatter.PercentFormatter
import com.github.mikephil.charting.formatter.ValueFormatter
import com.google.android.material.progressindicator.CircularProgressIndicator

class PuntosStatsFragment : Fragment(R.layout.fragment_puntos_stats){

    private val viewModel : PuntosStatsViewModel by viewModels{
        val userId = SessionManager.getUserId(requireContext()) ?: 0
        PuntosStatsViewModelFactory(userId,
            (requireActivity().application as EstacionReciclajeApplication).puntosStatsRepository)

    }

    private var selectedYear = 0
    private var selectedMonth = 0


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val barChart = view.findViewById<BarChart>(R.id.barChartPuntos)
        val pieChart = view.findViewById<PieChart>(R.id.pieChartPuntosDetalle)

        val tvPeriodo = view.findViewById<TextView>(R.id.tvPeriodoSelectorPoints)
        val (year, month) = DatePickerHelper.obtenerFechaActual()
        selectedYear = year
        selectedMonth = month
        tvPeriodo.text = DatePickerHelper.obtenerTextoPeriodo(selectedYear, selectedMonth)

        val rvDetalle = view.findViewById<RecyclerView>(R.id.rvDetallePuntosStats)
        val detailAdapter = PuntosDetailAdapter()
        rvDetalle.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = detailAdapter
            isNestedScrollingEnabled = false
        }


        viewModel.puntosPorMaterialHistorico.observe(viewLifecycleOwner){ puntosPorOrigen ->
            cargarGraficoBarras(barChart, puntosPorOrigen)
        }

        viewModel.puntosPorPeriodoSeleccionado.observe(viewLifecycleOwner) { puntosPorOrigen ->
            cargarGraficoTorta(pieChart, puntosPorOrigen)
            detailAdapter.submitList(puntosPorOrigen)
        }

        tvPeriodo.setOnClickListener {
            DatePickerHelper.mostrarSelectorMes(requireContext(), selectedYear, selectedMonth) { y, m ->
                selectedYear = y
                selectedMonth = m
                tvPeriodo.text = DatePickerHelper.obtenerTextoPeriodo(selectedYear, selectedMonth)

                viewModel.cargarDatosPorPeriodo(selectedYear, selectedMonth)
            }
        }


    }

    fun cargarGraficoBarras(barChart: BarChart, puntosPorOrigen: List<EstadisticaPuntosPorOrigen>){
        if (puntosPorOrigen.isEmpty()){
            barChart.clear()
            barChart.setNoDataText("No hay datos disponibles")
            barChart.setNoDataTextColor(Color.GRAY)
            barChart.invalidate()
            return
        }

        val entradas = puntosPorOrigen.mapIndexed { index, stat ->
            BarEntry(index.toFloat(), stat.totalPuntos.toFloat())
        }
        val listaDeColores = puntosPorOrigen.map { stat -> ColorMapper.getColorPorResiduo(requireContext(), stat.origen) }

        val dataset = BarDataSet(entradas, null).apply { colors = listaDeColores }

        val barData = BarData(dataset)
        barChart.data = barData

        barChart.apply {
            description.isEnabled = false
            setDrawGridBackground(false)
            setFitBars(true)

            xAxis.apply {
                position = XAxis.XAxisPosition.BOTTOM
                setDrawGridLines(false)
                granularity = 1f
                textColor = Color.BLACK

                // Formateador para mostrar los nombres de los materiales
                valueFormatter = object : ValueFormatter() {
                    override fun getFormattedValue(value: Float): String {
                        return puntosPorOrigen.getOrNull(value.toInt())?.origen ?: ""
                    }
                }
            }

            axisLeft.apply {
                setDrawGridLines(true)
                axisMinimum = 0f
                textColor = Color.BLACK
            }
            axisRight.isEnabled = false
            animateY(1000)
            invalidate()
        }

    }

    fun cargarGraficoTorta(pieChart: PieChart, puntosPorOrigen: List<EstadisticaPuntosPorOrigen>) {
        if (puntosPorOrigen.isEmpty()) {
            pieChart.clear()
            pieChart.setNoDataText("Sin datos disponibles en este periodo")
            pieChart.setNoDataTextColor(Color.GRAY)
            pieChart.invalidate()
            return
        }

        val entradas = puntosPorOrigen.map { stat ->
            // Le pasamos el valor real, el gráfico calculará el %
            PieEntry(stat.totalPuntos.toFloat(), stat.origen)
        }

        val dataset = PieDataSet(entradas, "").apply {
            colors = puntosPorOrigen.map { ColorMapper.getColorPorResiduo(requireContext(), it.origen) }
            valueTextSize = 12f
            valueTextColor = Color.BLACK
            valueFormatter = PercentFormatter(pieChart)
        }

        pieChart.data = PieData(dataset)
        pieChart.apply {
            // Habilitar el uso de valores porcentuales
            setUsePercentValues(true)
            description.isEnabled = false
            isDrawHoleEnabled = true
            setHoleColor(Color.WHITE)
            setEntryLabelColor(Color.BLACK)
            setEntryLabelTextSize(10f)
            legend.isEnabled = false

            // Animación y refresco
            animateXY(1000, 1000)
            invalidate()
        }
    }


}