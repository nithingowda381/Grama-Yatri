package com.gramayatri.app.util

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.google.android.gms.location.*
import com.gramayatri.app.domain.model.LiveTracking
import com.gramayatri.app.domain.repository.DistrictRepository
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class LocationTrackingService : Service() {

    @Inject
    lateinit var districtRepository: DistrictRepository

    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private var districtId: String = ""
    private var busId: String = ""

    override fun onCreate() {
        super.onCreate()
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        createNotificationChannel()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        districtId = intent?.getStringExtra("districtId") ?: ""
        busId = intent?.getStringExtra("busId") ?: ""

        startForeground(1, createNotification())
        startLocationUpdates()
        
        return START_STICKY
    }

    private fun startLocationUpdates() {
        val request = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 5000).build()
        val callback = object : LocationCallback() {
            override fun onLocationResult(result: LocationResult) {
                result.lastLocation?.let { location ->
                    serviceScope.launch {
                        districtRepository.updateLocation(
                            districtId,
                            LiveTracking(
                                busId = busId,
                                latitude = location.latitude,
                                longitude = location.longitude,
                                speed = location.speed
                            )
                        )
                    }
                }
            }
        }
        try {
            fusedLocationClient.requestLocationUpdates(request, callback, mainLooper)
        } catch (_: SecurityException) {}
    }

    private fun createNotificationChannel() {
        val channel = NotificationChannel("tracking", "Bus Tracking", NotificationManager.IMPORTANCE_LOW)
        getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
    }

    private fun createNotification() = NotificationCompat.Builder(this, "tracking")
        .setContentTitle("Grama Yatri Tracking")
        .setContentText("Broadcasting live bus location...")
        .setSmallIcon(android.R.drawable.ic_menu_compass)
        .build()

    override fun onBind(intent: Intent?): IBinder? = null
}
