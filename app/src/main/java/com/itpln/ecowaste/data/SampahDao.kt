package com.itpln.ecowaste.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SampahDao {

    // Menambahkan data setoran sampah
    @Insert
    suspend fun insertSampah(sampah: Sampah)

    // Mengambil semua data sampah
    @Query("SELECT * FROM sampah")
    fun getAllSampah(): Flow<List<Sampah>>

    // Menghitung total berat sampah
    @Query("SELECT COALESCE(SUM(berat), 0.0) FROM sampah")
    fun getTotalBerat(): Flow<Double>

    // Menghitung total poin
    @Query("SELECT COALESCE(SUM(poin), 0) FROM sampah")
    fun getTotalPoin(): Flow<Int>

    // Menghitung jumlah setoran
    @Query("SELECT COUNT(*) FROM sampah")
    fun getJumlahSetoran(): Flow<Int>

    // Mengambil data sampah berdasarkan user
    @Query("SELECT * FROM sampah WHERE userId = :userId")
    fun getSampahByUser(userId: Int): Flow<List<Sampah>>

    // Menghitung total berat berdasarkan user
    @Query("SELECT COALESCE(SUM(berat), 0.0) FROM sampah WHERE userId = :userId")
    fun getTotalBeratByUser(userId: Int): Flow<Double>

    // Menghitung total poin berdasarkan user
    @Query("SELECT COALESCE(SUM(poin), 0) FROM sampah WHERE userId = :userId")
    fun getTotalPoinByUser(userId: Int): Flow<Int>

    // Menghitung jumlah setoran berdasarkan user
    @Query("SELECT COUNT(*) FROM sampah WHERE userId = :userId")
    fun getJumlahSetoranByUser(userId: Int): Flow<Int>
}