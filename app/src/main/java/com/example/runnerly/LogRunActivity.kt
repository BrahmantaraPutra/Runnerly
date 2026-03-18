package com.example.runnerly

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.runnerly.api.ApiClient
import com.example.runnerly.api.ApiService
import com.example.runnerly.models.DurationRequest
import com.example.runnerly.models.LogRunRequest
import retrofit2.create
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import com.example.runnerly.models.*
import java.util.Calendar

class LogRunActivity : AppCompatActivity() {

    private lateinit var btnback : ImageView

    private lateinit var txtdate : EditText

    private lateinit var txtdistance : EditText

    private lateinit var txtduration : EditText

    private lateinit var btnsave : Button

    private var userId : Int = 0
    private var email : String? = null
    private var username : String? = null

    private var apiDate : String = ""

    private val monthNames = arrayOf(
        "January","February","March","April","May","June",
        "July","August","September","October","November","December"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.logrun_page)



        userId = intent.getIntExtra("USER_ID",0)
        email = intent.getStringExtra("USER_EMAIL")
        username = intent.getStringExtra("USERNAME")

        btnback = findViewById(R.id.btn_back)
        txtdate = findViewById(R.id.txt_date)
        txtdistance = findViewById(R.id.txt_distamce)
        txtduration = findViewById(R.id.txt_duration)
        btnsave = findViewById(R.id.btn_savelog)

        txtdate.setOnClickListener {

            val calendar = Calendar.getInstance()

            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePicker = DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->

                    val monthName = monthNames[selectedMonth]

                    val displayDate = "${monthName} ${selectedDay} , ${selectedYear}"
                    txtdate.setText(displayDate)

                     apiDate = String.format(
                        "%02d-%02d-%04d",
                        selectedDay,
                        selectedMonth + 1,
                        selectedYear
                    )

                },
                year,
                month,
                day
            )

            datePicker.show()
        }

        btnback.setOnClickListener {
            finish()
        }

        btnsave.setOnClickListener {
            logsave()
        }
    }

    private fun logsave(){
        val date = txtdate.text.toString()
        val distance = txtdistance.text.toString()
        val duration = txtduration.text.toString()

        if(date.isEmpty() || distance.isEmpty() || duration.isEmpty()){
            Toast.makeText(this,"Semua form wajib di isi", Toast.LENGTH_SHORT).show()
            return
        }

        val durationRequest = DurationRequest(
            time = duration
        )

        val request = LogRunRequest(
            userId = userId,
            date = apiDate,
            distance = distance.toInt(),
            duration = durationRequest
        )

        ApiClient.instance.logrun(request)
            .enqueue(object  : Callback<LogRunResponse>{
                override fun onResponse(
                    call: Call<LogRunResponse?>,
                    response: Response<LogRunResponse?>
                ) {
                    if(response.isSuccessful){
                        Toast.makeText(this@LogRunActivity,"Data berhasil di simpan", Toast.LENGTH_LONG).show()
                        finish()
                    }

                    else{
                        Toast.makeText(this@LogRunActivity, "Data gagal disimpan", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<LogRunResponse?>, t: Throwable) {
                    Toast.makeText(this@LogRunActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
    }
}