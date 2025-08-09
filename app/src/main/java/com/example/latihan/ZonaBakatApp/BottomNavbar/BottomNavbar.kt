package com.example.latihan.ZonaBakatApp.BottomNavbar

import StatistikFragment
import android.net.Uri
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.latihan.R
import com.example.latihan.ZonaBakatApp.Album.AlbumFragment
import com.example.latihan.ZonaBakatApp.Home.HomeFragment
import com.example.latihan.ZonaBakatApp.ManageAccount.ManageFragment
import com.example.latihan.ZonaBakatApp.Profile.ProfileFragment
import com.example.latihan.ZonaBakatApp.Quiz.QuizFragment
import com.example.latihan.ZonaBakatApp.Sensor.FragmentSensor

import com.example.latihan.databinding.ActivityBottomnavbarBinding

class BottomNavbar : AppCompatActivity() {
    private lateinit var binding: ActivityBottomnavbarBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBottomnavbarBinding.inflate(layoutInflater)
        setContentView(binding.root)

        enableEdgeToEdge()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0)
            insets
        }

        // Tangkap data dari intent
        val imageUriString = intent.getStringExtra("image_uri")
        val latitude = intent.getDoubleExtra("latitude", 0.0)
        val longitude = intent.getDoubleExtra("longitude", 0.0)

        // Saat pertama kali load, kirim data ke HomeFragment
        val homeFragment = HomeFragment()
        if (imageUriString != null) {
            val bundle = Bundle()
            bundle.putString("image_uri", imageUriString)
            bundle.putDouble("latitude", latitude)
            bundle.putDouble("longitude", longitude)
            homeFragment.arguments = bundle
        }
        replaceFragment(homeFragment)

        // Bottom Navigation listener
        binding.bottomNavView.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.home -> {
                    replaceFragment(HomeFragment())  // Bisa diubah agar bisa bawa bundle kalau mau
                    true
                }
                R.id.Statistik -> {
                    replaceFragment(StatistikFragment())
                    true
                }
                R.id.Account -> {
                    replaceFragment(ProfileFragment())
                    true
                }
//                R.id.Album -> {
//                    replaceFragment(AlbumFragment())
//                    true
//                }
                R.id.ManageAccount -> {
                    replaceFragment(ManageFragment())
                    true
                }
                R.id.Quiz -> {
                    replaceFragment(QuizFragment())
                   true
                }

                else -> false
            }
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(binding.fragmentContainer.id, fragment)
            .commit()
    }
}
