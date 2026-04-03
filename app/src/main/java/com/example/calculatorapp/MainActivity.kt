package com.example.calculatorapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var input1 = findViewById<EditText>(R.id.t1)
        var input2 = findViewById<EditText>(R.id.t2)

        var b_add = findViewById<Button>(R.id.button)
        var result = findViewById<TextView>(R.id.result1)

        b_add.setOnClickListener {
            val num1Str = input1.text.toString()
            val num2Str = input2.text.toString()


            if (num1Str.isNotEmpty() && num2Str.isNotEmpty()) {
                val n1 = num1Str.toDouble()
                val n2 = num2Str.toDouble()

                val sum = n1 + n2

                // Display the result
                result.text = "Result: $sum"
            } else {
                Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show()
            }
        }
    }
}