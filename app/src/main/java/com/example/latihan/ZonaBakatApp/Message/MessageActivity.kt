package com.example.latihan.ZonaBakatApp.Message

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.latihan.databinding.ActivityMessageBinding

class MessageActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMessageBinding

    private val messageList = listOf(
        MessageModel("Customer Support 1", "Apa yang bisa kami bantu hari ini?", "08:00", "https://avatar.iran.liara.run/public/11"),
        MessageModel("Customer Support 2", "Silakan jelaskan masalah Anda", "08:10", "https://avatar.iran.liara.run/public/12"),
        MessageModel("Customer Support 3", "Kami telah meneruskan keluhan Anda", "08:15", "https://avatar.iran.liara.run/public/13"),
        MessageModel("Customer Support 4", "Apakah masih ada yang ingin ditanyakan?", "08:20", "https://avatar.iran.liara.run/public/14"),
        MessageModel("Customer Support 5", "Terima kasih atas kesabarannya", "08:25", "https://avatar.iran.liara.run/public/15"),
        MessageModel("Customer Support 6", "Kami akan tindak lanjuti segera", "08:30", "https://avatar.iran.liara.run/public/16"),
        MessageModel("Customer Support 7", "Silakan kirimkan bukti transaksi", "08:35", "https://avatar.iran.liara.run/public/17"),
        MessageModel("Customer Support 8", "Data Anda aman bersama kami", "08:40", "https://avatar.iran.liara.run/public/18"),
        MessageModel("Customer Support 9", "Kami mohon maaf atas ketidaknyamanannya", "08:45", "https://avatar.iran.liara.run/public/19"),
        MessageModel("Customer Support 10", "Akun Anda telah di-reset", "08:50", "https://avatar.iran.liara.run/public/20"),
        MessageModel("Customer Support 11", "Silakan login ulang", "08:55", "https://avatar.iran.liara.run/public/21"),
        MessageModel("Customer Support 12", "Periksa email Anda untuk tautan aktivasi", "09:00", "https://avatar.iran.liara.run/public/22"),
        MessageModel("Customer Support 13", "Formulir pengembalian sudah kami kirim", "09:05", "https://avatar.iran.liara.run/public/23"),
        MessageModel("Customer Support 14", "Apakah ada pertanyaan lain?", "09:10", "https://avatar.iran.liara.run/public/24"),
        MessageModel("Customer Support 15", "Tolong tunggu beberapa saat", "09:15", "https://avatar.iran.liara.run/public/25"),
        MessageModel("Customer Support 16", "Sistem sedang diperbarui", "09:20", "https://avatar.iran.liara.run/public/26"),
        MessageModel("Customer Support 17", "Kami akan hubungi Anda kembali", "09:25", "https://avatar.iran.liara.run/public/27"),
        MessageModel("Customer Support 18", "Sudah kami proses", "09:30", "https://avatar.iran.liara.run/public/28"),
        MessageModel("Customer Support 19", "Silakan isi survei kepuasan", "09:35", "https://avatar.iran.liara.run/public/29"),
        MessageModel("Customer Support 20", "Terima kasih telah menghubungi kami", "09:40", "https://avatar.iran.liara.run/public/30")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMessageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            title = "Message"
            setDisplayHomeAsUpEnabled(true) // Menampilkan tombol back
        }

        val adapter = MessageAdapter(this, messageList)
        binding.listMessageItem.adapter = adapter
    }

    override fun onSupportNavigateUp(): Boolean {
        finish() // Menutup activity ketika back ditekan
        return true
    }
}
