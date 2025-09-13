package com.firstapp.assignment

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity_page13 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_page13)

        val homeButton = findViewById<ImageButton>(R.id.house_button)
        homeButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page5::class.java)
            startActivity(intent)
        }

        val heartButton = findViewById<ImageButton>(R.id.heart_button)
        heartButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page11::class.java)
            startActivity(intent)
        }

        val searchButton = findViewById<ImageButton>(R.id.search_button)
        searchButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page6::class.java)
            startActivity(intent)
        }

        val galleryButton = findViewById<ImageButton>(R.id.icon_button)
        galleryButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page16::class.java)
            startActivity(intent)
        }

        val editButton = findViewById<Button>(R.id.btn1)
        editButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page15::class.java)
            startActivity(intent)
        }

        val highlightButton = findViewById<ImageButton>(R.id.story2)
        highlightButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page14::class.java)
            startActivity(intent)
        }

        val highlightButton2 = findViewById<ImageButton>(R.id.story3)
        highlightButton2.setOnClickListener {
            val intent = Intent(this, MainActivity_page14::class.java)
            startActivity(intent)
        }

        val highlightButton3 = findViewById<ImageButton>(R.id.story3)
        highlightButton3.setOnClickListener {
            val intent = Intent(this, MainActivity_page14::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}