package com.example.athkare

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.MenuInflater
import android.widget.Button
import android.widget.PopupMenu
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class alathkarpage : BaseActivity() {

    override fun getContentViewId(): Int = R.layout.activity_alathkarpage

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_alathkarpage)
        val athkarButton = findViewById<Button>(R.id.athkar_morning)
        val athkarEveningButton = findViewById<Button>(R.id.Evemimg_athkare)
        val athkarsleepButton = findViewById<Button>(R.id.athkar_sleep)
        val athkarwakupButton = findViewById<Button>(R.id.up_athkar)
        val athkarprayButton = findViewById<Button>(R.id.pray_athkar)


        athkarButton.setOnClickListener {
            val intent = Intent(this, athkarealsbah::class.java)
            startActivity(intent)
        }
        athkarprayButton.setOnClickListener {
            val intent = Intent(this, athkarpray::class.java)
            startActivity(intent)
        }

        athkarEveningButton.setOnClickListener {
            val intent = Intent(this, athkar_almasaa::class.java)
            startActivity(intent)
        }
        athkarsleepButton.setOnClickListener {
            val intent = Intent(this, sleepathkar::class.java)
            startActivity(intent)
        }
        athkarwakupButton.setOnClickListener {

            val intent = Intent(this, wekupathkar::class.java)
            startActivity(intent)
        }
    }
}

