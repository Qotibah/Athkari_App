package com.example.athkare

import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.google.android.gms.common.GoogleApiAvailability
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.gms.maps.model.PolylineOptions
import kotlin.math.asin
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

class MapActivity : BaseActivity(), OnMapReadyCallback { //AppCompatActivity(), OnMapReadyCallback { : BaseActivity(), OnMapReadyCallback {
     override fun getContentViewId(): Int = R.layout.activity_map
    private lateinit var googleMap: GoogleMap
    private lateinit var updateLocationButton: Button
    private lateinit var distanceText: TextView
    private lateinit var locationHelper: LocationHelper
    private val mecca = LatLng(21.4225, 39.8262) // مكة
    private val jerusalem = LatLng(31.7683, 35.2137) // القدس
    private val gaza = LatLng(31.5017, 34.4668) // غزة
    private val defaultLocation = LatLng(31.4, 22.3) // الرياض


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_map) // إضافة لتعيين التخطيط

        // التحقق من توفر خدمات Google Play
        if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(this) != com.google.android.gms.common.ConnectionResult.SUCCESS) {
            distanceText.text = "خدمات Google Play غير متاحة"
            return
        }
        updateLocationButton = findViewById(R.id.update_location_button)
        distanceText = findViewById(R.id.distance_text)
        locationHelper = LocationHelper(this)

        // تهيئة الخريطة
        val mapFragment = supportFragmentManager.findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)

        // إعداد زر تحديث الموقع
        updateLocationButton.setOnClickListener {
            requestUserLocation()
        }
        // طلب الموقع تلقائيًا
        requestUserLocation()
    }
    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        googleMap.addMarker(MarkerOptions().position(mecca).title("مكة"))
        googleMap.addMarker(MarkerOptions().position(jerusalem).title("القدس"))
        googleMap.addMarker(MarkerOptions().position(gaza).title("غزة"))
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(mecca, 5f))
    }
    private fun requestUserLocation() {
        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(android.Manifest.permission.ACCESS_FINE_LOCATION), LOCATION_PERMISSION_REQUEST_CODE)
            return
        }
        locationHelper.requestLocation { lat, lon ->
            val userLocation = LatLng(lat, lon)
            if (lat == 0.0 && lon == 0.0) {
                distanceText.text = "فشل جلب الموقع. يتم استخدام الرياض."
                updateMap(defaultLocation)
            } else {
                updateMap(userLocation)
            }
        }
    }
    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE && grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            requestUserLocation()
        } else {
            distanceText.text = "لم يتم منح إذن الموقع. يتم استخدام الرياض."
            updateMap(defaultLocation)
        }
    }
    private fun updateMap(userLocation: LatLng) {
        googleMap.clear()
        googleMap.addMarker(MarkerOptions().position(mecca).title("مكة"))
        googleMap.addMarker(MarkerOptions().position(jerusalem).title("القدس"))
        googleMap.addMarker(MarkerOptions().position(gaza).title("غزة"))
        googleMap.addMarker(MarkerOptions().position(userLocation).title("موقعك"))
        googleMap.addPolyline(PolylineOptions().add(userLocation, mecca).color(0xFF1B5E20.toInt()).width(5f))
        googleMap.addPolyline(PolylineOptions().add(userLocation, jerusalem).color(0xFF1B5E20.toInt()).width(5f))
        googleMap.addPolyline(PolylineOptions().add(userLocation, gaza).color(0xFF1B5E20.toInt()).width(5f))
        val distanceToMecca = calculateDistance(userLocation, mecca)
        val distanceToJerusalem = calculateDistance(userLocation, jerusalem)
        val distanceToGaza = calculateDistance(userLocation, gaza)
        distanceText.text = """
            المسافة إلى مكة: ${String.format("%.2f", distanceToMecca)} كم
            المسافة إلى القدس: ${String.format("%.2f", distanceToJerusalem)} كم
            المسافة إلى غزة: ${String.format("%.2f", distanceToGaza)} كم
        """.trimIndent()
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(userLocation, 5f))
    }
    private fun calculateDistance(start: LatLng, end: LatLng): Double {
        val earthRadius = 6371.0
        val dLat = Math.toRadians(end.latitude - start.latitude)
        val dLon = Math.toRadians(end.longitude - start.longitude)
        val a = sin(dLat / 2) * sin(dLat / 2) +
                cos(Math.toRadians(start.latitude)) * cos(Math.toRadians(end.latitude)) *
                sin(dLon / 2) * sin(dLon / 2)
        val c = 2 * asin(sqrt(a))
        return earthRadius * c
    }
    companion object {
        private const val LOCATION_PERMISSION_REQUEST_CODE = 1
    }
}