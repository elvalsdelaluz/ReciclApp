package com.example.estacion_residuos.ui.utils

import android.app.DatePickerDialog
import android.content.Context
import android.content.res.Resources
import android.view.View
import java.text.DateFormatSymbols
import java.util.Locale
import java.util.Calendar

object DatePickerHelper {

    fun obtenerFechaActual(): Pair<Int, Int> {
        val calendar = Calendar.getInstance()
        return Pair(
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH) + 1
        )
    }

    /**
     * Muestra un DatePickerDialog configurado para seleccionar solo Mes y Año.
     */
    fun mostrarSelectorMes(
        context: Context,
        currentYear: Int,
        currentMonth: Int,
        onDateSelected: (year: Int, month: Int) -> Unit
    ) {
        val dialog = DatePickerDialog(
            context,
            { _, year, month, _ ->
                // month viene de 0..11, sumamos 1 para el estándar 1..12
                onDateSelected(year, month + 1)
            },
            currentYear,
            currentMonth - 1, // Restamos 1 porque DatePicker usa 0..11
            1
        )

        // Intentar ocultar el selector de día mediante reflexión/recursos del sistema
        try {
            val daySpinnerId = Resources.getSystem().getIdentifier("day", "id", "android")
            if (daySpinnerId != 0) {
                dialog.datePicker.findViewById<View>(daySpinnerId)?.visibility = View.GONE
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }

        dialog.show()
    }


    fun obtenerTextoPeriodo(year: Int, month: Int): String { //formatea el texto para que el selector muestre el mes y año
        val mesNombre = DateFormatSymbols(Locale("es", "ES")).months[month - 1]
        return "${mesNombre.replaceFirstChar { it.uppercase() }} $year"
    }
}