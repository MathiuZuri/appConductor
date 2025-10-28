package com.example.appconductor.core.map

import android.graphics.Color
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import org.osmdroid.views.overlay.Polyline

object OverlayFactory {

    fun createPolyline(points: List<GeoPoint>, color: Int = Color.BLUE, width: Float = 6f): Polyline {
        return Polyline().apply {
            this.outlinePaint.color = color
            this.outlinePaint.strokeWidth = width
            setPoints(points)
        }
    }

    fun createMarker(map: MapView, point: GeoPoint, title: String? = null): Marker {
        return Marker(map).apply {
            position = point
            title?.let { this.title = it }
            setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
        }
    }
}