package com.sofia.libraryapp.model

data class Buku(
    val id: Int,
    val judul: String,
    val pengarang: String,
    val isbn: String,
    val tahun: Int,
    val stok: Int
)