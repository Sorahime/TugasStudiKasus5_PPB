package com.sofia.mahasiswaconsumer

import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val id = intent.getIntExtra("id", -1)

        val uri = Uri.parse("content://com.sofia.mahasiswaprovider/mahasiswa/$id")

        val cursor = contentResolver.query(uri, null, null, null, null)

        cursor?.use {
            if (it.moveToFirst()) {
                val text = """
                    Nama: ${it.getString(1)}
                    NIM: ${it.getString(2)}
                    Prodi: ${it.getString(3)}
                    Semester: ${it.getInt(4)}
                    IPK: ${it.getDouble(5)}
                """.trimIndent()

                findViewById<TextView>(R.id.tvDetail).text = text
            }
        }
    }
}