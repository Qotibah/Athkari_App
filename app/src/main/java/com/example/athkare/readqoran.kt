package com.example.athkare

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class readqoran : BaseActivity() {
    override fun getContentViewId(): Int = R.layout.activity_readqoran
    private lateinit var surahList: List<Surah>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_readqoran)





        val listView = findViewById<ListView>(R.id.listView)
        surahList = loadQuranData()

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, surahList.map { it.name })
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val intent = Intent(this, SuraDetailActivity::class.java)
            intent.putExtra("surahName", surahList[position].name)
            intent.putStringArrayListExtra("ayahs", ArrayList(surahList[position].ayahs))
            startActivity(intent)
        }
    }



    private fun loadQuranData(): List<Surah> {
        val jsonString = assets.open("quran.json").bufferedReader().use { it.readText() }
        val gson = Gson()
        val quranData = gson.fromJson(jsonString, QuranData::class.java)
        return quranData.suras
    }

}