package com.sofia.mahasiswaconsumer.model

data class Mahasiswa(
    val id: Int,
    val nama: String,
    val nim: String,
    val prodi: String,
    val semester: Int,
    val ipk: Double
)