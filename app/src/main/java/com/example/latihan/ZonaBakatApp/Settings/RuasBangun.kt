package com.example.latihan.ZonaBakatApp.Settings

import android.os.Bundle
import android.util.Log
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.latihan.R
import com.example.latihan.databinding.ActivityRuasbangunBinding
import kotlin.math.PI

class RuasBangun : AppCompatActivity() {
    private lateinit var binding:ActivityRuasbangunBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding=ActivityRuasbangunBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.btnHitungLuasSegitiga.setOnClickListener{
            val alas = binding.InputAlas.text.toString().toDoubleOrNull()
            val tinggi = binding.InputTinggi.text.toString().toDoubleOrNull()

            Log.i("Klik btnHitungSegitiga", "Tombol berhasil ditekan.")

            if (alas != null && tinggi != null) {
                val luasSegitiga = 0.5 * alas * tinggi
                binding.textHasil1.text = "Luas Segitiga: $luasSegitiga"
                Log.i("Hasil Segitiga", "Alas = $alas, Tinggi = $tinggi, Luas = $luasSegitiga")
            } else {
                binding.textHasil1.text = "Masukkan angka yang valid!"
                Log.e("Error", "Masukkan angka yang valid untuk segitiga!")
            }

            Toast.makeText(this, "Perhitungan luas segitiga selesai", Toast.LENGTH_SHORT).show()
        }
        binding.butnHitungLuasLingkaran.setOnClickListener {
            val jari = binding.InputJari.text.toString().toDoubleOrNull()

            Log.i("Klik btnHitungLingkaran", "Tombol berhasil ditekan.")

            if (jari != null) {
                val luasLingkaran = PI * jari * jari
                binding.textHasil2.text = "Luas Lingkaran: ${String.format("%.2f", luasLingkaran)}"
                Log.i("Hasil Lingkaran", "Jari-jari = $jari, Luas = ${String.format("%.2f", luasLingkaran)}")
            } else {
                binding.textHasil2.text = "Masukkan angka yang valid!"
                Log.e("Error", "Masukkan angka yang valid untuk lingkaran!")
            }

            Toast.makeText(this, "Perhitungan luas lingkaran selesai", Toast.LENGTH_SHORT).show()
        }
        setSupportActionBar(binding.toolbarRuas)
        supportActionBar?.apply {
            title = "Perhitungan Luas"
            setDisplayHomeAsUpEnabled(true) // Tombol back
            setHomeAsUpIndicator(R.drawable.back) // Ganti dengan ikon back Anda
        }
    }
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                onBackPressed() // Menangani tombol back
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

}