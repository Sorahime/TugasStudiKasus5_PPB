package com.sofia.dailyjournal.data

import android.content.Context
import android.os.Environment
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class JournalManager(private val context: Context) {

    private fun xorEncryptDecrypt(input: String, key: Char = 'K'): String {
        return input.map { (it.code xor key.code).toChar() }.joinToString("")
    }

    fun saveEntry(title: String, content: String) {
        if (title.isBlank() || content.isBlank()) return
        val cleanTitle = title.trim()
        val cleanContent = content.trim()

        val timestamp = SimpleDateFormat(
            "yyyy-MM-dd_HH-mm-ss",
            Locale.getDefault()
        ).format(Date())

        val formattedDate = SimpleDateFormat(
            "dd MMM yyyy HH:mm:ss",
            Locale.getDefault()
        ).format(Date())

        val filename = "journal_${timestamp}.txt"
        val encryptedContent = xorEncryptDecrypt(cleanContent)
        val fullContent = "$cleanTitle\n$formattedDate\n\n$encryptedContent"

        context.openFileOutput(filename, Context.MODE_PRIVATE).use {
            it.write(fullContent.toByteArray())
        }
    }

    fun getAllEntries(): List<String> {
        return context.fileList()
            .filter { it.startsWith("journal_") }
            .sortedDescending()
    }

    fun readEntry(filename: String): String {
        val text = context.openFileInput(filename)
            .bufferedReader()
            .readText()

        val lines = text.split("\n")
        if (lines.size < 3) return text // fallback

        val title = lines[0]
        val date = lines[1]
        val encryptedContent = lines.drop(3).joinToString("\n")
        val decryptedContent = xorEncryptDecrypt(encryptedContent)

        return "$title\n$date\n\n$decryptedContent"
    }

    fun deleteEntry(filename: String) {
        context.deleteFile(filename)
    }

    fun searchEntries(keyword: String): List<String> {
        val allFiles = getAllEntries()

        return allFiles.filter { filename ->
            val content = readEntry(filename)
            content.contains(keyword, ignoreCase = true)
        }
    }

    fun exportToExternal(filename: String): Boolean {
        return try {
            val content = readEntry(filename)

            val file = File(
                context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS),
                filename
            )

            file.writeText(content)
            true
        } catch (e: Exception) {
            false
        }
    }
}