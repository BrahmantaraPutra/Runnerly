package com.example.runnerly

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ChallangesActivity     : AppCompatActivity() {

    private lateinit var btnback : ImageView
    private lateinit var btnleader : Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.challanges_page)

        btnback = findViewById(R.id.btn_backch)
        btnleader = findViewById(R.id.btn_leaderbord)

        btnback.setOnClickListener {
            finish()
        }

        btnleader.setOnClickListener {
            startActivity(Intent(this, LeaderboardActivity::class.java))
        }
    }
}