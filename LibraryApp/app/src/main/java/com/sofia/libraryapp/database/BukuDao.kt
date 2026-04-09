package com.sofia.libraryapp.database

import android.content.ContentValues
import com.sofia.libraryapp.model.Buku

class BukuDao(private val dbHelper: DatabaseHelper) {

    fun insert(buku: Buku): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("judul", buku.judul)
            put("pengarang", buku.pengarang)
            put("isbn", buku.isbn)
            put("tahun", buku.tahun)
            put("stok", buku.stok)
        }
        return db.insert("buku", null, values)
    }

    fun getAll(): List<Buku> {
        val list = mutableListOf<Buku>()
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM buku", null)

        cursor.use {
            while (it.moveToNext()) {
                list.add(
                    Buku(
                        id = it.getInt(0),
                        judul = it.getString(1),
                        pengarang = it.getString(2),
                        isbn = it.getString(3),
                        tahun = it.getInt(4),
                        stok = it.getInt(5)
                    )
                )
            }
        }
        return list
    }

    fun update(b: Buku) {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("judul", b.judul)
            put("pengarang", b.pengarang)
            put("isbn", b.isbn)
            put("tahun", b.tahun)
            put("stok", b.stok)
        }
        db.update("buku", values, "id=?", arrayOf(b.id.toString()))
    }

    fun delete(id: Int) {
        val db = dbHelper.writableDatabase
        db.delete("buku", "id=?", arrayOf(id.toString()))
    }

    fun getBukuPopuler(): List<String> {
        val db = dbHelper.readableDatabase
        val list = mutableListOf<String>()

        val query = """
        SELECT b.judul, b.pengarang, COUNT(p.id) AS frekuensi
        FROM buku b
        LEFT JOIN peminjaman p ON b.id = p.buku_id
        GROUP BY b.id
        ORDER BY frekuensi DESC
        LIMIT 5
    """.trimIndent()

        val cursor = db.rawQuery(query, null)

        cursor.use {
            while (it.moveToNext()) {
                val judul = it.getString(0)
                val freq = it.getInt(2)
                list.add("$judul (${freq}x dipinjam)")
            }
        }

        return list
    }
}