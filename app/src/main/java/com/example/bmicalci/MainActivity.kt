package com.example.bmicalci

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var ed: EditText
    private lateinit var edit: EditText
    private lateinit var b: Button

    private val user = "BAC"
    private val pass = "1620"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        ed = findViewById(R.id.ed1)
        edit = findViewById(R.id.ed2)
        b = findViewById(R.id.button)

        b.setOnClickListener {
            if (ed.text.toString() == user && edit.text.toString() == pass) {
                Toast.makeText(this, "Logged in Successfully", Toast.LENGTH_LONG).show()
                val intent = Intent(this, values::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Unsuccessful", Toast.LENGTH_LONG).show()
            }
        }
    }
}
