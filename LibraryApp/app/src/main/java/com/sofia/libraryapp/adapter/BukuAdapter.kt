package com.sofia.libraryapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.sofia.libraryapp.R
import com.sofia.libraryapp.model.Buku

class BukuAdapter(private val data: List<Buku>) :
    RecyclerView.Adapter<BukuAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvJudul: TextView = view.findViewById(R.id.tvJudul)
        val tvPengarang: TextView = view.findViewById(R.id.tvPengarang)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_buku, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val buku = data[position]
        holder.tvJudul.text = buku.judul
        holder.tvPengarang.text = buku.pengarang
    }

    override fun getItemCount(): Int = data.size
}