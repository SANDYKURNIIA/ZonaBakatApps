package com.example.latihan.ZonaBakatApp

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationManager
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.latihan.R
import com.example.latihan.ZonaBakatApp.BottomNavbar.BottomNavbar
import com.example.latihan.ZonaBakatApp.Session.Login
import com.example.latihan.ZonaBakatApp.Session.Signup
import com.example.latihan.databinding.ActivityMainBinding
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val CAMERA_REQUEST_CODE = 100
    private val LOCATION_PERMISSION_CODE = 101

    private lateinit var photoFile: File
    private lateinit var photoUri: Uri

    private var latitude: Double? = null
    private var longitude: Double? = null
    private lateinit var locationManager: LocationManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        locationManager = getSystemService(LOCATION_SERVICE) as LocationManager

        binding.btnLogin.setOnClickListener {
            startActivity(Intent(this, Login::class.java))
            Toast.makeText(this, "Anda Telah Masuk Ke Login Account", Toast.LENGTH_SHORT).show()
        }

        binding.btnSignup.setOnClickListener {
            startActivity(Intent(this, Signup::class.java))
            Toast.makeText(this, "Anda Telah Masuk Ke Halaman Daftar", Toast.LENGTH_SHORT).show()
        }

        binding.LogWithCamera.setOnClickListener {
            if (!checkPermissions()) {
                requestPermissions()
            } else {
                getLastLocationAndOpenCamera()
            }
        }
    }

    private fun checkPermissions(): Boolean {
        val cameraPermission = ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
        val locationPermission = ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
        return cameraPermission == PackageManager.PERMISSION_GRANTED &&
                locationPermission == PackageManager.PERMISSION_GRANTED
    }

    private fun requestPermissions() {
        ActivityCompat.requestPermissions(
            this,
            arrayOf(Manifest.permission.CAMERA, Manifest.permission.ACCESS_FINE_LOCATION),
            CAMERA_REQUEST_CODE
        )
    }

    private fun getLastLocationAndOpenCamera() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            val location: Location? = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER)
            location?.let {
                latitude = it.latitude
                longitude = it.longitude
            } ?: run {
                latitude = null
                longitude = null
                Toast.makeText(this, "Lokasi tidak tersedia", Toast.LENGTH_SHORT).show()
            }
        }
        openCamera()
    }

    private fun openCamera() {
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        photoFile = createImageFile()
        photoUri = FileProvider.getUriForFile(this, "${packageName}.provider", photoFile)
        intent.putExtra(MediaStore.EXTRA_OUTPUT, photoUri)
        startActivityForResult(intent, CAMERA_REQUEST_CODE)
    }

    private fun createImageFile(): File {
        val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES)
        return File.createTempFile("JPEG_${timestamp}_", ".jpg", storageDir!!)
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        if (requestCode == CAMERA_REQUEST_CODE) {
            if (grantResults.isNotEmpty() && grantResults.all { it == PackageManager.PERMISSION_GRANTED }) {
                getLastLocationAndOpenCamera()
            } else {
                Toast.makeText(this, "Izin Kamera dan Lokasi Diperlukan", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == CAMERA_REQUEST_CODE && resultCode == Activity.RESULT_OK) {
            val intent = Intent(this, BottomNavbar::class.java)
            intent.putExtra("image_uri", photoUri.toString())
            intent.putExtra("latitude", latitude ?: 0.0)
            intent.putExtra("longitude", longitude ?: 0.0)
            startActivity(intent)
            finish()
        }
    }

}
