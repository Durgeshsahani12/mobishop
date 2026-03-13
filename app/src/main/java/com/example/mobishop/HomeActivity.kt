package com.example.mobishop

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activityhome)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)

        bottomNav.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_home -> {
                    Toast.makeText(this, "Home", Toast.LENGTH_SHORT).show()
                }
                R.id.nav_category -> {
                    Toast.makeText(this, "Category", Toast.LENGTH_SHORT).show()
                }
                R.id.nav_profile -> {
                    Toast.makeText(this, "Profile", Toast.LENGTH_SHORT).show()
                }
            }
            true
        }

        val mobileBtn = findViewById<Button>(R.id.btnMobile)
        val laptopBtn = findViewById<Button>(R.id.btnLaptop)
        val tabletBtn = findViewById<Button>(R.id.btnTablet)

        mobileBtn.setOnClickListener {
            val intent = Intent(this, MobileActivity::class.java)
            startActivity(intent)
        }

        laptopBtn.setOnClickListener {
            val intent = Intent(this, LaptopActivity::class.java)
            startActivity(intent)
        }

        tabletBtn.setOnClickListener {
            val intent = Intent(this, TablateActivity::class.java)
            startActivity(intent)
        }

    }
}
