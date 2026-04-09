package com.sofia.mahasiswaconsumer

import android.content.ContentValues
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class TambahActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tambah)

        val etNama = findViewById<EditText>(R.id.etNama)
        val etNim = findViewById<EditText>(R.id.etNim)

        findViewById<Button>(R.id.btnSave).setOnClickListener {

            val values = ContentValues().apply {
                put("nama", etNama.text.toString())
                put("nim", etNim.text.toString())
                put("prodi", "Informatika")
                put("semester", 3)
                put("ipk", 3.5)
            }

            contentResolver.insert(
                Uri.parse("content://com.sofia.mahasiswaprovider/mahasiswa"),
                values
            )

            finish()
        }
    }
}