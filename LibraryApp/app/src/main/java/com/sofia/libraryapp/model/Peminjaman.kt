package com.sofia.libraryapp.model

data class Peminjaman(
    val id: Int,
    val bukuId: Int,
    val anggotaId: Int,
    val status: String
)