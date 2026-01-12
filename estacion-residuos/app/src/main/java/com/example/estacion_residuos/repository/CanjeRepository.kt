package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.remote.model.canje.Canje

class CanjeRepository {

    val listaDeCanjesMockup = listOf(
        Canje("2025-01-03T10:15:00", "Cafetería 30% OFF", 1, "Descuento válido en cafeterías adheridas"),
        Canje("2025-01-10T12:30:00", "2x1 en bebidas", 3, "Aplica en bebidas frías y calientes"),
        Canje("2025-01-18T09:45:00", "Desayuno gratis", 5, "Incluye café y medialuna"),
        Canje("2025-01-25T16:20:00", "Café gratis", 2, null),
        Canje("2025-02-02T11:00:00", "20% OFF panadería", 4, "Solo panificados artesanales"),
        Canje("2025-02-08T14:10:00", "Cupón supermercado $500", 6, "No acumulable con otras promos"),
        Canje("2025-02-13T18:40:00", "10% OFF librería", 12, "Libros y útiles escolares"),
        Canje("2025-02-20T20:00:00", "Cine 2x1", 8, "Funciones de lunes a jueves"),
        Canje("2025-02-27T13:25:00", "Hamburguesa gratis", 10, "Incluye opción vegetariana"),
        Canje("2025-03-03T10:50:00", "Descuento en verdulería", 7, "Productos de estación"),
        Canje("2025-03-10T19:15:00", "Promo pizza mediana", 9, "Sabores clásicos"),
        Canje("2025-03-15T15:30:00", "30% OFF indumentaria", 11, "Ropa urbana seleccionada"),
        Canje("2025-03-20T08:45:00", "Voucher transporte", 14, "Uso en transporte público"),
        Canje("2025-03-25T17:00:00", "Entrada museo", 13, "Museos municipales"),
        Canje("2025-03-30T21:10:00", "Kit reutilizable", 15, "Bolsa + sorbete reutilizable"),

        Canje("2025-04-02T09:00:00", "Bolsa reutilizable", 5, "Material reciclado"),
        Canje("2025-04-06T11:40:00", "Botella térmica", 8, "Mantiene temperatura 12 hs"),
        Canje("2025-04-10T16:55:00", "Descuento ferretería", 6, "Herramientas manuales"),
        Canje("2025-04-15T18:20:00", "Planta aromática", 10, "Albahaca o menta"),
        Canje("2025-04-20T14:30:00", "Entradas teatro", 12, "Funciones comunitarias"),
        Canje("2025-04-25T10:10:00", "Productos eco", 9, "Línea sustentable"),
        Canje("2025-05-01T12:00:00", "Recarga SUBE", 7, "Crédito $300"),
        Canje("2025-05-06T17:45:00", "Kit compostaje", 11, "Uso doméstico"),
        Canje("2025-05-12T09:35:00", "Mochila ecológica", 14, "Tela reciclada"),
        Canje("2025-05-18T20:50:00", "Curso sustentabilidad", 16, "Modalidad online")
    )
    suspend fun getCanjesHistorico(): List<Canje> {
        return listaDeCanjesMockup
    }

    suspend fun getCanjesPorPeriodo(periodo: String): List<Canje>{
        return listaDeCanjesMockup.subList(3, 10)
    }
}
