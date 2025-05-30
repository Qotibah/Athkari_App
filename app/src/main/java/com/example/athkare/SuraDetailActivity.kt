package com.example.athkare

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class SuraDetailActivity : AppCompatActivity() {

    private lateinit var ayahRecyclerView: RecyclerView
    private lateinit var suraTitle: TextView
    private lateinit var adapter: AyahAdapter // لازم تعمل Adapter للآيات

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sura_detail)


        val surahName = intent.getStringExtra("surahName")
        val ayahs = intent.getStringArrayListExtra("ayahs") ?: listOf()

        findViewById<TextView>(R.id.surahTitle).text = surahName

        val ayahsText = ayahs.joinToString(" ۝ ")  // علامة نهاية آية
        findViewById<TextView>(R.id.ayahsText).text = ayahsText
    }
}