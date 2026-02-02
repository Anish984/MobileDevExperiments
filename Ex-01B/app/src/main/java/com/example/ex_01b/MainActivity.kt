package com.example.ex_01b

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Initialize our counter
    private var studentCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvCount = findViewById<TextView>(R.id.tvCount)
        val btnIn = findViewById<Button>(R.id.btnCheckIn)
        val btnOut = findViewById<Button>(R.id.btnCheckOut)

        // Increment Logic
        btnIn.setOnClickListener {
            studentCount++
            tvCount.text = studentCount.toString()
        }

        // Decrement Logic
        btnOut.setOnClickListener {
            if (studentCount > 0) {
                studentCount--
                tvCount.text = studentCount.toString()
            } else {
                // Prevent negative student count
                Toast.makeText(this, "Lounge is already empty!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}