package com.firstapp.assignment

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity_page8 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_page8)

        val profileButton = findViewById<ImageView>(R.id.profile)
        profileButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page9::class.java)
            startActivity(intent)
        }

        val profileButton2 = findViewById<ImageView>(R.id.profile_2)
        profileButton2.setOnClickListener {
            val intent = Intent(this, MainActivity_page9::class.java)
            startActivity(intent)
        }

        val profileButton3 = findViewById<ImageView>(R.id.profile_3)
        profileButton3.setOnClickListener {
            val intent = Intent(this, MainActivity_page9::class.java)
            startActivity(intent)
        }

        val profileButton4 = findViewById<ImageView>(R.id.profile_4)
        profileButton4.setOnClickListener {
            val intent = Intent(this, MainActivity_page9::class.java)
            startActivity(intent)
        }

        val profileButton6 = findViewById<ImageView>(R.id.profile_6)
        profileButton6.setOnClickListener {
            val intent = Intent(this, MainActivity_page9::class.java)
            startActivity(intent)
        }

        val profileButton7 = findViewById<ImageView>(R.id.profile_7)
        profileButton7.setOnClickListener {
            val intent = Intent(this, MainActivity_page9::class.java)
            startActivity(intent)
        }

        val backButton = findViewById<ImageView>(R.id.left_arrow)
        backButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page5::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}