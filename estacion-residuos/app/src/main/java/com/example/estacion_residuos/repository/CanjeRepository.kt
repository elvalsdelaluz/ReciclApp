package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.local.dao.CanjeDao
import com.example.estacion_residuos.data.local.db.DatabaseProvider
import com.example.estacion_residuos.data.local.entities.Canje

class CanjeRepository (private val canjeDao: CanjeDao){

    fun llenarBD(){
        val listaDeCanjesMockup = arrayOf(
            Canje(
                timestamp = "2025-01-01T08:00",
                titulo = "Café gratis",
                puntosUsados = 50,
                descripcion = "Café chico en cafetería"
            ),
            Canje(
                timestamp = "2025-01-02T09:30",
                titulo = "Descuento supermercado",
                puntosUsados = 120,
                descripcion = "10% en compras"
            ),
            Canje(
                timestamp = "2025-01-03T10:15",
                titulo = "Entrada cine",
                puntosUsados = 200,
                descripcion = "Entrada 2D"
            ),
            Canje(
                timestamp = "2025-01-04T11:00",
                titulo = "Hamburguesa",
                puntosUsados = 180,
                descripcion = "Hamburguesa simple"
            ),
            Canje(
                timestamp = "2025-01-05T12:20",
                titulo = "Postre gratis",
                puntosUsados = 70,
                descripcion = "Postre a elección"
            ),
            Canje(
                timestamp = "2025-01-06T13:45",
                titulo = "Bebida gratis",
                puntosUsados = 40,
                descripcion = "Bebida sin alcohol"
            ),
            Canje(
                timestamp = "2025-01-07T14:10",
                titulo = "Combo cine",
                puntosUsados = 350,
                descripcion = "Entrada + pochoclos"
            ),
            Canje(
                timestamp = "2025-01-08T15:30",
                titulo = "Pasaje urbano",
                puntosUsados = 90,
                descripcion = "Viaje en colectivo"
            ),
            Canje(
                timestamp = "2025-01-09T16:00",
                titulo = "Lavado de auto",
                puntosUsados = 400,
                descripcion = "Lavado exterior"
            ),
            Canje(
                timestamp = "2025-01-10T17:25",
                titulo = "Pizza",
                puntosUsados = 300,
                descripcion = "Pizza muzzarella"
            ),
            Canje(
                timestamp = "2025-01-11T18:40",
                titulo = "Helado",
                puntosUsados = 110,
                descripcion = "Helado 2 bochas"
            ),
            Canje(
                timestamp = "2025-01-12T09:00",
                titulo = "Entrada teatro",
                puntosUsados = 250,
                descripcion = "Función local"
            ),
            Canje(
                timestamp = "2025-01-13T10:50",
                titulo = "Libro usado",
                puntosUsados = 220,
                descripcion = "Libro a elección"
            ),
            Canje(
                timestamp = "2025-01-14T11:35",
                titulo = "Auriculares",
                puntosUsados = 600,
                descripcion = "Auriculares básicos"
            ),
            Canje(
                timestamp = "2025-01-15T12:15",
                titulo = "Merienda",
                puntosUsados = 95,
                descripcion = "Café + medialuna"
            ),
            Canje(
                timestamp = "2025-01-16T13:00",
                titulo = "Gift card",
                puntosUsados = 500,
                descripcion = "Gift card $1000"
            ),
            Canje(
                timestamp = "2025-01-17T14:45",
                titulo = "Remera",
                puntosUsados = 450,
                descripcion = "Remera estampada"
            ),
            Canje(
                timestamp = "2025-01-18T15:20",
                titulo = "Descuento farmacia",
                puntosUsados = 130,
                descripcion = "15% de descuento"
            ),
            Canje(
                timestamp = "2025-01-19T16:10",
                titulo = "Carga SUBE",
                puntosUsados = 160,
                descripcion = "Carga transporte"
            ),
            Canje(
                timestamp = "2025-01-20T17:55",
                titulo = "Cuaderno",
                puntosUsados = 80,
                descripcion = "Cuaderno A4"
            ),
            Canje(
                timestamp = "2025-01-21T18:30",
                titulo = "Bolsa ecológica",
                puntosUsados = 60,
                descripcion = "Bolsa reutilizable"
            ),
            Canje(
                timestamp = "2025-01-22T09:40",
                titulo = "Entrada museo",
                puntosUsados = 100,
                descripcion = "Museo municipal"
            ),
            Canje(
                timestamp = "2025-01-23T10:25",
                titulo = "Planta",
                puntosUsados = 140,
                descripcion = "Planta ornamental"
            ),
            Canje(
                timestamp = "2025-01-24T11:10",
                titulo = "Taza",
                puntosUsados = 90,
                descripcion = "Taza cerámica"
            ),
            Canje(
                timestamp = "2025-01-25T12:00",
                titulo = "Entrada recital",
                puntosUsados = 700,
                descripcion = "Recital local"
            )
        )
        canjeDao.insertAll(*listaDeCanjesMockup)
    }
    suspend fun getCanjesHistorico(): List<Canje> {
        llenarBD()
        return canjeDao.getAll()
    }

    suspend fun getCanjesPorPeriodo(periodo: String): List<Canje>{
        return listOf(
            Canje(
                timestamp = "2025-01-23T10:25",
                titulo = "Planta",
                puntosUsados = 140,
                descripcion = "Planta ornamental"
            ),
            Canje(
                timestamp = "2025-01-24T11:10",
                titulo = "Taza",
                puntosUsados = 90,
                descripcion = "Taza cerámica"
            ),
            Canje(
                timestamp = "2025-01-25T12:00",
                titulo = "Entrada recital",
                puntosUsados = 700,
                descripcion = "Recital local"
            )
        )
    }
}
