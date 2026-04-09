package com.sofia.dailyjournal

import android.os.Bundle
import android.widget.TextView
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.sofia.dailyjournal.data.JournalManager

class ReadActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_read)

        val textView = findViewById<TextView>(R.id.tvContent)
        val filename = intent.getStringExtra("filename")!!

        val manager = JournalManager(this)
        textView.text = manager.readEntry(filename)

        val btnExport = findViewById<Button>(R.id.btnExport)

        btnExport.setOnClickListener {
            val success = manager.exportToExternal(filename)
            Toast.makeText(this,
                if (success) "Berhasil export!" else "Gagal export",
                Toast.LENGTH_SHORT).show()
        }
    }
}