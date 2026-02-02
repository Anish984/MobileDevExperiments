package com.example.ex_01a

import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvSample = findViewById<TextView>(R.id.tvSampleText)
        val btnColor = findViewById<Button>(R.id.btnChangeColor)
        val btnFont = findViewById<Button>(R.id.btnChangeFont)
        val btnToast = findViewById<Button>(R.id.btnShowToast)

        // 1. Change Color Logic
        var colorToggle = true
        btnColor.setOnClickListener {
            if (colorToggle) {
                tvSample.setTextColor(Color.RED)
            } else {
                tvSample.setTextColor(Color.BLUE)
            }
            colorToggle = !colorToggle // Switch state for next click
        }

        // 2. Change Font Style Logic
        var fontToggle = true
        btnFont.setOnClickListener {
            if (fontToggle) {
                tvSample.setTypeface(null, Typeface.BOLD)
            } else {
                tvSample.setTypeface(null, Typeface.ITALIC)
            }
            fontToggle = !fontToggle
        }

        // 3. Show Toast Message
        btnToast.setOnClickListener {
            Toast.makeText(this, "GUI attributes updated successfully!", Toast.LENGTH_SHORT).show()
        }
    }
}