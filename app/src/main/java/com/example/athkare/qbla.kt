package com.example.athkare

import android.content.Context
import android.content.pm.PackageManager
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

class qbla : BaseActivity(), SensorEventListener {
    override fun getContentViewId(): Int = R.layout.activity_qbla
    private lateinit var sensorManager: SensorManager
    private var accelerometerReading = FloatArray(3)
    private var magnetometerReading = FloatArray(3)
    private val rotationMatrix = FloatArray(9)
    private val orientationAngles = FloatArray(3)

    // إحداثيات الكعبة في مكة
    private val qiblaLatitude = 21.4225 // خط العرض للكعبة
    private val qiblaLongitude = 39.8262 // خط الطول للكعبة

    // موقع المستخدم
    private var userLatitude = 0.0
    private var userLongitude = 0.0

    private lateinit var compassImage: ImageView
    private lateinit var qiblaDirectionText: TextView
    private lateinit var locationHelper: LocationHelper
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_qbla)
        // تهيئة العناصر
        compassImage = findViewById(R.id.compass_image)
        qiblaDirectionText = findViewById(R.id.qibla_direction)

        // إعداد SensorManager
        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager

        // تسجيل المستشعرات
        sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)?.also { accelerometer ->
            sensorManager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_GAME)
        }
        sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD)?.also { magneticField ->
            sensorManager.registerListener(this, magneticField, SensorManager.SENSOR_DELAY_GAME)
        }

        // طلب الموقع
        locationHelper = LocationHelper(this)
        if (ActivityCompat.checkSelfPermission(
                this,
                android.Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(android.Manifest.permission.ACCESS_FINE_LOCATION),
                1
            )
        } else {
            requestUserLocation()
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 1 && grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            requestUserLocation()
        } else {
            // استخدام موقع افتراضي إذا لم يتم منح الإذن
            userLatitude = 24.7136 // الرياض
            userLongitude = 46.6753
            updateOrientationAngles()
        }
    }

    private fun requestUserLocation() {
        locationHelper.requestLocation { lat, lon ->
            userLatitude = lat
            userLongitude = lon
            updateOrientationAngles()
        }
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event == null) return

        // قراءة بيانات المستشعرات
        when (event.sensor.type) {
            Sensor.TYPE_ACCELEROMETER -> {
                System.arraycopy(
                    event.values,
                    0,
                    accelerometerReading,
                    0,
                    accelerometerReading.size
                )
            }

            Sensor.TYPE_MAGNETIC_FIELD -> {
                System.arraycopy(event.values, 0, magnetometerReading, 0, magnetometerReading.size)
            }
        }

        // تحديث زاوية الاتجاه
        updateOrientationAngles()
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        // لا حاجة للتعامل مع تغيرات الدقة في هذا المثال
    }

    private fun updateOrientationAngles() {
        // الحصول على مصفوفة الدوران من المستشعرات
        SensorManager.getRotationMatrix(
            rotationMatrix,
            null,
            accelerometerReading,
            magnetometerReading
        )
        SensorManager.getOrientation(rotationMatrix, orientationAngles)

        // حساب زاوية القبلة
        val qiblaAngle =
            calculateQiblaDirection(userLatitude, userLongitude, qiblaLatitude, qiblaLongitude)

        // تحويل الزاوية إلى درجات
        val azimuth = Math.toDegrees(orientationAngles[0].toDouble()).toFloat()
        val rotationAngle = azimuth - qiblaAngle

        // تحديث دوران صورة البوصلة
        compassImage.rotation = -rotationAngle

        // تحديث النص
        qiblaDirectionText.text = "اتجاه القبلة: ${String.format("%.1f", qiblaAngle)}°"
    }

    private fun calculateQiblaDirection(
        userLat: Double,
        userLon: Double,
        qiblaLat: Double,
        qiblaLon: Double
    ): Float {
        // تحويل الإحداثيات إلى راديان
        val userLatRad = Math.toRadians(userLat)
        val userLonRad = Math.toRadians(userLon)
        val qiblaLatRad = Math.toRadians(qiblaLat)
        val qiblaLonRad = Math.toRadians(qiblaLon)

        // حساب فرق خط الطول
        val deltaLon = qiblaLonRad - userLonRad

        // صيغة حساب زاوية القبلة
        val y = sin(deltaLon) * cos(qiblaLatRad)
        val x =
            cos(userLatRad) * sin(qiblaLatRad) - sin(userLatRad) * cos(qiblaLatRad) * cos(deltaLon)
        val qiblaAngle = atan2(y, x)

        // تحويل الزاوية إلى درجات وتصحيحها
        var angle = Math.toDegrees(qiblaAngle).toFloat()
        if (angle < 0) angle += 360

        return angle
    }

    override fun onResume() {
        super.onResume()
        // إعادة تسجيل المستشعرات عند استئناف النشاط
        sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)?.also { accelerometer ->
            sensorManager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_GAME)
        }
        sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD)?.also { magneticField ->
            sensorManager.registerListener(this, magneticField, SensorManager.SENSOR_DELAY_GAME)
        }
    }

    override fun onPause() {
        super.onPause()
        // إيقاف تسجيل المستشعرات لتوفير الطاقة
        sensorManager.unregisterListener(this)
    }
}