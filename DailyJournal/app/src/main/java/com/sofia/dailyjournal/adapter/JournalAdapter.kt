package com.sofia.dailyjournal.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.sofia.dailyjournal.R

class JournalAdapter(
    private val data: List<String>,
    private val onClick: (String) -> Unit
) : RecyclerView.Adapter<JournalAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvItem: TextView = view.findViewById(R.id.tvItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_journal, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val filename = data[position]

        holder.tvItem.text = filename
            .replace("journal_", "")
            .replace(".txt", "")

        holder.itemView.setOnClickListener {
            onClick(filename)
        }
    }

    override fun getItemCount(): Int = data.size
}