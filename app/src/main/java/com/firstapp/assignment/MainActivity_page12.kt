package com.firstapp.assignment

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity_page12 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_page12)
        val homeButton = findViewById<ImageButton>(R.id.house_button)
        homeButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page5::class.java)
            startActivity(intent)
        }
        val searchButton2 = findViewById<ImageButton>(R.id.search_button)
        searchButton2.setOnClickListener {
            val intent = Intent(this, MainActivity_page6::class.java)
            startActivity(intent)
        }

        val heartButton = findViewById<ImageButton>(R.id.heart_button)
        heartButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page11::class.java)
            startActivity(intent)
        }

        val profileButton = findViewById<ImageButton>(R.id.profile_button)
        profileButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page13::class.java)
            startActivity(intent)
        }

        val galleryButton = findViewById<ImageButton>(R.id.icon_button)
        galleryButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page16::class.java)
            startActivity(intent)
        }

        val FollowButton = findViewById<TextView>(R.id.Follow)
        FollowButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page11::class.java)  // replace TargetActivity with your actual activity class
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}