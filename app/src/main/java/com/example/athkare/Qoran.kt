package com.example.athkare

import android.content.Intent
import android.hardware.SensorEventListener
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Qoran : BaseActivity() {
    override fun getContentViewId(): Int = R.layout.activity_qoran
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_qoran)

        val listentoqoranButton = findViewById<Button>(R.id.listenqoran)
        val readqoranButton = findViewById<Button>(R.id.readquraan)

        listentoqoranButton.setOnClickListener {
            val intent = Intent(this, listentoqoraan::class.java)
            startActivity(intent)
        }
        readqoranButton.setOnClickListener {
            val intent = Intent(this, readqoran::class.java)
            startActivity(intent)
        }

    }
}