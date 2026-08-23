package com.example.myapplicationlab11

import android.graphics.Color
import android.os.Bundle
import android.text.InputFilter
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {

    private lateinit var redChannelLayout: TextInputLayout
    private lateinit var greenChannelLayout: TextInputLayout
    private lateinit var blueChannelLayout: TextInputLayout

    private lateinit var redChannelEditText: TextInputEditText
    private lateinit var greenChannelEditText: TextInputEditText
    private lateinit var blueChannelEditText: TextInputEditText

    private lateinit var createColorButton: MaterialButton
    private lateinit var colorDisplayTextView: TextView

    private val hexFilter = InputFilter { source, start, end, _, _, _ ->
        for (i in start until end) {
            if (!source[i].toString().matches(Regex("[0-9a-fA-F]"))) {
                return@InputFilter ""
            }
        }
        null
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        redChannelLayout = findViewById(R.id.redChannelLayout)
        greenChannelLayout = findViewById(R.id.greenChannelLayout)
        blueChannelLayout = findViewById(R.id.blueChannelLayout)

        redChannelEditText = findViewById(R.id.redChannelEditText)
        greenChannelEditText = findViewById(R.id.greenChannelEditText)
        blueChannelEditText = findViewById(R.id.blueChannelEditText)

        createColorButton = findViewById(R.id.createColorButton)
        colorDisplayTextView = findViewById(R.id.colorDisplayTextView)

        val filters = arrayOf(hexFilter, InputFilter.LengthFilter(2))
        redChannelEditText.filters = filters
        greenChannelEditText.filters = filters
        blueChannelEditText.filters = filters

        createColorButton.setOnClickListener {
            createColor()
        }
    }

    private fun createColor() {
        val red = redChannelEditText.text.toString()
        val green = greenChannelEditText.text.toString()
        val blue = blueChannelEditText.text.toString()

        var isValid = true

        if (!isValidHexPair(red)) {
            redChannelLayout.error = "Enter 2 hex characters"
            isValid = false
        } else {
            redChannelLayout.error = null
        }

        if (!isValidHexPair(green)) {
            greenChannelLayout.error = "Enter 2 hex characters"
            isValid = false
        } else {
            greenChannelLayout.error = null
        }

        if (!isValidHexPair(blue)) {
            blueChannelLayout.error = "Enter 2 hex characters"
            isValid = false
        } else {
            blueChannelLayout.error = null
        }

        if (!isValid) {
            Toast.makeText(this, "Please fix the highlighted fields", Toast.LENGTH_SHORT).show()
            return
        }

        val hexColorString = "#$red$green$blue"

        try {
            val color = Color.parseColor(hexColorString)
            colorDisplayTextView.setBackgroundColor(color)
            colorDisplayTextView.text = hexColorString.uppercase()
        } catch (e: IllegalArgumentException) {
            Toast.makeText(this, "Invalid color value", Toast.LENGTH_SHORT).show()
        }
    }

    private fun isValidHexPair(value: String): Boolean {
        return value.length == 2 && value.matches(Regex("[0-9a-fA-F]{2}"))
    }
}