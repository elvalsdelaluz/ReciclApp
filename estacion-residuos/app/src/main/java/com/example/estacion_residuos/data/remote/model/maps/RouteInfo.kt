package com.example.estacion_residuos.data.remote.model.maps

import org.osmdroid.util.GeoPoint

data class RouteInfo(
    val distanceKm: Double,
    val durationMinutes: Int,
    val points: List<GeoPoint>?
)
