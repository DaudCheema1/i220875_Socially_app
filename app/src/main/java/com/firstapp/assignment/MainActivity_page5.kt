package com.firstapp.assignment

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.ImageButton
import android.content.Intent
import android.text.Html
import android.widget.Button
import android.widget.TextView

class MainActivity_page5 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_page5)

        val statusTextView = findViewById<TextView>(R.id.caption)
        val htmlText = getString(R.string.status_text_7)
        statusTextView.text = Html.fromHtml(htmlText, Html.FROM_HTML_MODE_LEGACY)

        val statusTextView2 = findViewById<TextView>(R.id.interactions)
        val htmlText2 = getString(R.string.interactions)
        statusTextView2.text = Html.fromHtml(htmlText2, Html.FROM_HTML_MODE_LEGACY)




        val searchButton = findViewById<ImageButton>(R.id.search_button)
        searchButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page6::class.java)
            startActivity(intent)
        }
        val heartButton = findViewById<ImageButton>(R.id.heart_button)
        heartButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page11::class.java)
            startActivity(intent)
        }

        val galleryButton = findViewById<ImageButton>(R.id.icon_button)
        galleryButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page16::class.java)
            startActivity(intent)
        }

        val profileButton = findViewById<ImageButton>(R.id.profile_button)
        profileButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page13::class.java)
            startActivity(intent)
        }

        val messageButton = findViewById<ImageButton>(R.id.forward_icon)
        messageButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page8::class.java)
            startActivity(intent)
        }

        val cameraButton = findViewById<ImageButton>(R.id.camera_icon)
        cameraButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page17::class.java)
            startActivity(intent)
        }


        val storyButton = findViewById<ImageButton>(R.id.Story2)
        storyButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page18::class.java)
            startActivity(intent)
        }

        val storyButton2 = findViewById<ImageButton>(R.id.Story3)
        storyButton2.setOnClickListener {
            val intent = Intent(this, MainActivity_page18::class.java)
            startActivity(intent)
        }

        val storyButton3 = findViewById<ImageButton>(R.id.Story4)
        storyButton3.setOnClickListener {
            val intent = Intent(this, MainActivity_page18::class.java)
            startActivity(intent)
        }

        val storyButton5 = findViewById<ImageButton>(R.id.Story5)
        storyButton5.setOnClickListener {
            val intent = Intent(this, MainActivity_page18::class.java)
            startActivity(intent)
        }




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}