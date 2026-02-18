package com.example.estacion_residuos.ui.maps

import android.Manifest
import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.annotation.RequiresPermission
import com.example.estacion_residuos.R
import com.example.estacion_residuos.data.remote.model.maps.RecyclingPoint
import com.example.estacion_residuos.data.remote.model.maps.RouteInfo
import com.example.estacion_residuos.ui.utils.LocationPermissionHelper
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import java.util.Locale
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import com.example.estacion_residuos.data.remote.model.maps.RecyclingPointsProvider
import org.osmdroid.events.MapEventsReceiver
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.overlay.MapEventsOverlay
import org.osmdroid.views.overlay.mylocation.GpsMyLocationProvider
import org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay

class RecyclingMapFragment : Fragment(R.layout.fragment_recycling_map) {

    private lateinit var mapView: MapView
    private lateinit var myLocationOverlay: MyLocationNewOverlay
    private lateinit var permissionHelper: LocationPermissionHelper

    private lateinit var viewModel: MapsViewModel
    private lateinit var dataLoader: RecyclingMapDataLoader

    private lateinit var routeInfoContainer: View
    private lateinit var tvRouteInfo: TextView
    private var selectedPoint: RecyclingPoint? = null

    @RequiresPermission(
        allOf = [
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ]
    )
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        mapView = view.findViewById(R.id.map)
        routeInfoContainer = view.findViewById(R.id.routeInfoContainer)
        tvRouteInfo = view.findViewById(R.id.tvRouteInfo)

        dataLoader = RecyclingMapDataLoader(viewLifecycleOwner)

        val remoteDataSource = RouteInMaps(requireContext())
        viewModel = MapsViewModel(remoteDataSource)

        dataLoader.observeRoute(
            mapView = mapView,
            routeFlow = viewModel.routeState
        ) { routeInfo ->
            showRouteInfo(routeInfo)
        }

        setupMap()
        setupPermissionHelper()
        permissionHelper.checkAndRequest()
        addRecyclingMarkers()

        view.findViewById<ImageView>(R.id.btnBack).setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }
    }

    override fun onResume() {
        super.onResume()
        mapView.onResume()
    }

    override fun onPause() {
        super.onPause()
        mapView.onPause()
    }

    private fun setupMap() {
        mapView.apply {
            setTileSource(TileSourceFactory.MAPNIK)
            setMultiTouchControls(true)
            controller.setZoom(15.0)
            controller.setCenter(RecyclingPointsProvider.firstPoint())
        }

        myLocationOverlay = MyLocationNewOverlay(
            GpsMyLocationProvider(requireContext()),
            mapView
        )

        myLocationOverlay.enableMyLocation()
        myLocationOverlay.enableFollowLocation()

        mapView.overlays.add(myLocationOverlay)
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

        val location = myLocationOverlay.myLocation ?: return
        val origin = GeoPoint(location.latitude, location.longitude)

        viewModel.loadRoute(
            from = origin,
            to = destination.toGeoPoint()
        )
    }

    private fun setupPermissionHelper() {
        permissionHelper = LocationPermissionHelper(
            caller = this,
            contextProvider = { requireContext() },
            onPermissionGranted = { enableUserLocation() },
            onPermissionDenied = { showPermissionDeniedMessage() }
        )
    }

    private fun enableUserLocation() {
        myLocationOverlay.enableMyLocation()
        myLocationOverlay.enableFollowLocation()
    }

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

        if (!routeInfoContainer.isVisible) {
            routeInfoContainer.visibility = View.VISIBLE
        }
    }

    private fun hideRouteInfo() {
        routeInfoContainer.visibility = View.GONE
    }

    private fun showPermissionDeniedMessage() {
        Toast.makeText(
            requireContext(),
            "Activá la ubicación para calcular rutas",
            Toast.LENGTH_SHORT
        ).show()
    }
}
