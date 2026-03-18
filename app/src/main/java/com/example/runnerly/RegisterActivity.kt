package com.example.runnerly

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.runnerly.api.ApiClient
import com.example.runnerly.models.RegisterRequest
import com.example.runnerly.models.RegisterResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit

class RegisterActivity : AppCompatActivity() {

    private lateinit var name : EditText
    private lateinit var email : EditText
    private lateinit var age : EditText
    private lateinit var password : EditText
    private lateinit var  linklogin : TextView

    private lateinit var btnregis : Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.register_page)

        name = findViewById(R.id.txt_name)
        email = findViewById(R.id.txt_email)
        age = findViewById(R.id.txt_age)
        password = findViewById(R.id.txt_password)
        linklogin = findViewById(R.id.link_login)
        btnregis = findViewById(R.id.btn_register)

        linklogin.setOnClickListener {
            finish()
        }

        btnregis.setOnClickListener {
            loadregis()
        }
    }

    private fun loadregis(){
        val fullname = name.text.toString()
        val email = email.text.toString()
        val agetext = age.text.toString()
        val ageint =  agetext.toInt()
        val password = password.text.toString()

        if (fullname.isEmpty() || email.isEmpty() || agetext.isEmpty() || password.isEmpty() ){
            Toast.makeText(this, "semua form wajib di isi", Toast.LENGTH_SHORT).show()
            return
        }
        if(ageint <= 13){
            Toast.makeText(this, "Umur harus di atas 13 tahun", Toast.LENGTH_SHORT).show()
            return
        }
        if(password.length < 6){
            Toast.makeText(this, "Password minimal 6 karakter", Toast.LENGTH_SHORT).show()
            return
        }

        val request = RegisterRequest(
            email = email,
            fullname = fullname,
            age = ageint,
            password = password
        )

        ApiClient.instance.register(request)
            .enqueue(object : Callback<RegisterResponse>{
                override fun onResponse(
                    call: Call<RegisterResponse>,
                    response: Response<RegisterResponse>
                ) {
                    if(response.isSuccessful){
                        Toast.makeText(this@RegisterActivity, "Registrasi Berhasil", Toast.LENGTH_SHORT).show()

                        finish()

                    }


                    else{
                        Toast.makeText(this@RegisterActivity, "Registrasi Gagal", Toast.LENGTH_SHORT).show()
                    }

                }

                override fun onFailure(call: Call<RegisterResponse>, t: Throwable) {
                    Toast.makeText(this@RegisterActivity, "error : ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
    }
}