package com.example.myapplication

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    lateinit var button: Button
    lateinit var editText: EditText
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        var r : Double = 0.0
        editText = findViewById(R.id.edittext1)
        button = findViewById(R.id.button1)
        button.setOnClickListener {
            r = editText.text.toString().toDoubleOrNull() ?: 0.0
            var obj = Class1()
            var area = obj.areaOfCircle(r)
            Toast.makeText(applicationContext,
                "The area is $area",
                Toast.LENGTH_SHORT).show()
        }
    }
}