package com.example.estacion_residuos.ui.fragments.stats

import android.app.DatePickerDialog
import android.content.res.Resources
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.annotation.RequiresApi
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
import com.example.estacion_residuos.EstacionReciclajeApplication
import com.example.estacion_residuos.data.local.dto.EstadisticaResiduo
import com.example.estacion_residuos.data.session.SessionManager
import com.github.mikephil.charting.formatter.PercentFormatter
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import java.time.LocalDate
import java.time.Month
import java.time.format.TextStyle
import java.util.Locale


enum class TipoStats {
    PUNTOS,
    TIPOS_MATERIAL
}
class ResiduosStatsFragment : Fragment(R.layout.fragment_stat) {
    private val viewModel: ResiduosStatsViewModel by viewModels {
        val userId = SessionManager.getUserId(requireContext()) ?: 0
        ResiduosStatsViewModelFactory(userId = userId, (requireActivity().application as EstacionReciclajeApplication).residuoStatRepository)
    }

    private var selectedYear: Int = 0
    private var selectedMonth: Int = 0
    private var tipoStatsSeleccionado = TipoStats.TIPOS_MATERIAL

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val barChart = view.findViewById<BarChart>(R.id.barChart)
        val ivBack = view.findViewById<ImageView>(R.id.ivBack)
        val pieChart = view.findViewById<PieChart>(R.id.pieChart)
        val tvPeriodo = view.findViewById<TextView>(R.id.tvPeriodo)

        //Selector de chipGroup de puntos/tipos de residuos
        val layoutIncluide = view.findViewById<View>(R.id.filtroInformacionAMostrar)
        val chipGroup = view.findViewById<ChipGroup>(R.id.chipGroupTipoDeEstadisticas)
        chipGroup.setOnCheckedStateChangeListener{group, checkedIds ->
            tipoStatsSeleccionado = when(checkedIds.first()){
                R.id.chipTipoMaterial -> TipoStats.TIPOS_MATERIAL
                R.id.chipPuntosStats -> TipoStats.PUNTOS
                else -> TipoStats.TIPOS_MATERIAL
            }
            refrescarDatos()
        }
        chipGroup.check(R.id.chipTipoMaterial)

        val hoy = LocalDate.now()
        selectedYear = hoy.year
        selectedMonth = hoy.monthValue

        actualizarTextoPeriodo(tvPeriodo, selectedYear, selectedMonth)

        tvPeriodo.setOnClickListener {
            mostrarSelectorMes(tvPeriodo, 1)
        }

        ivBack.setOnClickListener {
            findNavController().popBackStack()
        }

        viewModel.totalesTipoResiduo.observe(viewLifecycleOwner) { listaStats ->
            actualizarGraficoBarras(listaStats, barChart)
        }

        viewModel.estadisticasMensuales.observe(viewLifecycleOwner) { estadisticas ->
            actualizarGraficoTorta(estadisticas, pieChart)
        }

        viewModel.cargarTiposResiduosPersonalStat()
        viewModel.cargarEstadisticasMensual(
            year = LocalDate.now().year,
            month = LocalDate.now().monthValue
        )
    }

    private fun actualizarTextoPeriodo(
        tvPeriodo: TextView,
        year: Int,
        month: Int
    ) {
        val nombreMes = Month.of(month)
            .getDisplayName(TextStyle.FULL, Locale.getDefault())
            .replaceFirstChar { it.uppercase() }

        tvPeriodo.text = "$nombreMes $year"
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun mostrarSelectorMes(tvPeriodo: TextView, userId: Int) {
        val dialog = DatePickerDialog(
            requireContext(),
            { _, year, month, _ ->
                selectedYear = year
                selectedMonth = month + 1 // DatePicker usa 0..11

                actualizarTextoPeriodo(tvPeriodo, selectedYear, selectedMonth)
                viewModel.cargarEstadisticasMensual(selectedYear, selectedMonth)
            },
            selectedYear,
            selectedMonth - 1,
            1
        )

        // Ocultar selector de día
        dialog.datePicker.findViewById<View>(
            Resources.getSystem().getIdentifier("day", "id", "android")
        )?.visibility = View.GONE

        dialog.show()
    }

    private fun refrescarDatos(){
        when (tipoStatsSeleccionado) {
            TipoStats.PUNTOS -> {
                viewModel.cargarPuntosStat(
                    year = selectedYear,
                    month = selectedMonth
                )
                viewModel.cargarPuntosPersonalStat()
            }
            TipoStats.TIPOS_MATERIAL -> {
                viewModel.cargarTiposResiduosPersonalStat()
                viewModel.cargarEstadisticasMensual(
                    selectedYear,
                    selectedMonth
                )
            }
        }
    }

    private fun actualizarGraficoBarras(stats: List<ResiduoStat>, chart: BarChart) {
        if (stats.isEmpty()) return // TODO: Agregar algún mensaje de retroalimentación al usuario así sabe por qué no se puede obtener la data

        val entradas = stats.mapIndexed { index, stat ->
            BarEntry(index.toFloat(), stat.cantidad.toFloat())
        }

        val listaDeColores =
            stats.map { stat -> ColorMapper.getColorPorResiduo(requireContext(), stat.nombre) }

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

    private fun actualizarGraficoTorta(
        stats: List<EstadisticaResiduo>,
        chart: PieChart
    ) {
        if (stats.isEmpty()){
            chart.clear()
            chart.setNoDataText("No hay datos para este período")
            chart.setNoDataTextColor(Color.GRAY)
            chart.invalidate()
            return
        }

        val entries = stats.map {
            PieEntry(it.total.toFloat(), it.tipo)
        }

        val colores = stats.map {
            ColorMapper.getColorPorResiduo(requireContext(), it.tipo)
        }

        val dataSet = PieDataSet(entries, null).apply {
            colors = colores
            sliceSpace = 2f
            valueTextSize = 12f
        }

        chart.data = PieData(dataSet).apply { setValueFormatter(PercentFormatter()) }

        chart.apply {
            setUsePercentValues(true)
            description.isEnabled = false
            legend.isEnabled = true
            setDrawEntryLabels(true)
            setEntryLabelColor(Color.BLACK)
            this.data = data
            notifyDataSetChanged()
            invalidate()
            animateY(800)
        }

    }
}