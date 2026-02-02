package com.example.sample2 // Ensure this matches your package name at the top of your manifest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.sample2.R

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Link the UI elements from XML to Kotlin variables
        val etTemperature = findViewById<EditText>(R.id.etTemperature)
        val rgUnit = findViewById<RadioGroup>(R.id.rgUnit)
        val btnConvert = findViewById<Button>(R.id.btnConvert)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        // 2. Set up the click listener for the button
        btnConvert.setOnClickListener {
            val inputText = etTemperature.text.toString()

            if (inputText.isNotEmpty()) {
                val inputTemp = inputText.toDouble()

                // Determine which conversion to perform based on RadioButton selection
                val isToFahrenheit = rgUnit.checkedRadioButtonId == R.id.rbToFahrenheit

                if (isToFahrenheit) {
                    // Celsius to Fahrenheit: (C × 9/5) + 32
                    val result = (inputTemp * 9 / 5) + 32
                    tvResult.text = "%.2f °F".format(result)
                } else {
                    // Fahrenheit to Celsius: (F − 32) × 5/9
                    val result = (inputTemp - 32) * 5 / 9
                    tvResult.text = "%.2f °C".format(result)
                }
            } else {
                // Handle empty input to prevent the app from crashing
                tvResult.text = "Please enter a value"
            }
        }
    }
}