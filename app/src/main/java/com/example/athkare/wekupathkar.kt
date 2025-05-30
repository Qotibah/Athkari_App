package com.example.athkare

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2

class wekupathkar :BaseActivity() {
    override fun getContentViewId(): Int = R.layout.activity_wekupathkar
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_wekupathkar)
        val layouts = listOf(
            R.layout.page_27,
            R.layout.page_28,
            R.layout.page_29,
            R.layout.page_30,
            // Add more layouts if needed
        )
        // Set up ViewPager2
        val viewPager: ViewPager2 = findViewById(R.id.viewPager)

        // Initialize the adapter and set it to ViewPager2
        val adapter = MyPagerAdapter(layouts)
        viewPager.adapter = adapter

        // Optional: Set layout direction to RTL
        viewPager.layoutDirection = View.LAYOUT_DIRECTION_RTL

    }
}