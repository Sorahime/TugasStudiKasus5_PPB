package com.sofia.libraryapp

import android.app.AlertDialog
import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.sofia.libraryapp.adapter.BukuAdapter
import com.sofia.libraryapp.database.BukuDao
import com.sofia.libraryapp.database.DatabaseHelper
import com.sofia.libraryapp.model.Buku

class BukuActivity : AppCompatActivity() {

    private lateinit var dao: BukuDao
    private lateinit var rv: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_buku)

        rv = findViewById(R.id.rvBuku)
        rv.layoutManager = LinearLayoutManager(this)

        dao = BukuDao(DatabaseHelper(this))

        findViewById<android.view.View>(R.id.btnTambah).setOnClickListener {
            showDialogTambah()
        }

        loadData()
    }

    private fun loadData() {
        val data = dao.getAll()
        rv.adapter = BukuAdapter(data)
    }

    private fun showDialogTambah() {
        val input = EditText(this)
        input.hint = "Judul Buku"

        AlertDialog.Builder(this)
            .setTitle("Tambah Buku")
            .setView(input)
            .setPositiveButton("Simpan") { _, _ ->
                dao.insert(Buku(0, input.text.toString(), "Unknown", "0", 2020, 5))
                loadData()
                Toast.makeText(this, "Berhasil tambah", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Batal", null)
            .show()
    }
}