package com.example.mobishop

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class TablateActivity : AppCompatActivity() {

    lateinit var recyclerView: RecyclerView
    lateinit var productList: ArrayList<MobileProduct>

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activitytablate)

        recyclerView = findViewById(R.id.productRecycler)

        recyclerView.layoutManager = LinearLayoutManager(this)

        productList = ArrayList()

        // Tablet Products
        productList.add(MobileProduct("Apple iPad 10th Gen","₹39,999",android.R.drawable.ic_menu_gallery))
        productList.add(MobileProduct("Samsung Galaxy Tab S9","₹69,999",android.R.drawable.ic_menu_gallery))
        productList.add(MobileProduct("Lenovo Tab M10","₹19,999",android.R.drawable.ic_menu_gallery))
        productList.add(MobileProduct("Realme Pad","₹17,999",android.R.drawable.ic_menu_gallery))
        productList.add(MobileProduct("Xiaomi Pad 6","₹26,999",android.R.drawable.ic_menu_gallery))

        val adapter = MobileProductAdapter(this, productList)
        recyclerView.adapter = adapter
    }
}