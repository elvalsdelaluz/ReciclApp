package com.example.estacion_residuos.ui.maps

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.location.LocationManager
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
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
import org.osmdroid.events.MapEventsReceiver
import org.osmdroid.views.overlay.MapEventsOverlay

class RecyclingMapActivity : AppCompatActivity() {

    private lateinit var mapView: MapView
    private lateinit var locationManager: LocationManager
    private lateinit var permissionHelper: LocationPermissionHelper

    private val dataLoader by lazy { RecyclingMapDataLoader(this) }
    private var userLocation: GeoPoint? = null
    private lateinit var routeInfoContainer: View
    private var selectedPoint: RecyclingPoint? = null
    private lateinit var tvRouteInfo: TextView

    private val locationListener = object : android.location.LocationListener {
        override fun onLocationChanged(location: android.location.Location) {
            setUserLocation(location)
        }

        override fun onStatusChanged(provider: String?, status: Int, extras: Bundle?) {}

        override fun onProviderEnabled(provider: String) {
            // GPS/Network se activó - pedí ubicación de nuevo
            Toast.makeText(this@RecyclingMapActivity, "Ubicación activada", Toast.LENGTH_SHORT).show()
            if (hasLocationPermission()) {
                requestLocationUpdates()
            }
        }

        override fun onProviderDisabled(provider: String) {
            // GPS/Network se desactivó - limpiá el marcador
            Toast.makeText(this@RecyclingMapActivity, "Ubicación desactivada", Toast.LENGTH_SHORT).show()
            userLocation = null

            //Borro la ubicación del usuario
            mapView.overlays.removeAll { it is Marker && (it as Marker).title == "Tu ubicación" }

            // Borro las rutas dibujadas
            mapView.overlays.removeAll { it is org.osmdroid.views.overlay.Polyline }

            // Ocultá el contenedor de info de ruta
            hideRouteInfo()

            mapView.invalidate()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        org.osmdroid.config.Configuration.getInstance().userAgentValue = packageName

        setContentView(R.layout.fragment_recycling_map)

        routeInfoContainer = findViewById(R.id.routeInfoContainer)
        tvRouteInfo = findViewById(R.id.tvRouteInfo)

        setupMap()
        setupLocationManager()
        setupPermissionHelper()

        permissionHelper.checkAndRequest()
        addRecyclingMarkers()

        findViewById<ImageView>(R.id.btnBack).setOnClickListener {
            finish()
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

    override fun onDestroy() {
        super.onDestroy()
        try {
            locationManager.removeUpdates(locationListener)
        } catch (e: Exception) {
            // Por si no se había registrado
        }
        mapView.onDetach()
    }

    private fun setupMap() {
        mapView = findViewById(R.id.map)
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
                mapView.overlays.filterIsInstance<Marker>().forEach { it.closeInfoWindow() }
                m.showInfoWindow()
                drawRouteTo(selected)
                true
            }
            mapView.overlays.add(marker)
        }

        val mapEventsOverlay = MapEventsOverlay(object : MapEventsReceiver {
            override fun singleTapConfirmedHelper(p: GeoPoint?): Boolean {
                hideRouteInfo()
                mapView.overlays.filterIsInstance<Marker>().forEach { it.closeInfoWindow() }
                return false
            }

            override fun longPressHelper(p: GeoPoint?): Boolean = false
        })

        mapView.overlays.add(mapEventsOverlay)
        mapView.invalidate()
    }

    private fun drawRouteTo(destination: RecyclingPoint) {
        // Verificá permisos antes de intentar usar la ubicación
        if (!hasLocationPermission()) {
            // Si no tiene permisos, pedílos de nuevo
            permissionHelper.checkAndRequest()
            Toast.makeText(
                this,
                "Necesitamos acceso a tu ubicación para mostrar la ruta",
                Toast.LENGTH_LONG
            ).show()
            return
        }
        val origin = userLocation ?: run {
            Toast.makeText(
                this,
                "Activá la ubicación para ver la ruta",
                Toast.LENGTH_SHORT
            ).show()
            return
        }
        dataLoader.drawWalkingRoute(
            mapView = mapView,
            from = origin,
            to = destination.toGeoPoint()
        ) { routeInfo ->
            showRouteInfo(routeInfo)
        }
    }
    // Nueva función helper para verificar permisos
    private fun hasLocationPermission(): Boolean {
        return (androidx.core.content.ContextCompat.checkSelfPermission(
            this,
            android.Manifest.permission.ACCESS_FINE_LOCATION
        ) == android.content.pm.PackageManager.PERMISSION_GRANTED) ||
                (androidx.core.content.ContextCompat.checkSelfPermission(
                    this,
                    android.Manifest.permission.ACCESS_COARSE_LOCATION
                ) == android.content.pm.PackageManager.PERMISSION_GRANTED)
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
        val time = when {
            minutes >= 60 -> {
                val h = minutes / 60
                val m = minutes % 60
                if (m > 0) "${h} h ${m} min" else "${h} h"
            }
            else -> "$minutes min"
        }

        tvRouteInfo.text = "🚶‍♂️ A pie · $distance · ⌛ $time"

        if (routeInfoContainer.visibility != View.VISIBLE) {
            routeInfoContainer.apply {
                visibility = View.VISIBLE
                alpha = 0f
                translationY = height.toFloat()
                animate().alpha(1f).translationY(0f).setDuration(250).start()
            }
        }
    }

    private fun hideRouteInfo() {
        if (routeInfoContainer.isVisible) {
            routeInfoContainer.animate()
                .alpha(0f)
                .translationY(routeInfoContainer.height.toFloat())
                .setDuration(200)
                .withEndAction { routeInfoContainer.visibility = View.GONE }
                .start()
        }
    }

    // ────────────────────────────────
    // LOCATION
    // ────────────────────────────────

    private fun setupLocationManager() {
        locationManager = getSystemService(Context.LOCATION_SERVICE) as LocationManager
    }

    private fun setupPermissionHelper() {
        permissionHelper = LocationPermissionHelper(
            caller = this,
            contextProvider = { this },
            onPermissionGranted = { showUserLocation() },
            onPermissionDenied = { showPermissionDeniedMessage() }
        )
    }

    @SuppressLint("MissingPermission")
    private fun showUserLocation() {
        // Intentar obtener la última ubicación conocida de CUALQUIER proveedor
       // val lastKnown = locationManager.getProviders(true).firstNotNullOfOrNull { provider ->
         //   locationManager.getLastKnownLocation(provider)
        //}

        val lastKnown = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER)
            ?: locationManager.getLastKnownLocation(LocationManager.NETWORK_PROVIDER)


        if (lastKnown != null) {
            setUserLocation(lastKnown)
        }else {
            // Solo mostrá el toast si no encontraste ubicación
            Toast.makeText(this, "Buscando tu ubicación...", Toast.LENGTH_SHORT).show()
        }

        requestLocationUpdates()
    }
    @SuppressLint("MissingPermission")
    private fun requestLocationUpdates() {
        // Primero limpiá cualquier listener previo para evitar acumulación
        try {
            locationManager.removeUpdates(locationListener)
        } catch (e: Exception) {
            Log.e("RecyclingMap", "Error removing previous updates", e)
        }

        // Ahora registrá nuevos listeners
        try {
            if (locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)) {
                locationManager.requestLocationUpdates(
                    LocationManager.NETWORK_PROVIDER,
                    2000L,  //  Cada 2 segundos (no 0L)
                    5f,     //  Cada 5 metros (no 0f)
                    locationListener
                )
            }
        } catch (e: Exception) {
            Log.e("RecyclingMap", "Error requesting network updates", e)
        }

        try {
            if (locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {
                locationManager.requestLocationUpdates(
                    LocationManager.GPS_PROVIDER,
                    2000L,  // Cada 2 segundos
                    5f,     // Cada 5 metros
                    locationListener
                )
            }
        } catch (e: Exception) {
            Log.e("RecyclingMap", "Error requesting GPS updates", e)
        }

    }

    private fun setUserLocation(location: android.location.Location) {
        userLocation = GeoPoint(location.latitude, location.longitude)

        // Eliminamos el marcador previo para que no se duplique al caminar
        mapView.overlays.removeAll { it is Marker && it.title == "Tu ubicación" }

        val marker = Marker(mapView).apply {
            position = userLocation!!
            title = "Tu ubicación"
            setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
            //icon = ContextCompat.getDrawable(this@RecyclingMapActivity, R.drawable.tu_icono)  //para cambiar de icono
        }

        mapView.overlays.add(marker)

        // --- CRUCIAL ---
        mapView.invalidate() // Esto obliga al mapa a redibujarse inmediatamente

        // Centrar solo si es la primera vez que recibimos la ubicación
        if (mapView.tag == null) {
            mapView.controller.animateTo(userLocation)
            mapView.tag = "CENTRADO"
        }
    }

    private fun showPermissionDeniedMessage() {
        Toast.makeText(this, "Activá la ubicación para calcular rutas", Toast.LENGTH_SHORT).show()
    }

    // ────────────────────────────────
    // DATA PROVIDER
    // ────────────────────────────────

    private object RecyclingPointsProvider {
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
            ),
        )

        fun firstPoint(): GeoPoint = points.first().toGeoPoint()
    }
}