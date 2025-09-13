package com.firstapp.assignment

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity_page7 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_page7)

        val clearButton = findViewById<TextView>(R.id.cancel)
        clearButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page6::class.java)
            startActivity(intent)
        }

        val accountButton = findViewById<ImageView>(R.id.profile)
        accountButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page21::class.java)
            startActivity(intent)
        }

        val accountButton2 = findViewById<ImageView>(R.id.profile2)
        accountButton2.setOnClickListener {
            val intent = Intent(this, MainActivity_page21::class.java)
            startActivity(intent)
        }

        val accountButton3 = findViewById<ImageView>(R.id.profile3)
        accountButton3.setOnClickListener {
            val intent = Intent(this, MainActivity_page21::class.java)
            startActivity(intent)
        }

        val accountButton4 = findViewById<ImageView>(R.id.profile4)
        accountButton4.setOnClickListener {
            val intent = Intent(this, MainActivity_page21::class.java)
            startActivity(intent)
        }

        val accountButton5 = findViewById<ImageView>(R.id.profile5)
        accountButton5.setOnClickListener {
            val intent = Intent(this, MainActivity_page21::class.java)
            startActivity(intent)
        }

        val accountButton6 = findViewById<ImageView>(R.id.profile6)
        accountButton6.setOnClickListener {
            val intent = Intent(this, MainActivity_page21::class.java)
            startActivity(intent)
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}