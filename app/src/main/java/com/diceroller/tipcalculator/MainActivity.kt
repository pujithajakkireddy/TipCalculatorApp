package com.diceroller.tipcalculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var billAmountEditText: EditText
    private lateinit var tipSeekBar: SeekBar
    private lateinit var tipPercentageValue: TextView
    private lateinit var calculateButton: Button
    private lateinit var tipAmountEditText: EditText
    private lateinit var totalAmountEditText: EditText

    @Suppress("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        billAmountEditText = findViewById(R.id.billAmountEditText)
        tipSeekBar = findViewById(R.id.tipSeekBar)
        tipPercentageValue = findViewById(R.id.tipPercentageValue)
        calculateButton = findViewById(R.id.calculateButton)
        tipAmountEditText = findViewById(R.id.tipAmountEditText)
        totalAmountEditText = findViewById(R.id.totalAmountEditText)

        // Set initial tip percentage text
        tipPercentageValue.text = "${tipSeekBar.progress}%"

        // Update tip percentage as the user moves the slider
        tipSeekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                tipPercentageValue.text = "$progress%"
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        // On button click, calculate the tip
        calculateButton.setOnClickListener {
            calculateTip()
        }
    }

    private fun calculateTip() {
        val billAmountString = billAmountEditText.text.toString()

        if (billAmountString.isEmpty()) {
            Toast.makeText(this, "Please enter a bill amount.", Toast.LENGTH_SHORT).show()
            return
        }

        val billAmount = billAmountString.toDoubleOrNull()
        if (billAmount == null || billAmount < 0) {
            Toast.makeText(this, "Please enter a valid bill amount.", Toast.LENGTH_SHORT).show()
            return
        }

        val tipPercentage = tipSeekBar.progress / 100.0
        val tipAmount = billAmount * tipPercentage
        val totalAmount = billAmount + tipAmount

        val formattedTip = String.format(Locale.US, "%.2f", tipAmount)
        val formattedTotal = String.format(Locale.US, "%.2f", totalAmount)

        tipAmountEditText.setText(formattedTip)
        totalAmountEditText.setText(formattedTotal)
    }
}