package com.example.runnerly

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.runnerly.models.*
import retrofit2.Callback
import retrofit2.Call
import retrofit2.Response

class HomeActivity : AppCompatActivity() {

    private lateinit var btnlog : ImageView
    private lateinit var menulog : CardView
    private lateinit var menutropy : CardView

    private lateinit var menuruns : CardView

    private var userId : Int = 0
    private var email : String? = null
    private var username : String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.home_page)

        userId = intent.getIntExtra("USER_ID",0)
        email = intent.getStringExtra("USER_EMAIL")
        username = intent.getStringExtra("USERNAME")

        btnlog = findViewById(R.id.btn_logout)
        menulog = findViewById(R.id.menu_log)
        menutropy = findViewById(R.id.menu_challanges)
        menuruns = findViewById(R.id.runs_menu)

        btnlog.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        menulog.setOnClickListener {
            val intent = Intent(this, LogRunActivity::class.java)
            intent.putExtra("USER_ID", userId)
            intent.putExtra("USER_EMAIL", email)
            intent.putExtra("USERNAME", username)
            startActivity(intent)
        }

        menutropy.setOnClickListener {
            val intent = Intent(this, ChallangesActivity::class.java)
            intent.putExtra("USER_ID", userId)
            intent.putExtra("USER_EMAIL", email)
            intent.putExtra("USERNAME", username)
            startActivity(intent)
        }

        menuruns.setOnClickListener {
            startActivity(Intent(this, MyRunsActivity::class.java))
        }


    }
}