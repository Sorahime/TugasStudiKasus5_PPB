package com.sofia.dailyjournal

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.sofia.dailyjournal.data.JournalManager

class WriteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_write)

        val title = findViewById<EditText>(R.id.etTitle)
        val content = findViewById<EditText>(R.id.etContent)
        val btnSave = findViewById<Button>(R.id.btnSave)

        val manager = JournalManager(this)

        btnSave.setOnClickListener {
            manager.saveEntry(title.text.toString(), content.text.toString())
            finish()
        }
    }
}