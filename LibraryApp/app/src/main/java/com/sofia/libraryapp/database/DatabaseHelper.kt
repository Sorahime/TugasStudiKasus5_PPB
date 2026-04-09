package com.sofia.libraryapp.database

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "library.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
            db.execSQL("""
                CREATE TABLE buku (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    judul TEXT,
                    pengarang TEXT,
                    isbn TEXT,
                    tahun INTEGER,
                    stok INTEGER
                )
            """)

            db.execSQL("""
                CREATE TABLE anggota (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nama TEXT,
                    email TEXT,
                    no_hp TEXT
                )
            """)

            db.execSQL("""
                CREATE TABLE peminjaman (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    buku_id INTEGER,
                    anggota_id INTEGER,
                    tgl_pinjam TEXT,
                    tgl_kembali TEXT,
                    status TEXT
                )
            """)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS buku")
        db.execSQL("DROP TABLE IF EXISTS anggota")
        db.execSQL("DROP TABLE IF EXISTS peminjaman")
        onCreate(db)
    }
}