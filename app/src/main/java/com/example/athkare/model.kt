package com.example.athkare

// models/Sura.kt
data class Ayah(
    val number: Int,
    val text: String
)
data class Surah(
    val name: String,
    val ayahs: List<String>
)

data class QuranData(
    val suras: List<Surah>
)

