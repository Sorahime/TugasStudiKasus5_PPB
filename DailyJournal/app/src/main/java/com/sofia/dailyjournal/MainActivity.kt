package com.sofia.dailyjournal

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.sofia.dailyjournal.adapter.JournalAdapter
import com.sofia.dailyjournal.data.JournalManager

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var manager: JournalManager
    private lateinit var etSearch: EditText

    override fun onResume() {
        super.onResume()
        loadData()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etSearch = findViewById(R.id.etSearch)
        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        manager = JournalManager(this)

        findViewById<android.view.View>(R.id.fab).setOnClickListener {
            startActivity(Intent(this, WriteActivity::class.java))
        }

        setupSearch()
    }

    private fun setupSearch() {
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val keyword = s.toString()

                val data = if (keyword.isEmpty()) {
                    manager.getAllEntries()
                } else {
                    manager.searchEntries(keyword)
                }

                val adapter = JournalAdapter(data) { filename ->
                    val intent = Intent(this@MainActivity, ReadActivity::class.java)
                    intent.putExtra("filename", filename)
                    startActivity(intent)
                }

                recyclerView.adapter = adapter
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    private fun loadData() {
        val data = manager.getAllEntries()
        val adapter = JournalAdapter(data) { filename ->
            val intent = Intent(this, ReadActivity::class.java)
            intent.putExtra("filename", filename)
            startActivity(intent)
        }

        recyclerView.adapter = adapter
    }
}