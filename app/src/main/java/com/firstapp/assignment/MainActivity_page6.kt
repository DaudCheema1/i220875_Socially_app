package com.firstapp.assignment

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity_page6 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_page6)


        val homeButton = findViewById<ImageButton>(R.id.house_button)
        homeButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page5::class.java)
            startActivity(intent)
        }


        val heartButton = findViewById<ImageButton>(R.id.heart_button)
        heartButton.setOnClickListener {
            val intent = Intent(this, MainActivityPage112::class.java)
            startActivity(intent)
        }

        val profileButton = findViewById<ImageButton>(R.id.profile_button)
        profileButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page13::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}