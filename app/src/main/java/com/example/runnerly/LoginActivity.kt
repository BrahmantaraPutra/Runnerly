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
import com.example.runnerly.models.LoginRequest
import com.example.runnerly.models.LoginResponse
import retrofit2.Call
import retrofit2.Response
import retrofit2.Callback
import com.example.runnerly.models.*
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class LoginActivity : AppCompatActivity() {

    private lateinit var email : EditText
    private lateinit var password : EditText
    private lateinit var btnlogin : Button
    private lateinit var linkregister : TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.login_page)

        email = findViewById(R.id.txt_email)
        password = findViewById(R.id.txt_password)
        btnlogin = findViewById(R.id.btn_login)
        linkregister = findViewById(R.id.link_register)

        btnlogin.setOnClickListener {
            loginuser()
        }

        linkregister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }

    private fun loginuser(){
        val emailtext = email.text.toString()
        val passwordtext = password.text.toString()

        if(emailtext.isEmpty() || passwordtext.isEmpty()){
            Toast.makeText(this,"Email dan Password wajib di isi", Toast.LENGTH_SHORT).show()
            return
        }

        val request = LoginRequest(
            email = emailtext,
            password = passwordtext
        )

        ApiClient.instance.login(request)
            .enqueue(object  : Callback<LoginResponse>{
                override fun onResponse(
                    call : Call<LoginResponse>,
                    response: Response<LoginResponse>
                ){
                    if(response.isSuccessful){

                        val user = response.body()?.user

                        val intent = Intent(this@LoginActivity, HomeActivity::class.java)

                        intent.putExtra("USER_ID",user?.id)
                        intent.putExtra("USER_EMAIL",user?.email)
                        intent.putExtra("USERNAME",user?.username)

                        Toast.makeText(this@LoginActivity, "Selamat datang di Runnerly App", Toast.LENGTH_SHORT).show()
                        startActivity(intent)
                        finish()

                    }else{
                        Toast.makeText(this@LoginActivity,"Login Gagal", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<LoginResponse?>, t: Throwable) {
                    Toast.makeText(this@LoginActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
    }
}