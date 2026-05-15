package com.example.finalapplication.screens

import android.preference.PreferenceManager
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

@Composable
fun MapScreen(onBackClick: () -> Unit) {
    val context = LocalContext.current
    val jatreLat = 15.3173
    val jatreLon = 75.7139

    val mapView = remember {
        Configuration.getInstance().load(
            context,
            PreferenceManager.getDefaultSharedPreferences(context)
        )
        MapView(context).apply {
            setTileSource(TileSourceFactory.MAPNIK)
            setMultiTouchControls(true)
            controller.setZoom(17.0)
            controller.setCenter(GeoPoint(jatreLat, jatreLon))
            val locations = listOf(
                Triple("🛕 Main Temple", jatreLat, jatreLon),
                Triple("🎪 Main Stage", jatreLat + 0.001, jatreLon + 0.001),
                Triple("🍬 Food Stalls", jatreLat - 0.001, jatreLon + 0.002),
                Triple("🅿️ Parking", jatreLat + 0.002, jatreLon - 0.001),
                Triple("🏥 First Aid", jatreLat - 0.001, jatreLon - 0.001),
                Triple("👮 Police Desk", jatreLat + 0.001, jatreLon - 0.002),
                Triple("🐄 Cattle Fair", jatreLat - 0.002, jatreLon + 0.001)
            )
            locations.forEach { (title, lat, lon) ->
                val marker = Marker(this)
                marker.position = GeoPoint(lat, lon)
                marker.title = title
                marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                overlays.add(marker)
            }
        }
    }

    Scaffold(
        topBar = {
            JatreTopBar(
                title = "🗺️ Fair Map",
                onBackClick = onBackClick,
                backgroundColor = Color(0xFF2E7D32)
            )
        }
    ) { padding ->
        AndroidView(
            factory = { mapView },
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        )
    }
}