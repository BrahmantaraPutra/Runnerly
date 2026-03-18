package com.example.runnerly

import android.app.DatePickerDialog
import android.icu.util.LocaleData
import android.os.Bundle
import android.provider.CalendarContract
import android.widget.DatePicker
import android.widget.EditText
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class MyRunsActivity : AppCompatActivity() {

    private lateinit var startdate : EditText

    private lateinit var enddate : EditText

    private lateinit var btnback : ImageView

    private val calender = Calendar.getInstance()
    private val format = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.myruns_page)

        startdate = findViewById(R.id.start_date)
        enddate = findViewById(R.id.end_date)
        btnback = findViewById(R.id.btn_back)

        startdate.setOnClickListener {
            showDatePicker(startdate)
        }
        enddate.setOnClickListener {
            showDatePicker(enddate)
        }

        btnback.setOnClickListener {
            finish()
        }

    }

    private fun showDatePicker(target: EditText){
        val year = calender.get(Calendar.YEAR)
        val month = calender.get(Calendar.MONTH)
        val day = calender.get(Calendar.DAY_OF_MONTH)

        val datePicker = DatePickerDialog(
            this,
            {_, selectedYear, selectedMonth, selectedDay ->
                calender.set(selectedYear, selectedMonth, selectedDay)

                val formatedDate =  format.format(calender.time)
                target.setText(formatedDate)
            },
                    year,
                    month,
                    day
        )
        datePicker.show()
    }
}