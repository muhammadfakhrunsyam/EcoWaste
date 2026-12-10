package com.itpln.ecowaste.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "sampah"
)
data class Sampah(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val userId: Int,

    val jenis: String,

    val berat: Double,

    val poin: Int,

    val tanggal: String,

    val catatan: String
)