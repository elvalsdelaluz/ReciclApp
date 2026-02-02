package com.example.estacion_residuos.ui.maps

import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.model.LatLng

interface MapDataLoader {
    fun loadRecyclingPoints(map: GoogleMap)
    fun loadRoutes(map: GoogleMap, userLocation: LatLng)
}