package com.example.androidlr3

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class StorageActivity : AppCompatActivity() {

    private val fileName = "students_data.txt"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_storage)

        val tvStorageData = findViewById<TextView>(R.id.tvStorageData)
        val btnBack = findViewById<Button>(R.id.btnBack)

        val data = try {
            openFileInput(fileName).bufferedReader().use { it.readText() }
        } catch (e: Exception) {
            ""
        }

        if (data.isBlank()) {
            tvStorageData.text = "Сховище порожнє"
        } else {
            tvStorageData.text = data
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}