package com.example.smartappointmentbooking

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class ConfirmationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmation)

        val summary = findViewById<TextView>(R.id.tvSummary)

        val name = intent.getStringExtra("name")
        val phone = intent.getStringExtra("phone")
        val email = intent.getStringExtra("email")
        val type = intent.getStringExtra("type")
        val date = intent.getStringExtra("date")
        val time = intent.getStringExtra("time")
        val gender = intent.getStringExtra("gender")

        summary.text =
            "Appointment Confirmed\n\n" +
                    "Name: $name\n" +
                    "Phone: $phone\n" +
                    "Email: $email\n" +
                    "Type: $type\n" +
                    "Date: $date\n" +
                    "Time: $time\n" +
                    "Gender: $gender"
    }
}