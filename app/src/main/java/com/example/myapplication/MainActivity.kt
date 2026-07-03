package com.example.myapplication

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Find the TextView to verify layout is loaded correctly
        val textView = findViewById<TextView>(R.id.main_text)
        textView.text = getString(R.string.hello_world)
    }
}
