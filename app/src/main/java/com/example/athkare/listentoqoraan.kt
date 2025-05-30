package com.example.athkare

import android.content.Intent
import android.media.AudioAttributes
import android.media.AudioManager
import android.media.MediaPlayer
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray
import java.io.BufferedReader
import java.io.InputStreamReader

class listentoqoraan : BaseActivity() {
    override fun getContentViewId(): Int = R.layout.activity_listentoqoraan

    private lateinit var listView: ListView
    private var audioList: List<Pair<String, String>> = emptyList()
    private var mediaPlayer: MediaPlayer? = null
    private lateinit var seekBar: SeekBar
    private lateinit var btnPlayPause: Button
    private lateinit var btnForward: Button
    private lateinit var btnRewind: Button
    private var isPlaying = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_listentoqoraan)
        listView = findViewById(R.id.listViewQuraan)
        seekBar = findViewById(R.id.seekBar)
        btnPlayPause = findViewById(R.id.btnPlayPause)
        btnForward = findViewById(R.id.btnForward)
        btnRewind = findViewById(R.id.btnRewind)
        btnPlayPause.setOnClickListener {
            if (mediaPlayer?.isPlaying == true) {
                mediaPlayer?.pause()
                btnPlayPause.text = "▶️"
                isPlaying = false
            } else {
                mediaPlayer?.start()
                btnPlayPause.text = "⏸"
                isPlaying = true
            }
        }

        btnForward.setOnClickListener {
            mediaPlayer?.seekTo(mediaPlayer!!.currentPosition + 10000)
        }

        btnRewind.setOnClickListener {
            mediaPlayer?.seekTo(mediaPlayer!!.currentPosition - 10000)
        }
        audioList = loadAudioLinksFromJson()

        val surahNames = audioList.map { it.first }
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, surahNames)
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val surahName = audioList[position].first
            val audioUrl = audioList[position].second

            Toast.makeText(this, "تشغيل: $surahName", Toast.LENGTH_SHORT).show()
            playAudio(audioUrl)
        }
    }

    private fun loadAudioLinksFromJson(): List<Pair<String, String>> {
        val inputStream = assets.open("quran_audio_links.json")
        val reader = BufferedReader(InputStreamReader(inputStream))
        val jsonText = reader.readText()
        reader.close()

        val jsonArray = JSONArray(jsonText)
        val result = mutableListOf<Pair<String, String>>()

        for (i in 0 until jsonArray.length()) {
            val item = jsonArray.getJSONObject(i)
            val name = item.optString("name", "غير معروف")
            val audio = item.optString("audio_url", "")
            result.add(name to audio)
        }

        return result
    }

    private fun playAudio(audioUrl: String) {
        mediaPlayer?.release()

        mediaPlayer = MediaPlayer().apply {
            setDataSource(audioUrl)
            prepareAsync()
            setOnPreparedListener {
                it.start()
                btnPlayPause.text = "⏸"
                this@listentoqoraan.isPlaying = true
                seekBar.max = it.duration

                // تحديث الـ SeekBar باستمرار
                val handler = android.os.Handler()
                handler.post(object : Runnable {
                    override fun run() {
                        try {
                            seekBar.progress = mediaPlayer?.currentPosition ?: 0
                            if (isPlaying) {
                                handler.postDelayed(this, 1000)
                            }
                        } catch (_: Exception) {
                        }
                    }
                })
            }

            setOnCompletionListener {
                Toast.makeText(this@listentoqoraan, "انتهت التلاوة", Toast.LENGTH_SHORT).show()
                btnPlayPause.text = "▶️"
                this@listentoqoraan.isPlaying = false
            }
        }

        seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                if (fromUser) {
                    mediaPlayer?.seekTo(progress)
                }
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

    }
}
