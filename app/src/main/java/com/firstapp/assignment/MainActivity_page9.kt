package com.firstapp.assignment

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity_page9 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_page9)

        val backButton= findViewById<ImageView>(R.id.left_arrow_icon)
        backButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page8::class.java)
            startActivity(intent)
        }

        val cameraButton= findViewById<ImageView>(R.id.camera_icon)
        cameraButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page10::class.java)
            startActivity(intent)
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}