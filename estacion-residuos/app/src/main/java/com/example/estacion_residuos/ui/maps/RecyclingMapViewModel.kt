package com.example.estacion_residuos.ui.maps

import androidx.lifecycle.ViewModel
import com.example.estacion_residuos.data.remote.model.maps.RecyclingPoint
import com.example.estacion_residuos.data.remote.model.maps.RouteInfo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import org.osmdroid.util.GeoPoint

class RecyclingMapViewModel : ViewModel() {

    private val _selectedPoint = MutableStateFlow<RecyclingPoint?>(null)
    val selectedPoint: StateFlow<RecyclingPoint?> = _selectedPoint

    private val _routeInfo = MutableStateFlow<RouteInfo?>(null)
    val routeInfo: StateFlow<RouteInfo?> = _routeInfo

    private val _originPoint = MutableStateFlow<GeoPoint?>(null)
    val originPoint: StateFlow<GeoPoint?> = _originPoint

    fun setOriginPoint(origin: GeoPoint) {
        _originPoint.value = origin
    }

    fun selectPoint(point: RecyclingPoint) {
        _selectedPoint.value = point
    }

    fun setRouteInfo(info: RouteInfo) {
        _routeInfo.value = info
    }

    fun clearRouteInfo() {
        _routeInfo.value = null
    }
}
