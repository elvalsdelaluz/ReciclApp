package com.example.estacion_residuos.ui.maps

import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.gms.maps.model.PolylineOptions
import android.graphics.Color

class RecyclingMapDataLoader : MapDataLoader {

    // Lista de estaciones
     val recyclingStations = listOf(
        LatLng(-34.903194, -57.936978) to "Facultad de Informática",
        LatLng(-34.906070, -57.939601) to "Cuartel de Bomberos",
        LatLng(-34.908914, -57.943025) to "Facultad de Odontología"
    )

    // Agrega marcadores
    override fun loadRecyclingPoints(map: GoogleMap) {
        recyclingStations.forEach { (coords, title) ->
            map.addMarker(
                MarkerOptions()
                    .position(coords)
                    .title(title)
            )
        }
    }

    // Dibuja rutas simples desde la ubicación del usuario hacia cada estación
    override fun loadRoutes(map: GoogleMap, userLocation: LatLng) {
        recyclingStations.forEach { (coords, _) ->
            map.addPolyline(
                PolylineOptions()
                    .add(userLocation, coords)
                    .color(Color.GREEN)
                    .width(6f)
            )
        }
    }

     fun firstStationCoordinates(): LatLng = recyclingStations.first().first
}
