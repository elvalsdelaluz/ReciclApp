package com.example.estacion_residuos.ui.utils

import java.util.Calendar
import java.util.Date

class DateTimeHelper {

    fun ahora(): Date = Date()


    fun inicioHoy(): Date {
        val cal = Calendar.getInstance()
        resetHora(cal)
        return cal.time
    }

    fun inicioSemana(): Date {
        val cal = Calendar.getInstance()
        cal.set(Calendar.DAY_OF_WEEK, cal.firstDayOfWeek)
        resetHora(cal)
        return cal.time
    }

    fun inicioMes(): Date {
        val cal = Calendar.getInstance()
        cal.set(Calendar.DAY_OF_MONTH, 1)
        resetHora(cal)
        return cal.time
    }

    private fun resetHora(cal: Calendar) {
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
    }

}