package com.sofia.libraryapp.database

import android.content.ContentValues
import com.sofia.libraryapp.model.Anggota

class AnggotaDao(private val dbHelper: DatabaseHelper) {

    fun insert(anggota: Anggota): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("nama", anggota.nama)
            put("email", anggota.email)
            put("no_hp", anggota.noHp)
        }
        return db.insert("anggota", null, values)
    }

    fun getAll(): List<Anggota> {
        val list = mutableListOf<Anggota>()
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM anggota", null)

        cursor.use {
            while (it.moveToNext()) {
                list.add(
                    Anggota(
                        id = it.getInt(0),
                        nama = it.getString(1),
                        email = it.getString(2),
                        noHp = it.getString(3)
                    )
                )
            }
        }
        return list
    }

    fun update(a: Anggota) {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("nama", a.nama)
            put("email", a.email)
            put("no_hp", a.noHp)
        }
        db.update("anggota", values, "id=?", arrayOf(a.id.toString()))
    }

    fun delete(id: Int) {
        val db = dbHelper.writableDatabase
        db.delete("anggota", "id=?", arrayOf(id.toString()))
    }
}