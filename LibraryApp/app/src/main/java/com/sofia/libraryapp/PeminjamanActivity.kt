package com.sofia.libraryapp

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.sofia.libraryapp.database.*
import com.sofia.libraryapp.adapter.*

class PeminjamanActivity : AppCompatActivity() {

    private lateinit var dao: PeminjamanDao
    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_peminjaman)

        val db = DatabaseHelper(this)
        val bukuDao = BukuDao(db)
        val anggotaDao = AnggotaDao(db)
        dao = PeminjamanDao(db)

        val spBuku = findViewById<Spinner>(R.id.spBuku)
        val spAnggota = findViewById<Spinner>(R.id.spAnggota)
        recyclerView = findViewById(R.id.rvLaporan)

        recyclerView.layoutManager = LinearLayoutManager(this)

        val bukuList = bukuDao.getAll()
        val anggotaList = anggotaDao.getAll()

        spBuku.adapter = ArrayAdapter(this,
            android.R.layout.simple_list_item_1,
            bukuList.map { it.judul })

        spAnggota.adapter = ArrayAdapter(this,
            android.R.layout.simple_list_item_1,
            anggotaList.map { it.nama })

        findViewById<Button>(R.id.btnPinjam).setOnClickListener {
            val b = bukuList[spBuku.selectedItemPosition]
            val a = anggotaList[spAnggota.selectedItemPosition]

            dao.prosesPeminjaman(b.id, a.id)
            loadLaporan()
        }

        loadLaporan()
    }

    private fun loadLaporan() {
        val data = dao.getPeminjamanDetail()

        recyclerView.adapter = PeminjamanAdapter(data) { item ->
            dao.kembali(item.id, item.bukuId)
            loadLaporan()
        }
    }
}