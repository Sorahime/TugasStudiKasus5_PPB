package com.sofia.libraryapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.sofia.libraryapp.R
import com.sofia.libraryapp.model.PeminjamanDetail

class PeminjamanAdapter(
    private val data: List<PeminjamanDetail>,
    private val onReturn: (PeminjamanDetail) -> Unit
) : RecyclerView.Adapter<PeminjamanAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvInfo: TextView = view.findViewById(R.id.tvInfo)
        val btnKembali: Button = view.findViewById(R.id.btnKembali)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_peminjaman, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = data[position]

        holder.tvInfo.text = "${item.judul} - ${item.nama} (${item.hari} hari)"

        holder.btnKembali.setOnClickListener {
            onReturn(item)
        }
    }

    override fun getItemCount() = data.size
}