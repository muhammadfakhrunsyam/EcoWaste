package com.itpln.ecowaste

import android.os.Bundle
import android.content.Intent
import android.widget.TextView
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.itpln.ecowaste.data.EcoDatabase
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var database: EcoDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        database = EcoDatabase.getDatabase(this)

        val tvTotalBerat =
            findViewById<TextView>(R.id.tvTotalBerat)

        val tvTotalPoin =
            findViewById<TextView>(R.id.tvTotalPoin)

        val tvJumlahSetoran =
            findViewById<TextView>(R.id.tvJumlahSetoran)

        val btnTambahSetoran =
            findViewById<Button>(R.id.btnTambahSetoran)

        // Mengambil ID pengguna dari halaman sebelumnya
        val userId = intent.getIntExtra("USER_ID", -1)

        // Membuka halaman Tambah Setoran
        btnTambahSetoran.setOnClickListener {

            if (userId <= 0) {
                Toast.makeText(
                    this,
                    "ID pengguna belum tersedia. Silakan hubungkan login terlebih dahulu.",
                    Toast.LENGTH_LONG
                ).show()
            } else {
                val intent = Intent(
                    this,
                    TambahSetoranActivity::class.java
                )

                intent.putExtra("USER_ID", userId)
                startActivity(intent)
            }
        }

        // Mengambil statistik dari database
        lifecycleScope.launch {

            combine(
                database.sampahDao().getTotalBerat(),
                database.sampahDao().getTotalPoin(),
                database.sampahDao().getJumlahSetoran()
            ) { berat, poin, jumlah ->

                Triple(berat, poin, jumlah)

            }.collect { hasil ->

                tvTotalBerat.text =
                    String.format("%.1f kg", hasil.first)

                tvTotalPoin.text =
                    hasil.second.toString()

                tvJumlahSetoran.text =
                    "${hasil.third} kali"
            }
        }
    }
}