package com.example.estacion_residuos.ui.maps

import android.util.Log
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import com.example.estacion_residuos.data.remote.model.maps.RouteInfo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Polyline
import java.net.URL

class RecyclingMapDataLoader(private val lifecycleOwner: LifecycleOwner) {

    fun drawWalkingRoute(
        mapView: MapView,
        from: GeoPoint,
        to: GeoPoint,
        onRouteCalculated: (RouteInfo) -> Unit
    ) {
        mapView.overlays.removeAll { it is Polyline }

        lifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
            try {
                Log.d("RecyclingMap", "Calculando ruta desde $from a $to")

                // Request HTTP directo
                val url = "http://router.project-osrm.org/route/v1/foot/" +
                        "${from.longitude},${from.latitude};" +
                        "${to.longitude},${to.latitude}?" +
                        "overview=full&geometries=geojson"

                Log.d("RecyclingMap", "URL: $url")

                val response = URL(url).readText()
                val json = JSONObject(response)

                if (json.getString("code") != "Ok") {
                    Log.e("RecyclingMap", "Error OSRM: ${json.getString("code")}")
                    return@launch
                }

                val route = json.getJSONArray("routes").getJSONObject(0)
                val geometry = route.getJSONObject("geometry")
                val coordinates = geometry.getJSONArray("coordinates")

                val points = mutableListOf<GeoPoint>()
                for (i in 0 until coordinates.length()) {
                    val coord = coordinates.getJSONArray(i)
                    points.add(GeoPoint(coord.getDouble(1), coord.getDouble(0)))
                }

                val distance = route.getJSONArray("legs").getJSONObject(0).getDouble("distance") / 1000.0
                val duration = route.getJSONArray("legs").getJSONObject(0).getDouble("duration") / 60.0

                withContext(Dispatchers.Main) {
                    val polyline = Polyline().apply {
                        setPoints(points)
                        outlinePaint.color = android.graphics.Color.parseColor("#4CAF50")
                        outlinePaint.strokeWidth = 12f
                    }

                    mapView.overlays.add(polyline)
                    mapView.invalidate()

                    Log.d("RecyclingMap", "Ruta dibujada: $distance km, $duration min")

                    onRouteCalculated(
                        RouteInfo(
                            distanceKm = distance,
                            durationMinutes = duration.toInt()
                        )
                    )
                }
            } catch (e: Exception) {
                Log.e("RecyclingMap", "Error calculando ruta", e)
                withContext(Dispatchers.Main) {
                    android.widget.Toast.makeText(
                        mapView.context,
                        "Error al calcular ruta: ${e.message}",
                        android.widget.Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}