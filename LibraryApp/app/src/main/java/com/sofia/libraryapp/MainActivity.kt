package com.sofia.libraryapp

import android.os.Bundle
import android.widget.TextView
import android.content.Intent
import android.widget.Button
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.sofia.libraryapp.adapter.BukuAdapter
import com.sofia.libraryapp.database.BukuDao
import com.sofia.libraryapp.database.DatabaseHelper
import com.sofia.libraryapp.database.PeminjamanDao
import com.sofia.libraryapp.model.Buku

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var tvStats: TextView

    private lateinit var bukuDao: BukuDao
    private lateinit var peminjamanDao: PeminjamanDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        findViewById<Button>(R.id.btnBuku).setOnClickListener {
            startActivity(Intent(this, BukuActivity::class.java))
        }

        findViewById<Button>(R.id.btnAnggota).setOnClickListener {
            startActivity(Intent(this, AnggotaActivity::class.java))
        }

        findViewById<Button>(R.id.btnPinjam).setOnClickListener {
            startActivity(Intent(this, PeminjamanActivity::class.java))
        }

        recyclerView = findViewById(R.id.recyclerView)
        tvStats = findViewById(R.id.tvStats)

        recyclerView.layoutManager = LinearLayoutManager(this)

        val dbHelper = DatabaseHelper(this)
        bukuDao = BukuDao(dbHelper)
        peminjamanDao = PeminjamanDao(dbHelper)

        insertDummyBooks()
        loadData()
    }

    private fun loadData() {
        val data = bukuDao.getAll()

        Log.d("DB_TEST", "DATA: ${data.size}")

        recyclerView.adapter = BukuAdapter(data)
        tvStats.text = peminjamanDao.getStats()
    }

    private fun insertDummyBooks() {
        if (bukuDao.getAll().isNotEmpty()) return

        val books = listOf(
            Buku(0,"The Art of War","Sun Tzu","1",500,10),
            Buku(0,"On War","Clausewitz","2",1832,8),
            Buku(0,"Infantry Attacks","Rommel","3",1937,6),
            Buku(0,"Panzer Leader","Guderian","4",1952,7),
            Buku(0,"Strategy","Liddell Hart","5",1954,5),
            Buku(0,"The Second World War","Churchill","6",1948,9),
            Buku(0,"Band of Brothers","Ambrose","7",1992,10),
            Buku(0,"With the Old Breed","Sledge","8",1981,8),
            Buku(0,"Black Hawk Down","Bowden","9",1999,7),
            Buku(0,"American Sniper","Chris Kyle","10",2012,6),
            Buku(0,"Lone Survivor","Luttrell","11",2007,7),
            Buku(0,"No Easy Day","Mark Owen","12",2012,6),
            Buku(0,"Ghost Wars","Steve Coll","13",2004,5),
            Buku(0,"The Kill Chain","Christian Brose","14",2020,5),
            Buku(0,"Call Sign Chaos","Jim Mattis","15",2019,7),
            Buku(0,"War","Sebastian Junger","16",2010,6),
            Buku(0,"Modern Warfare","Krepinevich","17",2012,5),
            Buku(0,"The Pentagon's Brain","Jacobsen","18",2015,5),
            Buku(0,"D-Day","Stephen Ambrose","19",1994,8),
            Buku(0,"Stalingrad","Antony Beevor","20",1998,9)
        )

        books.forEach { bukuDao.insert(it) }
    }
}