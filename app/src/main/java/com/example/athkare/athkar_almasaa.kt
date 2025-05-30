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

class athkar_almasaa : BaseActivity() {
     override fun getContentViewId(): Int = R.layout.activity_athkar_almasaa
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_athkar_almasaa)

        val layouts = listOf(
            R.layout.page_11,
            R.layout.page_12,
            R.layout.page_13,
            R.layout.page_14,
            R.layout.page_15,
            R.layout.page_16,
            R.layout.page_17,
            R.layout.page_18,
            R.layout.page_19,
            R.layout.page_20,
        )

        val viewPager: ViewPager2 = findViewById(R.id.viewPager)
        val adapter = MyPagerAdapter(layouts)
        viewPager.adapter = adapter
        viewPager.layoutDirection = View.LAYOUT_DIRECTION_RTL
    }
}