package com.example.calculatorapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.ComponentActivity
import android.text.InputType
import android.view.Gravity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // main container setup
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(50, 50, 50, 50)
        }

        val editText1 = EditText(this).apply {
            hint = "Enter first number"
            textSize = 18f
            // allow decimals and negatives
            inputType = InputType.TYPE_CLASS_NUMBER or
                    InputType.TYPE_NUMBER_FLAG_DECIMAL or
                    InputType.TYPE_NUMBER_FLAG_SIGNED
        }

        val editText2 = EditText(this).apply {
            hint = "Enter second number"
            textSize = 18f
            inputType = InputType.TYPE_CLASS_NUMBER or
                    InputType.TYPE_NUMBER_FLAG_DECIMAL or
                    InputType.TYPE_NUMBER_FLAG_SIGNED
        }

        val resultView = TextView(this).apply {
            text = "Answer will appear here"
            textSize = 20f
        }

        // define buttons
        val btnAdd = Button(this).apply { text = "Add (+)" }
        val btnSubtract = Button(this).apply { text = "Subtract (−)" }
        val btnMultiply = Button(this).apply { text = "Multiply (×)" }
        val btnDivide = Button(this).apply { text = "Divide (÷)" }
        val btnModulus = Button(this).apply { text = "Modulus (%)" }
        val btnAverage = Button(this).apply { text = "Average" }
        val btnClear = Button(this).apply { text = "Clear" }

        // helper to parse the inputs safely
        fun getNumbers(): Pair<Double?, Double?> {
            val num1 = editText1.text.toString().toDoubleOrNull()
            val num2 = editText2.text.toString().toDoubleOrNull()
            return Pair(num1, num2)
        }

        btnAdd.setOnClickListener {
            val (num1, num2) = getNumbers()
            if (num1 != null && num2 != null) {
                val sum = num1 + num2
                // format to 2 decimal places
                resultView.text = "Answer: ${String.format("%.2f", sum)}"
            } else {
                resultView.text = "Please enter valid numbers"
            }
        }

        btnSubtract.setOnClickListener {
            val (num1, num2) = getNumbers()
            if (num1 != null && num2 != null) {
                val diff = num1 - num2
                resultView.text = "Answer: ${String.format("%.2f", diff)}"
            } else {
                resultView.text = "Please enter valid numbers"
            }
        }

        btnMultiply.setOnClickListener {
            val (num1, num2) = getNumbers()
            if (num1 != null && num2 != null) {
                val prod = num1 * num2
                resultView.text = "Answer: ${String.format("%.2f", prod)}"
            } else {
                resultView.text = "Please enter valid numbers"
            }
        }

        btnDivide.setOnClickListener {
            val (num1, num2) = getNumbers()
            if (num1 != null && num2 != null) {
                // check for zero before dividing
                if (num2 != 0.0) {
                    val quot = num1 / num2
                    resultView.text = "Answer: ${String.format("%.2f", quot)}"
                } else {
                    resultView.text = "Cannot divide by zero"
                }
            } else {
                resultView.text = "Please enter valid numbers"
            }
        }

        btnModulus.setOnClickListener {
            val (num1, num2) = getNumbers()
            if (num1 != null && num2 != null) {
                // cant mod by zero either
                if (num2 != 0.0) {
                    val rem = num1 % num2
                    resultView.text = "Answer: ${String.format("%.2f", rem)}"
                } else {
                    resultView.text = "Cannot mod by zero"
                }
            } else {
                resultView.text = "Please enter valid numbers"
            }
        }

        btnAverage.setOnClickListener {
            val (num1, num2) = getNumbers()
            if (num1 != null && num2 != null) {
                // basic average formula
                val avg = (num1 + num2) / 2
                resultView.text = "Answer: ${String.format("%.2f", avg)}"
            } else {
                resultView.text = "Please enter valid numbers"
            }
        }

        // button to clear fields
        btnClear.setOnClickListener {
            editText1.text.clear()
            editText2.text.clear()
            resultView.text = "Answer will appear here"
        }

        // add everything to the view
        layout.addView(editText1)
        layout.addView(editText2)
        layout.addView(btnAdd)
        layout.addView(btnSubtract)
        layout.addView(btnMultiply)
        layout.addView(btnDivide)
        layout.addView(btnModulus)
        layout.addView(btnAverage)
        layout.addView(btnClear)
        layout.addView(resultView)

        setContentView(layout)
    }
}