package com.itpln.ecowaste.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {

    // Menambahkan pengguna baru
    @Insert
    suspend fun insertUser(user: User)

    // Mengambil semua pengguna
    @Query("SELECT * FROM users")
    fun getAllUsers(): Flow<List<User>>

    // Mengambil pengguna berdasarkan ID
    @Query("SELECT * FROM users WHERE id = :userId")
    suspend fun getUserById(userId: Int): User?

    // Mengambil pengguna berdasarkan email
    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getUserByEmail(email: String): User?

    // Menghitung jumlah pengguna
    @Query("SELECT COUNT(*) FROM users")
    fun getJumlahUser(): Flow<Int>

    // Menghapus pengguna berdasarkan ID
    @Query("DELETE FROM users WHERE id = :userId")
    suspend fun deleteUser(userId: Int)
}