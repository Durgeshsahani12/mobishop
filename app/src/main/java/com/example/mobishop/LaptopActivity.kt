package com.example.mobishop

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class LaptopActivity : AppCompatActivity() {

    lateinit var recyclerView: RecyclerView
    lateinit var productList: ArrayList<MobileProduct>

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activitylaptop)

        recyclerView = findViewById(R.id.productRecycler)

        recyclerView.layoutManager = LinearLayoutManager(this)

        productList = ArrayList()

        productList.add(MobileProduct("MacBook Air M2","₹1,09,999",android.R.drawable.ic_menu_gallery))
        productList.add(MobileProduct("HP Pavilion","₹64,999",android.R.drawable.ic_menu_gallery))
        productList.add(MobileProduct("Dell Inspiron","₹59,999",android.R.drawable.ic_menu_gallery))
        productList.add(MobileProduct("Lenovo IdeaPad","₹52,999",android.R.drawable.ic_menu_gallery))

        val adapter = MobileProductAdapter(this, productList)
        recyclerView.adapter = adapter
    }
}