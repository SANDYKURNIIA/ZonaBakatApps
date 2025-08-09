package com.example.latihan.ZonaBakatApp.Settings

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.latihan.R
import com.example.latihan.ZonaBakatApp.About.AboutActivity
import com.example.latihan.ZonaBakatApp.MainActivity
import com.example.latihan.ZonaBakatApp.ManageAccount.ManageFragment
import com.example.latihan.ZonaBakatApp.Session.Login
import com.example.latihan.ZonaBakatApp.Web.WebActivity
import com.example.latihan.databinding.ActivitySettingsBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class SettingsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySettingsBinding
    private lateinit var adapter: SettingsExpandableAdapter
    private lateinit var settingsData: HashMap<String, List<String>>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inisialisasi ViewBinding
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Atur padding agar konten tidak tertimpa status bar
        ViewCompat.setOnApplyWindowInsetsListener(binding.settingsLayout) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Setup Toolbar
        setSupportActionBar(binding.settingsToolbar)
        supportActionBar?.apply {
            setDisplayHomeAsUpEnabled(true) // Tombol back muncul
            setHomeAsUpIndicator(R.drawable.back) // Jika ingin mengganti icon
            title = "Settings" // Set judul
        }

        // Isi data expandable list
        settingsData = linkedMapOf(
            "akun" to listOf( "Edit Profil", "Ganti Password"),
            "settings" to listOf("Tema", "Bahasa", "Notifikasi"),
            "calculate" to listOf(),
            "web" to listOf(),
            "about" to listOf(),
            "logout" to listOf(), // logout tidak punya child
        )

        adapter = SettingsExpandableAdapter(this, settingsData.keys.toList(), settingsData)
        binding.expandableListView.setAdapter(adapter)

        // Menangani klik pada grup
        binding.expandableListView.setOnGroupClickListener { _, _, groupPosition, _ ->
            val group = settingsData.keys.toList()[groupPosition]
            if (group == "logout") {
                showLogoutDialog()
                true
            } else if (group == "about") {
                showAboutApp()
                true
            } else if (group == "calculate") {
                showCalculateApp()
                true
            } else if (group == "web") {
                showWebApp()
                true

            } else {
                false
            }
        }

        binding.expandableListView.setOnChildClickListener { _, _, groupPosition, childPosition, _ ->
            val group = settingsData.keys.toList()[groupPosition]
            val child = settingsData[group]?.get(childPosition)

            when (group) {
                "akun" -> when (child) {
                    "Manage Account" -> {
                    }

                    "Edit Profil" -> {
                        // startActivity(Intent(this, EditProfileActivity::class.java))
                    }

                    "Ganti Password" -> {
                        //startActivity(Intent(this, ChangePasswordActivity::class.java))
                    }
                }

                "settings" -> when (child) {
                    "Tema" -> {
                        // tampilkan dialog ubah tema, atau pindah ke activity
                    }

                    "Bahasa" -> {
                        // tampilkan pilihan bahasa
                    }

                    "Notifikasi" -> {
                        // pengaturan notifikasi
                    }
                }
            }
            true
        }
    }

        private fun showWebApp() {
        val intent = Intent(this, WebActivity::class.java)
        startActivity(intent)
    }

    private fun showCalculateApp() {
        val intent = Intent(this, RuasBangun::class.java)
        startActivity(intent)
    }

    private fun showAboutApp() {
        val intent = Intent(this, AboutActivity::class.java)
        startActivity(intent)
    }

    private fun showLogoutDialog() {
        MaterialAlertDialogBuilder(this)
            .setTitle("Konfirmasi Keluar")
            .setMessage("Apakah Anda yakin ingin keluar?")
            .setPositiveButton("Ya") { _, _ ->
                Intent(this, MainActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                }.also { intent ->
                    startActivity(intent)
                    finish()
                }
            }
            .setNegativeButton("Batal") { _, _ ->
                Toast.makeText(this, "Keluar dibatalkan", Toast.LENGTH_SHORT).show()
            }
            .show()
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                onBackPressedDispatcher.onBackPressed() // Menangani back button
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
