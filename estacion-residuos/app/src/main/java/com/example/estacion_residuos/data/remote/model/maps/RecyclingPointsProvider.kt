package com.example.estacion_residuos.data.remote.model.maps

import org.osmdroid.util.GeoPoint

object RecyclingPointsProvider {

    val points = listOf(
        RecyclingPoint(
            name = "Estación Informática",
            latitude = -34.913,
            longitude = -57.9495
        ),
        RecyclingPoint(
            name = "Estación Ingeniería",
            latitude = -34.915,
            longitude = -57.951
        )
    )
    fun firstPoint(): GeoPoint = points.first().toGeoPoint()

}
