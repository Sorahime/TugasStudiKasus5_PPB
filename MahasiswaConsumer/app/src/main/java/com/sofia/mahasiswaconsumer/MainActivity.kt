package com.sofia.mahasiswaconsumer

import android.content.Intent
import android.database.Cursor
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import androidx.loader.app.LoaderManager
import androidx.loader.content.CursorLoader
import androidx.loader.content.Loader
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.sofia.mahasiswaconsumer.adapter.MahasiswaAdapter
import com.sofia.mahasiswaconsumer.model.Mahasiswa

class MainActivity : AppCompatActivity(),
    LoaderManager.LoaderCallbacks<Cursor> {

    val uri = Uri.parse("content://com.sofia.mahasiswaprovider/mahasiswa")
    val cursor = contentResolver.query(uri, null, null, null, null)

    private lateinit var recyclerView: RecyclerView
    private lateinit var spinner: Spinner

    private var filterProdi: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        spinner = findViewById(R.id.spinner)

        recyclerView.layoutManager = LinearLayoutManager(this)

        setupSpinner()
        LoaderManager.getInstance(this).initLoader(1, null, this)
    }

    private fun setupSpinner() {
        val prodiList = listOf("Semua", "Informatika", "Sistem Informasi")

        spinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            prodiList
        )

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>,
                view: View?,
                position: Int,
                id: Long
            ) {
                filterProdi = if (position == 0) null else prodiList[position]
                LoaderManager.getInstance(this@MainActivity)
                    .restartLoader(1, null, this@MainActivity)
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }
    }

    override fun onCreateLoader(id: Int, args: Bundle?): Loader<Cursor> {
        val selection = if (filterProdi != null) "prodi=?" else null
        val argsSel = if (filterProdi != null) arrayOf(filterProdi!!) else null

        return CursorLoader(
            this,
            uri,
            null,
            selection,
            argsSel,
            null
        )
    }

    override fun onLoadFinished(loader: Loader<Cursor>, data: Cursor?) {
        val list = mutableListOf<Mahasiswa>()

        data?.use {
            while (it.moveToNext()) {
                list.add(
                    Mahasiswa(
                        it.getInt(0),
                        it.getString(1),
                        it.getString(2),
                        it.getString(3),
                        it.getInt(4),
                        it.getDouble(5)
                    )
                )
            }
        }

        recyclerView.adapter = MahasiswaAdapter(list) { mhs ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("id", mhs.id)
            startActivity(intent)
        }
    }

    override fun onLoaderReset(loader: Loader<Cursor>) {
        recyclerView.adapter = null
    }
}