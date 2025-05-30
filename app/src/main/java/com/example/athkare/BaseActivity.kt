package com.example.athkare

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView

abstract class BaseActivity : AppCompatActivity() {
    protected lateinit var drawerLayout: DrawerLayout
    private lateinit var navigationView: NavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_base)
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setHomeAsUpIndicator(R.drawable.ic_menu)

        // تهيئة DrawerLayout وNavigationView
        drawerLayout = findViewById(R.id.drawer_layout)
        navigationView = findViewById(R.id.nav_view)

        // تحميل تخطيط النشاط
        layoutInflater.inflate(getContentViewId(), findViewById(R.id.content_frame), true)

        // معالجة النقرات على القائمة
        navigationView.setNavigationItemSelectedListener { menuItem ->
            // التحقق من النشاط الحالي لمنع التكرار
            when (menuItem.itemId) {
                R.id.nav_location -> if (this !is MapActivity) {
                    startActivity(Intent(this, MapActivity::class.java).apply {
                        addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
                    })
                }
                R.id.nav_alathkar -> if (this !is alathkarpage) {
                    startActivity(Intent(this, alathkarpage::class.java).apply {
                        addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
                    })
                }
                R.id.nav_alsalat -> if (this !is praypage) {
                    startActivity(Intent(this, praypage::class.java).apply {
                        addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
                    })
                }
                R.id.nav_alquran -> if (this !is Qoran) {
                    startActivity(Intent(this, Qoran::class.java).apply {
                        addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
                    })
                }
                R.id.nav_almsbaha -> if (this !is almsbaha) {
                    startActivity(Intent(this, almsbaha::class.java).apply {
                        addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
                    })
                }
                R.id.nav_qibla -> if (this !is qbla) {
                    startActivity(Intent(this, qbla::class.java).apply {
                        addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
                    })
                }
            }
            drawerLayout.closeDrawer(GravityCompat.END)
            true
        }

        // تحديد العنصر المختار
    }

    override fun onOptionsItemSelected(item: android.view.MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                drawerLayout.openDrawer(GravityCompat.END)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    abstract fun getContentViewId(): Int
}