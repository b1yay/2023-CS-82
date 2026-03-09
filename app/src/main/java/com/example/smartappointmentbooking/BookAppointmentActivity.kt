package com.example.smartappointmentbooking

import android.content.Intent
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class BookAppointmentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_appointment)

        val name = findViewById<EditText>(R.id.etName)
        val phone = findViewById<EditText>(R.id.etPhone)
        val email = findViewById<EditText>(R.id.etEmail)

        val spinner = findViewById<Spinner>(R.id.spinnerType)
        val datePicker = findViewById<DatePicker>(R.id.datePicker)
        val timePicker = findViewById<TimePicker>(R.id.timePicker)

        val genderGroup = findViewById<RadioGroup>(R.id.radioGender)
        val terms = findViewById<CheckBox>(R.id.checkTerms)

        val confirm = findViewById<Button>(R.id.btnConfirm)

        val appointmentTypes = arrayOf(
            "Doctor Consultation",
            "Dentist Appointment",
            "Eye Specialist",
            "Skin Specialist",
            "General Checkup"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            appointmentTypes
        )

        spinner.adapter = adapter

        confirm.setOnClickListener {

            if (name.text.toString().isEmpty()) {
                name.error = "Enter name"
                return@setOnClickListener
            }

            if (phone.text.toString().isEmpty()) {
                phone.error = "Enter phone"
                return@setOnClickListener
            }

            if (email.text.toString().isEmpty()) {
                email.error = "Enter email"
                return@setOnClickListener
            }

            if (!terms.isChecked) {
                Toast.makeText(this, "Accept Terms", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val gender =
                if (genderGroup.checkedRadioButtonId == R.id.rMale) "Male"
                else "Female"

            val date =
                datePicker.dayOfMonth.toString() + "/" +
                        (datePicker.month + 1) + "/" +
                        datePicker.year

            val hour: Int
            val minute: Int

            if (Build.VERSION.SDK_INT >= 23) {
                hour = timePicker.hour
                minute = timePicker.minute
            } else {
                hour = timePicker.currentHour
                minute = timePicker.currentMinute
            }

            val time = "$hour:$minute"

            val intent = Intent(this, ConfirmationActivity::class.java)

            intent.putExtra("name", name.text.toString())
            intent.putExtra("phone", phone.text.toString())
            intent.putExtra("email", email.text.toString())
            intent.putExtra("type", spinner.selectedItem.toString())
            intent.putExtra("date", date)
            intent.putExtra("time", time)
            intent.putExtra("gender", gender)

            startActivity(intent)
        }
    }
}