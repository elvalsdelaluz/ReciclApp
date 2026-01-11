package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.remote.model.canje.Canje

class CanjeRepository {

    suspend fun getCanjesHistorico(): List<Canje> {
        // Mockup
        return listOf(
            Canje("2025-01-03", 1, "Cafetería 30% OFF"),
            Canje("2025-01-10", 3, "Descuento 2x1 en bebidas"),
            Canje("2025-01-18", 5, "Combo desayuno gratis"),
            Canje("2025-01-25", 2, "Café gratis"),
            Canje("2025-02-02", 4, "20% OFF en panadería"),
            Canje("2025-02-08", 6, "Cupón supermercado $500"),
            Canje("2025-02-13", 12, "10% OFF en librería"),
            Canje("2025-02-20", 8, "Entrada cine 2x1"),
            Canje("2025-02-27", 10, "Hamburguesa gratis"),
            Canje("2025-03-03", 7, "Descuento en verdulería"),
            Canje("2025-03-10", 9, "Promo pizza mediana"),
            Canje("2025-03-15", 11, "30% OFF en indumentaria"),
            Canje("2025-03-20", 14, "Voucher transporte público"),
            Canje("2025-03-25", 13, "Entrada museo gratis"),
            Canje("2025-03-30", 15, "Kit reutilizable ecológico"),
            Canje("2025-04-02", 5, "Bolsa reutilizable"),
        Canje("2025-04-06", 8, "Botella térmica"),
        Canje("2025-04-10", 6, "Descuento en ferretería"),
        Canje("2025-04-15", 10, "Planta aromática"),
        Canje("2025-04-20", 12, "Entradas teatro comunitario"),
        Canje("2025-04-25", 9, "Descuento en productos eco"),
        Canje("2025-05-01", 7, "Recarga SUBE $300"),
        Canje("2025-05-06", 11, "Kit compostaje hogareño"),
        Canje("2025-05-12", 14, "Mochila ecológica"),
        Canje("2025-05-18", 16, "Curso online sustentabilidad")
        )
    }
}
