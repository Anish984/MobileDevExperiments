package com.example.sample

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val weightInput = findViewById<EditText>(R.id.etWeight)
        val heightInput = findViewById<EditText>(R.id.etHeight)
        val calculateBtn = findViewById<Button>(R.id.btnCalculate)
        val resultText = findViewById<TextView>(R.id.tvResult)

        calculateBtn.setOnClickListener {
            val weight = weightInput.text.toString().toDoubleOrNull()
            val height = heightInput.text.toString().toDoubleOrNull()

            if (weight != null && height != null) {
                // Convert height from cm to meters
                val heightInMeters = height / 100
                val bmi = weight / (heightInMeters * heightInMeters)

                // Display result formatted to 2 decimal places
                resultText.text = "Your BMI: %.2f".format(bmi)
            } else {
                resultText.text = "Please enter valid numbers"
            }
        }
    }
}

