package com.gramayatri.app.ui.map

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import com.gramayatri.app.ui.dashboard.DashboardViewModel

@Composable
fun MapScreen(
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val liveTracking by viewModel.liveTracking.collectAsState()
    
    val karnataka = LatLng(15.3173, 75.7139)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(karnataka, 7f)
    }

    GoogleMap(
        modifier = Modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState,
        uiSettings = MapUiSettings(zoomControlsEnabled = true)
    ) {
        liveTracking.forEach { tracking ->
            Marker(
                state = MarkerState(position = LatLng(tracking.latitude, tracking.longitude)),
                title = "Bus ${tracking.busId}",
                snippet = "Speed: ${tracking.speed} km/h",
                icon = BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE)
            )
        }
    }
}
