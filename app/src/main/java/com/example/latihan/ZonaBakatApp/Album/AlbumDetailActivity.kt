package com.example.latihan.ZonaBakatApp.Album

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.latihan.R
import com.example.latihan.ZonaBakatApp.Album.model.AlbumItem
import com.example.latihan.databinding.ActivityAlbumDetailBinding

class AlbumDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAlbumDetailBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAlbumDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val album = intent.getParcelableExtra<AlbumItem>("ALBUM_DATA")

        if (album == null) {
            Toast.makeText(this, "Data album tidak ditemukan", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

    }
}