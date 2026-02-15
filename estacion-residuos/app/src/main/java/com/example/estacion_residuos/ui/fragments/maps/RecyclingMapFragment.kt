package com.example.estacion_residuos.ui.fragments.maps

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.location.LocationManager
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.annotation.RequiresPermission
import com.example.estacion_residuos.R
import com.example.estacion_residuos.data.remote.model.maps.RecyclingPoint
import com.example.estacion_residuos.data.remote.model.maps.RouteInfo
import com.example.estacion_residuos.ui.utils.LocationPermissionHelper
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import java.util.Locale
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import org.osmdroid.events.MapEventsReceiver
import org.osmdroid.views.overlay.MapEventsOverlay

class RecyclingMapFragment : Fragment(R.layout.fragment_recycling_map) {

    private lateinit var mapView: MapView
    private lateinit var locationManager: LocationManager
    private lateinit var permissionHelper: LocationPermissionHelper

    private val dataLoader by lazy {RecyclingMapDataLoader(viewLifecycleOwner) }
    private var userLocation: GeoPoint? = null
    private lateinit var routeInfoContainer: View
    private var selectedPoint: RecyclingPoint? = null
    private lateinit var tvRouteInfo: TextView

    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupMap(view)

        routeInfoContainer = view.findViewById(R.id.routeInfoContainer)
        tvRouteInfo = view.findViewById(R.id.tvRouteInfo)

        setupLocationManager()
        setupPermissionHelper()

        permissionHelper.checkAndRequest()
        addRecyclingMarkers()
        view.findViewById<View>(R.id.btnBack).setOnClickListener {
            // Intenta usar el NavController primero, si falla, usa el dispatcher de la actividad
            try {
                findNavController().popBackStack()
            } catch (e: Exception) {
                requireActivity().onBackPressedDispatcher.onBackPressed()
            }
        }
    }


    // ────────────────────────────────
    // MAP
    // ────────────────────────────────
    override fun onResume() {
        super.onResume()
        mapView.onResume()
    }

    override fun onPause() {
        super.onPause()
        mapView.onPause()
    }

    private fun setupMap(view: View) {
        mapView = view.findViewById(R.id.map)
        mapView.apply {
            setTileSource(TileSourceFactory.MAPNIK)
            setMultiTouchControls(true)
            controller.setZoom(15.0)
            controller.setCenter(RecyclingPointsProvider.firstPoint())
        }
    }

    @SuppressLint("ClickableViewAccessibility")
    private fun addRecyclingMarkers() {
        RecyclingPointsProvider.points.forEach { recyclingPoint ->

        val marker = Marker(mapView).apply {
            position = recyclingPoint.toGeoPoint()
            title = recyclingPoint.name
            setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)

            relatedObject = recyclingPoint
        }
        marker.setOnMarkerClickListener { m, _ ->
            hideRouteInfo()

            val selected = m.relatedObject as? RecyclingPoint
                ?: return@setOnMarkerClickListener true
            if (selectedPoint?.name == selected.name) {
                return@setOnMarkerClickListener true
            }

            selectedPoint = selected
            mapView.overlays
                .filterIsInstance<Marker>()
                .forEach { it.closeInfoWindow() }
            m.showInfoWindow()
            drawRouteTo(selected)
            true
        }
        mapView.overlays.add(marker)
        }
        val mapEventsOverlay = MapEventsOverlay(object : MapEventsReceiver {
            override fun singleTapConfirmedHelper(p: GeoPoint?): Boolean {
                hideRouteInfo()
                mapView.overlays
                    .filterIsInstance<Marker>()
                    .forEach { it.closeInfoWindow() }
                return false
            }

            override fun longPressHelper(p: GeoPoint?): Boolean = false
        })

        mapView.overlays.add(mapEventsOverlay)
        mapView.invalidate()
    }

    private fun drawRouteTo(destination: RecyclingPoint) {
        val origin = userLocation ?: return

        dataLoader.drawWalkingRoute(
            mapView = mapView,
            from = origin,
            to = destination.toGeoPoint()
        ) { routeInfo ->
            showRouteInfo(routeInfo)
        }
    }

    // ────────────────────────────────
    // UI
    // ────────────────────────────────
    private fun showRouteInfo(routeInfo: RouteInfo) {
        val distance =
            if (routeInfo.distanceKm < 1)
                "${(routeInfo.distanceKm * 1000).toInt()} m"
            else
                String.format(Locale.US, "%.1f km", routeInfo.distanceKm)

        val minutes = routeInfo.durationMinutes
        val time =
            if (minutes >= 60) {
                val h = minutes / 60
                val m = minutes % 60
                if (m > 0) "${h} h ${m} min" else "${h} h"
            } else {
                "$minutes min"
            }

        tvRouteInfo.text = "🚶‍♂️ A pie · $distance · ⌛ $time"

        if (routeInfoContainer.visibility != View.VISIBLE) {
            routeInfoContainer.apply {
                visibility = View.VISIBLE
                alpha = 0f
                translationY = height.toFloat()
                animate()
                    .alpha(1f)
                    .translationY(0f)
                    .setDuration(250)
                    .start()
            }
        }
    }



    // ────────────────────────────────
    // LOCATION
    // ────────────────────────────────

    private fun setupLocationManager() {
        locationManager =
            requireContext().getSystemService(Context.LOCATION_SERVICE) as LocationManager
    }
    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    private fun setupPermissionHelper() {
        permissionHelper = LocationPermissionHelper(
            fragment = this,
            onPermissionGranted =  { showUserLocation() },
            onPermissionDenied = { showPermissionDeniedMessage() }
        )
    }

    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    private fun showUserLocation() {
        val location =
            locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER) ?: return

        userLocation = GeoPoint(location.latitude, location.longitude)

        val marker = Marker(mapView).apply {
            position = userLocation!!
            title = "Tu ubicación"
            setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
        }

        mapView.overlays.add(marker)
    }

    private fun showPermissionDeniedMessage() {
        Toast.makeText(
            requireContext(),
            "Activá la ubicación para calcular rutas",
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun hideRouteInfo() {
        if (routeInfoContainer.isVisible) {
            routeInfoContainer.animate()
                .alpha(0f)
                .translationY(routeInfoContainer.height.toFloat())
                .setDuration(200)
                .withEndAction {
                    routeInfoContainer.visibility = View.GONE
                }
                .start()
        }
    }

    private object RecyclingPointsProvider {

        val points = listOf(
            RecyclingPoint(
                name = "Facultad de Informática",
                latitude = -34.903597,
                longitude = -57.935704
            ),
            RecyclingPoint(
                name = "Facultad de Odontología",
                latitude = -34.909215,
                longitude = -57.943107
            ),
            RecyclingPoint(
                name = "Puesto Hipódromo",
                latitude = -34.900652,
                longitude = -57.948403
            ),
            RecyclingPoint(
                name = "Plaza San Martín",
                latitude = -34.914815,
                longitude = -57.948468
            )
        )
        fun firstPoint(): GeoPoint = points.first().toGeoPoint()
    }

}
