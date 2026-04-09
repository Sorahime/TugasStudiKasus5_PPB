package com.sofia.mahasiswaprovider.provider

import android.content.*
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.net.Uri
import com.sofia.mahasiswaprovider.database.DatabaseHelper

class MahasiswaProvider : ContentProvider() {
    companion object {
        const val AUTHORITY = "com.sofia.mahasiswaprovider"
        val URI = Uri.parse("content://$AUTHORITY/mahasiswa")

        const val MAHASISWA = 1
        const val MAHASISWA_ID = 2

        val uriMatcher = UriMatcher(UriMatcher.NO_MATCH).apply {
            addURI(AUTHORITY, "mahasiswa", MAHASISWA)
            addURI(AUTHORITY, "mahasiswa/#", MAHASISWA_ID)
        }
    }

    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(): Boolean {
        dbHelper = DatabaseHelper(context!!)
        insertDummy()
        return true
    }

    override fun query(
        uri: Uri,
        projection: Array<String>?,
        selection: String?,
        selectionArgs: Array<String>?,
        sortOrder: String?
    ): Cursor {

        val db = dbHelper.readableDatabase

        return when (uriMatcher.match(uri)) {
            MAHASISWA -> db.query("mahasiswa", null, selection, selectionArgs, null, null, null)

            MAHASISWA_ID -> {
                val id = uri.lastPathSegment
                db.query("mahasiswa", null, "id=?", arrayOf(id), null, null, null)
            }

            else -> throw IllegalArgumentException("Unknown URI")
        }
    }

    override fun insert(uri: Uri, values: ContentValues?): Uri? {
        val db = dbHelper.writableDatabase
        val id = db.insert("mahasiswa", null, values)

        context?.contentResolver?.notifyChange(uri, null)

        return Uri.withAppendedPath(URI, id.toString())
    }

    override fun delete(uri: Uri, selection: String?, selectionArgs: Array<String>?): Int {
        val db = dbHelper.writableDatabase

        val count = when (uriMatcher.match(uri)) {
            MAHASISWA_ID -> {
                val id = uri.lastPathSegment
                db.delete("mahasiswa", "id=?", arrayOf(id))
            }
            else -> 0
        }

        context?.contentResolver?.notifyChange(uri, null)

        return count
    }

    override fun update(
        uri: Uri,
        values: ContentValues?,
        selection: String?,
        selectionArgs: Array<String>?
    ): Int {
        val db = dbHelper.writableDatabase

        val count = db.update("mahasiswa", values, selection, selectionArgs)

        context?.contentResolver?.notifyChange(uri, null)

        return count
    }

    override fun getType(uri: Uri): String? = null

    private fun insertDummy() {
        val db = dbHelper.writableDatabase

        val cursor = db.rawQuery("SELECT COUNT(*) FROM mahasiswa", null)
        cursor.moveToFirst()
        val count = cursor.getInt(0)
        cursor.close()

        if (count > 0) return

        val data = listOf(
            arrayOf("Sora", "22001", "Informatika", 3, 3.5),
            arrayOf("Aiko", "22002", "Sistem Informasi", 2, 3.7),
            arrayOf("Ren", "22003", "Informatika", 4, 3.2),
            arrayOf("Mika", "22004", "Sistem Informasi", 1, 3.8)
        )

        data.forEach {
            val values = ContentValues().apply {
                put("nama", it[0] as String)
                put("nim", it[1] as String)
                put("prodi", it[2] as String)
                put("semester", it[3] as Int)
                put("ipk", it[4] as Double)
            }
            db.insert("mahasiswa", null, values)
        }
    }
}