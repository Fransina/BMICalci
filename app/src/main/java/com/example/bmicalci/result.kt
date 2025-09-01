package com.example.bmicalci

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class result : AppCompatActivity() {

    private lateinit var t: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        t = findViewById(R.id.textView8)

        val st = intent.getStringExtra("BMI") ?: "0"
        val bmiValue = st.toFloatOrNull() ?: 0f

        val bmiCategory = when {
            bmiValue < 18.5 -> "Underweight"
            bmiValue < 25 -> "Normal weight"
            bmiValue < 30 -> "Overweight"
            else -> "Obese"
        }

        t.text = "Your BMI is: $st\nCategory: $bmiCategory"
    }
}
