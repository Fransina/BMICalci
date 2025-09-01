package com.example.bmicalci

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class values : AppCompatActivity() {

    private lateinit var t: TextView
    private lateinit var tx: TextView
    private lateinit var b1: Button
    private lateinit var ed: EditText
    private lateinit var edit: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_values)

        t = findViewById(R.id.t4)
        tx = findViewById(R.id.t5)
        b1 = findViewById(R.id.button2)
        ed = findViewById(R.id.ed3)
        edit = findViewById(R.id.ed4)

        b1.setOnClickListener {
            try {
                val h = ed.text.toString().toFloat()
                val w = edit.text.toString().toFloat()

                if (h <= 0 || w <= 0) {
                    Toast.makeText(this, "Height and weight must be positive numbers", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                val BMI = w / (h * h)
                val d = String.format("%.2f", BMI)
                val intent = Intent(this, result::class.java)
                intent.putExtra("BMI", d)
                startActivity(intent)

            } catch (e: NumberFormatException) {
                Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
