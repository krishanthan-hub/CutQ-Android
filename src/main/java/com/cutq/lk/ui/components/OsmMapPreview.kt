package com.cutq.lk.ui.components

import android.content.Intent
import android.net.Uri
import android.preference.PreferenceManager
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import com.cutq.lk.ui.theme.*

@Composable
fun OsmMapPreview(
    saloonName: String,
    address: String,
    lat: Double,
    lng: Double,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    // Initialize OSMDroid config
    LaunchedEffect(Unit) {
        Configuration.getInstance().load(
            context,
            PreferenceManager.getDefaultSharedPreferences(context)
        )
        Configuration.getInstance().userAgentValue = context.packageName
    }

    Column(modifier = modifier) {

        Text(
            text = "Location",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = CutQWhite,
            modifier = Modifier.padding(bottom = 10.dp)
        )

        // OSM Map
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .clip(RoundedCornerShape(14.dp))
        ) {
            AndroidView(
                factory = { ctx ->
                    MapView(ctx).apply {
                        setTileSource(TileSourceFactory.MAPNIK)
                        setMultiTouchControls(false)
                        isClickable = false

                        // Set zoom and position
                        controller.setZoom(17.0)
                        controller.setCenter(GeoPoint(lat, lng))

                        // Add marker
                        val marker = Marker(this)
                        marker.position = GeoPoint(lat, lng)
                        marker.setAnchor(
                            Marker.ANCHOR_CENTER,
                            Marker.ANCHOR_BOTTOM
                        )
                        marker.title = saloonName
                        marker.snippet = address
                        overlays.add(marker)
                    }
                },
                modifier = Modifier.fillMaxSize()
            )

            // Invisible tap layer to open maps
            Surface(
                onClick = {
                    val uri = Uri.parse(
                        "geo:$lat,$lng?q=${Uri.encode("$saloonName, $address")}"
                    )
                    val intent = Intent(Intent.ACTION_VIEW, uri)
                    intent.setPackage("com.google.android.apps.maps")
                    try {
                        context.startActivity(intent)
                    } catch (e: Exception) {
                        val browserUri = Uri.parse(
                            "https://www.openstreetmap.org/?mlat=$lat&mlon=$lng#map=17/$lat/$lng"
                        )
                        context.startActivity(
                            Intent(Intent.ACTION_VIEW, browserUri)
                        )
                    }
                },
                color = androidx.compose.ui.graphics.Color.Transparent,
                modifier = Modifier.fillMaxSize()
            ) {}
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Address + buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = saloonName,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = CutQWhite
                )
                Text(
                    text = address,
                    fontSize = 11.sp,
                    color = CutQGrey
                )
            }

            // Open Maps button
            OutlinedButton(
                onClick = {
                    val uri = Uri.parse(
                        "geo:$lat,$lng?q=${Uri.encode("$saloonName, $address")}"
                    )
                    val intent = Intent(Intent.ACTION_VIEW, uri)
                    intent.setPackage("com.google.android.apps.maps")
                    try {
                        context.startActivity(intent)
                    } catch (e: Exception) {
                        val browserUri = Uri.parse(
                            "https://www.openstreetmap.org/?mlat=$lat&mlon=$lng"
                        )
                        context.startActivity(
                            Intent(Intent.ACTION_VIEW, browserUri)
                        )
                    }
                },
                modifier = Modifier.height(36.dp),
                shape = RoundedCornerShape(8.dp),
                border = androidx.compose.foundation.BorderStroke(
                    1.dp, CutQGoldDark
                ),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = CutQSurface
                ),
                contentPadding = PaddingValues(horizontal = 10.dp)
            ) {
                Text(
                    "🗺️ Maps",
                    color = CutQGold,
                    fontSize = 12.sp
                )
            }

            // Directions button
            Button(
                onClick = {
                    val uri = Uri.parse(
                        "google.navigation:q=$lat,$lng"
                    )
                    val intent = Intent(Intent.ACTION_VIEW, uri)
                    intent.setPackage("com.google.android.apps.maps")
                    try {
                        context.startActivity(intent)
                    } catch (e: Exception) {
                        val browserUri = Uri.parse(
                            "https://www.openstreetmap.org/directions?to=$lat,$lng"
                        )
                        context.startActivity(
                            Intent(Intent.ACTION_VIEW, browserUri)
                        )
                    }
                },
                modifier = Modifier.height(36.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = CutQGold
                ),
                contentPadding = PaddingValues(horizontal = 10.dp)
            ) {
                Text(
                    "🧭 Go",
                    color = CutQBlack,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}