package com.firstapp.assignment

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.text.Html
import android.widget.ImageButton
import android.widget.TextView

class MainActivity_page11 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_page11)

        val statusTextView = findViewById<TextView>(R.id.status_11)
        val htmlText = getString(R.string.status_text)
        statusTextView.text = Html.fromHtml(htmlText, Html.FROM_HTML_MODE_LEGACY)

        val statusTextView2 = findViewById<TextView>(R.id.status_21)
        val htmlText2 = getString(R.string.status_text_2)
        statusTextView2.text = Html.fromHtml(htmlText2, Html.FROM_HTML_MODE_LEGACY)

        val statusTextView3 = findViewById<TextView>(R.id.status_31)
        val htmlText3 = getString(R.string.status_text_3)
        statusTextView3.text = Html.fromHtml(htmlText3, Html.FROM_HTML_MODE_LEGACY)

        val statusTextView4 = findViewById<TextView>(R.id.status_61)
        val htmlText4 = getString(R.string.status_text_4)
        statusTextView4.text = Html.fromHtml(htmlText4, Html.FROM_HTML_MODE_LEGACY)

        val statusTextView5 = findViewById<TextView>(R.id.status_91)
        val htmlText5 = getString(R.string.status_text_5)
        statusTextView5.text = Html.fromHtml(htmlText5, Html.FROM_HTML_MODE_LEGACY)

        val statusTextView6 = findViewById<TextView>(R.id.status_101)
        val htmlText6= getString(R.string.status_text_6)
        statusTextView6.text = Html.fromHtml(htmlText6, Html.FROM_HTML_MODE_LEGACY)


        val homeButton = findViewById<ImageButton>(R.id.house_button)
        homeButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page5::class.java)
            startActivity(intent)
        }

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


        val youButton = findViewById<TextView>(R.id.You_button)
        youButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page12::class.java)  // replace TargetActivity with your actual activity class
            startActivity(intent)
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}