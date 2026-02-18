package com.example.estacion_residuos.ui.maps

import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import com.example.estacion_residuos.data.remote.model.maps.RouteInfo
import kotlinx.coroutines.launch
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Polyline


import kotlinx.coroutines.flow.StateFlow

class RecyclingMapDataLoader(
    private val lifecycleOwner: LifecycleOwner
) {

    fun observeRoute(
        mapView: MapView,
        routeFlow: StateFlow<RouteInfo?>,
        onRouteCalculated: (RouteInfo) -> Unit
    ) {
        lifecycleOwner.lifecycleScope.launch {
            routeFlow.collect { route ->
                route ?: return@collect

                drawRoute(mapView, route)
                onRouteCalculated(route)
            }
        }
    }

    private fun drawRoute(
        mapView: MapView,
        route: RouteInfo
    ) {
        mapView.overlays.removeAll { it is Polyline }

        val polyline = Polyline().apply {
            setPoints(route.points?: emptyList())
            outlinePaint.strokeWidth = 8f
        }

        mapView.overlays.add(polyline)
        mapView.invalidate()
    }
}
