package com.sofia.libraryapp.database

import android.content.ContentValues
import com.sofia.libraryapp.model.PeminjamanDetail

class PeminjamanDao(private val dbHelper: DatabaseHelper) {

    fun pinjam(bukuId: Int, anggotaId: Int): Boolean {
        val db = dbHelper.writableDatabase
        db.beginTransaction()

        return try {
            val values = ContentValues().apply {
                put("buku_id", bukuId)
                put("anggota_id", anggotaId)
                put("tgl_pinjam", System.currentTimeMillis().toString())
                put("status", "dipinjam")
            }

            val result = db.insert("peminjaman", null, values)
            if (result == -1L) throw Exception()

            db.execSQL(
                "UPDATE buku SET stok = stok - 1 WHERE id = ?",
                arrayOf(bukuId)
            )

            db.setTransactionSuccessful()
            true
        } catch (e: Exception) {
            false
        } finally {
            db.endTransaction()
        }
    }

    fun getPeminjamanAktif(): List<String> {
        val db = dbHelper.readableDatabase
        val list = mutableListOf<String>()

        val cursor = db.rawQuery("""
            SELECT b.judul, a.nama
            FROM peminjaman p
            INNER JOIN buku b ON p.buku_id = b.id
            INNER JOIN anggota a ON p.anggota_id = a.id
            WHERE p.status = 'dipinjam'
        """, null)

        cursor.use {
            while (it.moveToNext()) {
                list.add("${it.getString(0)} dipinjam oleh ${it.getString(1)}")
            }
        }

        return list
    }

    fun getPeminjamanDetail(): List<PeminjamanDetail> {
        val db = dbHelper.readableDatabase
        val list = mutableListOf<PeminjamanDetail>()

        val query = """
        SELECT p.id, b.id, b.judul, a.nama,
        julianday('now') - julianday(p.tgl_pinjam)
        FROM peminjaman p
        INNER JOIN buku b ON p.buku_id = b.id
        INNER JOIN anggota a ON p.anggota_id = a.id
        WHERE p.status='dipinjam'
    """.trimIndent()

        val cursor = db.rawQuery(query, null)

        cursor.use {
            while (it.moveToNext()) {
                list.add(
                    PeminjamanDetail(
                        id = it.getInt(0),
                        bukuId = it.getInt(1),
                        judul = it.getString(2),
                        nama = it.getString(3),
                        hari = it.getInt(4)
                    )
                )
            }
        }
        return list
    }

    fun getStats(): String {
        val db = dbHelper.readableDatabase

        val query = """
        SELECT
        (SELECT COUNT(*) FROM buku),
        (SELECT COUNT(*) FROM anggota),
        (SELECT COUNT(*) FROM peminjaman WHERE status='dipinjam'),
        (SELECT SUM(stok) FROM buku)
    """.trimIndent()

        val cursor = db.rawQuery(query, null)
        cursor.moveToFirst()

        val buku = cursor.getInt(0)
        val anggota = cursor.getInt(1)
        val pinjam = cursor.getInt(2)
        val stok = cursor.getInt(3)

        return "Buku: $buku | Anggota: $anggota | Dipinjam: $pinjam | Stok: $stok"
    }

    fun kembali(peminjamanId: Int, bukuId: Int) {
        val db = dbHelper.writableDatabase
        db.beginTransaction()

        try {
            // 1. update status
            db.execSQL("""
            UPDATE peminjaman 
            SET status='kembali', tgl_kembali=date('now')
            WHERE id=?
        """, arrayOf(peminjamanId))

            // 2. tambah stok buku
            db.execSQL("""
            UPDATE buku 
            SET stok = stok + 1 
            WHERE id=?
        """, arrayOf(bukuId))

            db.setTransactionSuccessful()
        } finally {
            db.endTransaction()
        }
    }

    fun prosesPeminjaman(bukuId: Int, anggotaId: Int): Boolean {
        val db = dbHelper.writableDatabase
        db.beginTransaction()

        return try {

            // Step 1: insert peminjaman
            val values = ContentValues().apply {
                put("buku_id", bukuId)
                put("anggota_id", anggotaId)
                put("tgl_pinjam", "date('now')")
                put("status", "dipinjam")
            }

            val result = db.insert("peminjaman", null, values)
            if (result == -1L) throw Exception("Gagal insert")

            // Step 2: update stok
            db.execSQL(
                "UPDATE buku SET stok = stok - 1 WHERE id = ? AND stok > 0",
                arrayOf(bukuId)
            )

            db.setTransactionSuccessful()
            true

        } catch (e: Exception) {
            false
        } finally {
            db.endTransaction()
        }
    }
}