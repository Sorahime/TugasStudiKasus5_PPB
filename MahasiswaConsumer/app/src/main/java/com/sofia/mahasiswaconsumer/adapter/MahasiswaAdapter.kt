package com.sofia.mahasiswaconsumer.adapter

import android.app.AlertDialog
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.sofia.mahasiswaconsumer.R
import com.sofia.mahasiswaconsumer.model.Mahasiswa

class MahasiswaAdapter(
    private val data: List<Mahasiswa>,
    private val onClick: (Mahasiswa) -> Unit
) : RecyclerView.Adapter<MahasiswaAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tv: TextView = view.findViewById(R.id.tvItem)

        init {
            view.setOnClickListener {
                onClick(data[adapterPosition])
            }

            view.setOnLongClickListener {
                AlertDialog.Builder(view.context)
                    .setTitle("Hapus data?")
                    .setPositiveButton("Ya") { _, _ ->
                        val uri = Uri.parse(
                            "content://com.sofia.mahasiswaprovider/mahasiswa/${data[adapterPosition].id}"
                        )
                        view.context.contentResolver.delete(uri, null, null)
                    }
                    .setNegativeButton("Batal", null)
                    .show()
                true
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_mahasiswa, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val mhs = data[position]
        holder.tv.text = "${mhs.nama} (${mhs.nim})"
    }

    override fun getItemCount(): Int = data.size
}