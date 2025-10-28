package com.example.appconductor.core.map

import android.content.Context
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import org.osmdroid.views.overlay.Polyline

class OsmdroidController(
    private val context: Context
) {
    private var map: MapView? = null
    private var myMarker: Marker? = null
    private var routeOverlay: Polyline? = null

    fun attach(mapView: MapView) {
        TileCacheManager.configure(context)
        map = mapView.apply {
            setTileSource(TileSourceFactory.MAPNIK)
            setMultiTouchControls(true)
            controller.setZoom(15.0)
        }
    }

    fun setMyLocation(lat: Double, lon: Double) {
        val mv = map ?: return
        val p = GeoPoint(lat, lon)
        if (myMarker == null) {
            myMarker = OverlayFactory.createMarker(mv, p, "Aquí").also { mv.overlays.add(it) }
        } else {
            myMarker?.position = p
        }
        mv.controller.animateTo(p)
        mv.invalidate()
    }

    fun setRoute(points: List<GeoPoint>) {
        val mv = map ?: return
        routeOverlay?.let { mv.overlays.remove(it) }
        routeOverlay = OverlayFactory.createPolyline(points)
        mv.overlays.add(routeOverlay)
        mv.invalidate()
    }

    fun clear() {
        map?.overlays?.clear()
        myMarker = null
        routeOverlay = null
        map?.invalidate()
    }
}