package com.example.estacion_residuos.ui.fragments.maps

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.estacion_residuos.R
import com.example.estacion_residuos.ui.maps.MapDataLoader
import com.example.estacion_residuos.ui.maps.RecyclingMapDataLoader
import com.example.estacion_residuos.ui.utils.LocationPermissionHelper
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment

class RecyclingMapFragment(
    private val dataLoader: MapDataLoader = RecyclingMapDataLoader()
) : Fragment(R.layout.fragment_recycling_map_dialog), OnMapReadyCallback {

    private lateinit var map: GoogleMap
    private lateinit var permissionHelper: LocationPermissionHelper

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        permissionHelper = LocationPermissionHelper(
            this,
            onPermissionGranted = { enableUserLocation() },
            onPermissionDenied = { showPermissionDeniedMessage() }
        )

        val mapFragment = childFragmentManager.findFragmentById(R.id.mapFragment) as? SupportMapFragment
        mapFragment?.getMapAsync(this)
    }

    override fun onMapReady(googleMap: GoogleMap) {
        map = googleMap
        map.uiSettings.isZoomControlsEnabled = true

        permissionHelper.checkAndRequest() // tu helper de permisos
        dataLoader.loadRecyclingPoints(map)

        // Solo podemos dibujar rutas si tenemos la ubicación del usuario
        enableUserLocation()
    }
    @SuppressLint("MissingPermission")
    private fun enableUserLocation() {
        map.isMyLocationEnabled = true
    }

    private fun showPermissionDeniedMessage() {
        Toast.makeText(requireContext(), "Activá la ubicación para ver puntos cercanos", Toast.LENGTH_SHORT).show()
    }

}
