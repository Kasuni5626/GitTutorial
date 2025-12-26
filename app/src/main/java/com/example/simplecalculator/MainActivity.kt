package com.example.simplecalculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var num1: EditText
    private lateinit var num2: EditText
    private lateinit var result: TextView
    private lateinit var add: Button
    private lateinit var sub: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Link XML views with Kotlin variables
        num1 = findViewById(R.id.Num1)
        num2 = findViewById(R.id.Num2)
        result = findViewById(R.id.Answer)
        add = findViewById(R.id.button_Add)
        sub = findViewById(R.id.button_Sub)

        // ADD button logic
        add.setOnClickListener {
            val number1 = num1.text.toString().toInt()
            val number2 = num2.text.toString().toInt()
            val sum = number1 + number2
            result.text = sum.toString()
        }

        // SUB button logic
        sub.setOnClickListener {
            val number1 = num1.text.toString().toInt()
            val number2 = num2.text.toString().toInt()
            val difference = number1 - number2
            result.text = difference.toString()
        }
    }
}
