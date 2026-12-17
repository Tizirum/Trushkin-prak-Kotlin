package ru.khramov.myapplication123

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val name = findViewById<EditText>(R.id.name)
        val text = findViewById<TextView>(R.id.text)

        findViewById<ImageButton>(R.id.button).setOnClickListener {
            text.text = if (name.text.isEmpty()) "Hello, friend!" else "Hello, ${name.text}"
        }
    }
}