package com.example.estacion_residuos.ui.maps

import com.example.estacion_residuos.data.remote.model.maps.RouteInfo
import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.osmdroid.bonuspack.routing.OSRMRoadManager
import org.osmdroid.bonuspack.routing.Road
import org.osmdroid.util.GeoPoint

class RouteInMaps(context: Context) {

    private val roadManager = OSRMRoadManager(
        context,
        context.packageName
    ).apply {
        setMean(OSRMRoadManager.MEAN_BY_FOOT)
    }

    suspend fun getWalkingRoute(
        from: GeoPoint,
        to: GeoPoint
    ): RouteInfo? = withContext(Dispatchers.IO) {

        val road = roadManager.getRoad(arrayListOf(from, to))

        if (road.mStatus != Road.STATUS_OK) return@withContext null

        RouteInfo(
            distanceKm = road.mLength,
            durationMinutes = (road.mDuration / 60).toInt(),
            points = road.mRouteHigh
        )
    }
}
