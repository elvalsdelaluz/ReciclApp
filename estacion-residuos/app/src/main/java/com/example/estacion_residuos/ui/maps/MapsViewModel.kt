package com.example.estacion_residuos.ui.maps

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.remote.model.maps.RouteInfo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.osmdroid.util.GeoPoint

class MapsViewModel(
    private val remoteDataSource: RouteInMaps
) : ViewModel() {

    private val _routeState = MutableStateFlow<RouteInfo?>(null)
    val routeState: StateFlow<RouteInfo?> = _routeState

    fun loadRoute(from: GeoPoint, to: GeoPoint) {
        viewModelScope.launch {
            val route = remoteDataSource.getWalkingRoute(from, to)
            _routeState.value = route
        }
    }
}
