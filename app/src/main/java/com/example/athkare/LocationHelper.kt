package com.example.athkare

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import androidx.core.app.ActivityCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices

class LocationHelper(private val context: Context) {
    private val fusedLocationClient: FusedLocationProviderClient =
        LocationServices.getFusedLocationProviderClient(context)

    fun requestLocation(onLocationReceived: (Double, Double) -> Unit) {
        if (ActivityCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            return
        }

        try {
            fusedLocationClient.lastLocation
                .addOnSuccessListener { location ->
                    location?.let {
                        onLocationReceived(it.latitude, it.longitude)
                    } ?: run {
                        onLocationReceived(31.4, 22.3) // موقع افتراضي: عمان
                    }
                }
                .addOnFailureListener { exception ->
                    // التعامل مع أخطاء مثل Proto DataStore
                    onLocationReceived(31.4, 22.3) // عمان
                }
        } catch (e: Exception) {
            onLocationReceived(31.4, 22.3) // عمان
        }
    }
}