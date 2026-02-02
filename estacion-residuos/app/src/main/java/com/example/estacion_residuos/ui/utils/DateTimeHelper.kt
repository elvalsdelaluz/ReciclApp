package com.example.estacion_residuos.ui.utils

import java.time.LocalDate
import java.time.ZoneId
import java.util.Calendar
import java.util.Date

object DateTimeHelper {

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

     fun calcularRangoMes(year: Int, month: Int): Pair<Long, Long> {
        val zone = ZoneId.systemDefault()

        val inicio = LocalDate.of(year, month, 1)
            .atStartOfDay(zone)
            .toInstant()
            .toEpochMilli()

        val fin = LocalDate.of(year, month, 1)
            .plusMonths(1)
            .atStartOfDay(zone)
            .toInstant()
            .toEpochMilli() - 1

        return inicio to fin
    }

    fun rangoMesPasado(): Pair<Date, Date> {
        val mesPasado = LocalDate.now().minusMonths(1)

        val (inicio, fin) = calcularRangoMes(
            mesPasado.year,
            mesPasado.monthValue
        )

        return Date(inicio) to Date(fin)
    }

}