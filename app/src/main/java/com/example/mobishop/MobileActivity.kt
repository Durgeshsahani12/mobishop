package com.example.mobishop

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MobileActivity : AppCompatActivity() {

    lateinit var recyclerView: RecyclerView
    lateinit var productList: ArrayList<MobileProduct>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activitymobile)

        recyclerView = findViewById(R.id.productRecycler)

        recyclerView.layoutManager = LinearLayoutManager(this)

        productList = ArrayList()

        productList.add(MobileProduct("Samsung Galaxy S23","₹54,999",android.R.drawable.ic_menu_gallery))
        productList.add(MobileProduct("iPhone 14","₹69,999",android.R.drawable.ic_menu_gallery))
        productList.add(MobileProduct("OnePlus 11","₹49,999",android.R.drawable.ic_menu_gallery))
        productList.add(MobileProduct("Vivo V29","₹29,999",android.R.drawable.ic_menu_gallery))
        productList.add(MobileProduct("Realme GT","₹34,999",android.R.drawable.ic_menu_gallery))

        val adapter = MobileProductAdapter(this, productList)
        recyclerView.adapter = adapter
    }
}