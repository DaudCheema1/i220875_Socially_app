package com.daudCheema.i220875

import android.content.Intent
import android.os.Bundle
import android.text.Html
import android.widget.ImageView
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity_page21 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_page21)

        val statusTextView = findViewById<TextView>(R.id.like_text)
        val htmlText = getString(R.string.status_text_8)
        statusTextView.text = Html.fromHtml(htmlText, Html.FROM_HTML_MODE_LEGACY)


        val profileButton = findViewById<ImageButton>(R.id.big_profile_button)
        profileButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page20::class.java)
            startActivity(intent)
        }

        val backButton = findViewById<ImageView>(R.id.back_arrow_icon)
        backButton.setOnClickListener {
            val intent = Intent(this, MainActivity_page7::class.java)
            startActivity(intent)
        }

        val followbutton = findViewById<ImageView>(R.id.btn1)
        followbutton.setOnClickListener {
            val intent = Intent(this, MainActivity_page22::class.java)
            startActivity(intent)
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}