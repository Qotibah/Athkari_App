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

class athkarealsbah : BaseActivity() {
    override fun getContentViewId(): Int = R.layout.activity_athkarealsbah
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_athkarealsbah)
        val layouts = listOf(
            R.layout.page_1,
            R.layout.page_2,
            R.layout.page_3,
            R.layout.page_4,
            R.layout.page_5,
            R.layout.page_6,
            R.layout.page_7,
            R.layout.page_8,
            R.layout.page_9,
            R.layout.page_10,
            R.layout.page_3
        )
        val viewPager: ViewPager2 = findViewById(R.id.viewPager)
        val adapter = MyPagerAdapter(layouts)
        viewPager.adapter = adapter
        viewPager.layoutDirection = View.LAYOUT_DIRECTION_RTL
    }
}

