package com.sofia.libraryapp

import android.app.AlertDialog
import android.os.Bundle
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.sofia.libraryapp.database.AnggotaDao
import com.sofia.libraryapp.database.DatabaseHelper
import com.sofia.libraryapp.model.Anggota

class AnggotaActivity : AppCompatActivity() {

    private lateinit var dao: AnggotaDao
    private lateinit var rv: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_anggota)

        rv = findViewById(R.id.rvAnggota)
        rv.layoutManager = LinearLayoutManager(this)

        dao = AnggotaDao(DatabaseHelper(this))

        findViewById<android.view.View>(R.id.btnTambah).setOnClickListener {
            val input = EditText(this)

            AlertDialog.Builder(this)
                .setTitle("Tambah Anggota")
                .setView(input)
                .setPositiveButton("Simpan") { _, _ ->
                    dao.insert(Anggota(0, input.text.toString(), "email@test.com", "08"))
                }
                .show()
        }
    }
}