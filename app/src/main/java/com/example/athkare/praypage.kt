package com.example.athkare

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.widget.*
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class praypage : BaseActivity() {
    override fun getContentViewId(): Int = R.layout.activity_praypage

    private lateinit var citySpinner: Spinner
    private lateinit var cityNameText: TextView
    private lateinit var fajrTime: TextView
    private lateinit var dhuhrTime: TextView
    private lateinit var asrTime: TextView
    private lateinit var maghribTime: TextView
    private lateinit var ishaTime: TextView

//    private val cityCoordinates = mapOf(
//        "عمان" to Pair(31.9539, 35.9106),
//        "مكة" to Pair(21.3891, 39.8579),
//        "غزة" to Pair(31.5, 34.47),
//        "القاهرة" to Pair(30.0444, 31.2357),
//        "القدس" to Pair(31.7683, 35.2137)
//    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_praypage) // تأكد اسم ال layout صحيح
        citySpinner = findViewById(R.id.citySpinner)
        cityNameText = findViewById(R.id.cityNameTextView)
        fajrTime = findViewById(R.id.fajrTime)
        dhuhrTime = findViewById(R.id.dhuhrTime)
        asrTime = findViewById(R.id.asrTime)
        maghribTime = findViewById(R.id.maghribTime)
        ishaTime = findViewById(R.id.ishaTime)
        citySpinner = findViewById(R.id.citySpinner)
        cityNameText = findViewById(R.id.cityNameTextView)
        fajrTime = findViewById(R.id.fajrTime)
        dhuhrTime = findViewById(R.id.dhuhrTime)
        asrTime = findViewById(R.id.asrTime)
        maghribTime = findViewById(R.id.maghribTime)
        ishaTime = findViewById(R.id.ishaTime)
        val cities = listOf("Amman", "Mecca", "Gaza", "Cairo", "Jerusalem")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, cities)
        citySpinner.adapter = adapter
        citySpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val selectedCity = parent?.getItemAtPosition(position).toString()
                cityNameText.text = "أوقات الصلاة في $selectedCity"
                loadPrayerTimes(selectedCity)
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun loadPrayerTimes(city: String) {
        lifecycleScope.launch {
            try {
                val response = RetrofitInstance.api.getPrayerTimesByCity(city)
                if (response.isSuccessful) {
                    val times = response.body()?.data?.timings
                    fajrTime.text = "الفجر: ${times?.Fajr}"
                    dhuhrTime.text = "الظهر: ${times?.Dhuhr}"
                    asrTime.text = "العصر: ${times?.Asr}"
                    maghribTime.text = "المغرب: ${times?.Maghrib}"
                    ishaTime.text = "العشاء: ${times?.Isha}"
                } else {
                    Toast.makeText(this@praypage, "فشل في تحميل البيانات", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@praypage, "خطأ في الاتصال: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}