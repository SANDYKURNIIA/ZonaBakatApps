package com.example.latihan.ZonaBakatApp.Course

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.latihan.R
import com.example.latihan.databinding.ActivityCourseBinding
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.tabs.TabLayout
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener

class CourseActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCourseBinding
    private lateinit var adapter: VideoAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCourseBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // Ambil data dari Intent
        val courseTitle = intent.getStringExtra("courseTitle") ?: "Internet dan Cara Kerjanya"
        val courseLectures = intent.getIntExtra("courseLectures", 10)
        val courseInitial = intent.getStringExtra("courseInitial") ?: "PYTH"

        // Menampilkan data di UI
        binding.tvCourseTitle.text = courseTitle
        binding.tvCourseInfo.text = "Lectures: $courseLectures | Instructor: $courseInitial"


        setupTabs()

        val youTubePlayerView = binding.youtubePlayerView
        lifecycle.addObserver(youTubePlayerView)

        youTubePlayerView.addYouTubePlayerListener(object : AbstractYouTubePlayerListener() {
            override fun onReady(youTubePlayer: YouTubePlayer) {
                val videoId = "2ZjLfmwCXBA"
                youTubePlayer.loadVideo(videoId, 0f)
            }
        })
        setSupportActionBar(binding.toolbar3)
        supportActionBar?.apply {
            title = null
            setDisplayShowHomeEnabled(true)
        }
        binding.btnEnroll.setOnClickListener {
            val sharedPref = getSharedPreferences("recent_course", MODE_PRIVATE)
            val editor = sharedPref.edit()
            editor.putString("title", "INTERNET Dan Cara Kerjanya")
            editor.putInt("lectures", 44)
            editor.putString("initial", "ID")
            editor.apply()

            // Ubah tampilan tombol
            binding.btnEnroll.text = "Enrolled ✅"
            binding.btnEnroll.isEnabled = false
            binding.btnEnroll.setBackgroundColor(ContextCompat.getColor(this, R.color.abu)) // atau R.color.gray

            Snackbar.make(binding.root, "Kursus berhasil ditambahkan ke Recent", Snackbar.LENGTH_LONG).show()
        }


        // Dummy Data
        val videoList = listOf(
            VideoItem("Introduction", "5 mins"),
            VideoItem("Basic Tools in Python", "10 mins"),
            VideoItem("Creating variable dan fungsi", "8 mins"),
            VideoItem("Membuat fungsi sederhana seperti calculator", "6 mins")
        )

        // Setup RecyclerView
        adapter = VideoAdapter(videoList)
        binding.rvPlaylist.layoutManager = LinearLayoutManager(this)
        binding.rvPlaylist.adapter = adapter

    }

    private fun setupTabs() {
        val tabLayout = binding.tabLayout

        // Tambahkan 2 tab
        tabLayout.addTab(tabLayout.newTab().setText("Playlist (44)"))
        tabLayout.addTab(tabLayout.newTab().setText("Description"))

        // Listener untuk ganti tampilan sesuai tab
        tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                when (tab.position) {
                    0 -> {
                        binding.rvPlaylist.visibility = View.VISIBLE
                        binding.tvDescription.visibility = View.GONE
                    }
                    1 -> {
                        binding.rvPlaylist.visibility = View.GONE
                        binding.tvDescription.visibility = View.VISIBLE
                    }
                }
            }

            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {}
        })
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                onBackPressedDispatcher.onBackPressed()
                true
            }
            R.id.action_search -> {
                Toast.makeText(this, "Search Clicked", Toast.LENGTH_SHORT).show()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}