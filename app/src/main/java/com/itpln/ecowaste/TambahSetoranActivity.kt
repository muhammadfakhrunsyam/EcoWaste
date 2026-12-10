package com.itpln.ecowaste

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.itpln.ecowaste.data.EcoDatabase
import com.itpln.ecowaste.data.Sampah
import kotlinx.coroutines.launch

class TambahSetoranActivity : AppCompatActivity() {

    private lateinit var database: EcoDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tambah_setoran)

        database = EcoDatabase.getDatabase(this)

        val etJenis = findViewById<EditText>(R.id.etJenisSampah)
        val etBerat = findViewById<EditText>(R.id.etBerat)
        val etPoin = findViewById<EditText>(R.id.etPoin)
        val etTanggal = findViewById<EditText>(R.id.etTanggal)
        val etCatatan = findViewById<EditText>(R.id.etCatatan)
        val btnSimpan = findViewById<Button>(R.id.btnSimpanSetoran)

        val userId = intent.getIntExtra("USER_ID", -1)

        btnSimpan.setOnClickListener {

            val jenis = etJenis.text.toString().trim()
            val beratText = etBerat.text.toString().trim()
            val poinText = etPoin.text.toString().trim()
            val tanggal = etTanggal.text.toString().trim()
            val catatan = etCatatan.text.toString().trim()

            if (userId <= 0) {
                Toast.makeText(this, "ID pengguna tidak ditemukan",
                    Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (jenis.isEmpty() || beratText.isEmpty() ||
                poinText.isEmpty() || tanggal.isEmpty()) {
                Toast.makeText(this, "Lengkapi semua data",
                    Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val berat = beratText.replace(",", ".").toDoubleOrNull()
            val poin = poinText.toIntOrNull()

            if (berat == null || berat <= 0 || poin == null || poin < 0) {
                Toast.makeText(this, "Berat atau poin tidak valid",
                    Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val sampah = Sampah(
                userId = userId,
                jenis = jenis,
                berat = berat,
                poin = poin,
                tanggal = tanggal,
                catatan = catatan
            )

            lifecycleScope.launch {
                try {
                    database.sampahDao().insertSampah(sampah)

                    Toast.makeText(
                        this@TambahSetoranActivity,
                        "Setoran berhasil disimpan!",
                        Toast.LENGTH_SHORT
                    ).show()

                    finish()

                } catch (e: Exception) {
                    Toast.makeText(
                        this@TambahSetoranActivity,
                        "Gagal menyimpan: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }
}