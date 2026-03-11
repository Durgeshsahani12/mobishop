package com.example.mobishop

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ItemDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activityitemdetail)

        val itemName = intent.getStringExtra("item_name") ?: ""

        val btnAddToCart = findViewById<Button>(R.id.btnAddToCart)

        btnAddToCart.setOnClickListener {

            val sharedPref = getSharedPreferences("CartPrefs", MODE_PRIVATE)
            val editor = sharedPref.edit()

            // Get existing cart items
            val cartItems = sharedPref.getStringSet("cart_items", mutableSetOf())!!.toMutableSet()

            // Add new item
            cartItems.add(itemName)

            editor.putStringSet("cart_items", cartItems)
            editor.apply()

            Toast.makeText(this, "Item added to cart", Toast.LENGTH_SHORT).show()
        }
    }
}
