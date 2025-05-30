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

class athkarpray : BaseActivity() {
    override fun getContentViewId(): Int = R.layout.activity_athkarpray
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_athkarpray)
        val layouts = listOf(
            R.layout.page_31,
            R.layout.page_32,
            R.layout.page_33,
            R.layout.page_34,
            R.layout.page_35,
            R.layout.page_36,
        )
        val viewPager: ViewPager2 = findViewById(R.id.viewPager)
        val adapter = MyPagerAdapter(layouts)
        viewPager.adapter = adapter
        viewPager.layoutDirection = View.LAYOUT_DIRECTION_RTL
    }
}