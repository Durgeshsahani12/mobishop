package com.example.mobishop

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CartActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activitycart)

        val listView = findViewById<ListView>(R.id.listViewCart)

        val sharedPref = getSharedPreferences("CartPrefs", MODE_PRIVATE)
        val cartItems = sharedPref.getStringSet("cart_items", emptySet())!!.toList()


        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            cartItems
        )

        listView.adapter = adapter


        // Optional toast (safe now)
        Toast.makeText(this, "Cart Loaded", Toast.LENGTH_SHORT).show()
    }
}
