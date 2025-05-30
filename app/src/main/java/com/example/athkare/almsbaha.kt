package com.example.athkare

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2

class almsbaha : BaseActivity() {
    override fun getContentViewId(): Int = R.layout.activity_almsbaha
    private var counter = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val counterTextView: TextView = findViewById(R.id.counterTextView)
        val rootView: View = findViewById(android.R.id.content)
        val viewPager: ViewPager2 = findViewById(R.id.viewPager)
        val tapArea: View = findViewById(R.id.tapArea)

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
            R.layout.page_21,
            R.layout.page_22,
            R.layout.page_23,
            R.layout.page_24,
            R.layout.page_25,
            R.layout.page_26,
            R.layout.page_27,
            R.layout.page_28,
            R.layout.page_29,
            R.layout.page_30,
            R.layout.page_31,
            R.layout.page_32,
            R.layout.page_33,
            R.layout.page_34,
            R.layout.page_35,
        )

        val adapter = MyPagerAdapter(layouts)
        viewPager.adapter = adapter
        viewPager.layoutDirection = View.LAYOUT_DIRECTION_RTL

        // زر الشاشة الكامل لزيادة العدّاد
        tapArea.setOnClickListener {
            counter++
            counterTextView.text = counter.toString()
        }

        // تصفير العدّاد عند الانتقال بين الصفحات
        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                counter = 0
                counterTextView.text = "0"
            }
        })
        val resetButton: Button = findViewById(R.id.resetButton)
        resetButton.setOnClickListener {
            counter = 0
            counterTextView.text = counter.toString()
        }
    }
}
