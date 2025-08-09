package com.diceroller.tipcalculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var billAmountEditText: EditText
    private lateinit var tipOptionsRadioGroup: RadioGroup
    private lateinit var calculateButton: Button
    private lateinit var tipAmountTextView: TextView
    private lateinit var totalAmountTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        billAmountEditText = findViewById(R.id.billAmountEditText)
        tipOptionsRadioGroup = findViewById(R.id.tipOptionsRadioGroup)
        calculateButton = findViewById(R.id.calculateButton)
        tipAmountTextView = findViewById(R.id.tipAmountTextView)
        totalAmountTextView = findViewById(R.id.totalAmountTextView)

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

        val tipPercentage = when (tipOptionsRadioGroup.checkedRadioButtonId) {
            R.id.radio10Percent -> 0.10
            R.id.radio15Percent -> 0.15
            R.id.radio20Percent -> 0.20
            else -> 0.15
        }

        val tipAmount = billAmount * tipPercentage
        val totalAmount = billAmount + tipAmount

        val formattedTip = String.format(Locale.US, "Tip Amount: $%.2f", tipAmount)
        val formattedTotal = String.format(Locale.US, "Total Amount: $%.2f", totalAmount)

        tipAmountTextView.text = formattedTip
        totalAmountTextView.text = formattedTotal
    }
}