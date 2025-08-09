package com.example.latihan.ZonaBakatApp.Session

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.latihan.R
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import androidx.lifecycle.lifecycleScope

import com.example.latihan.ZonaBakatApp.BottomNavbar.BottomNavbar
import com.example.latihan.databinding.ActivityLoginBinding
import kotlinx.coroutines.launch

class Login : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding=ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.Password.text.toString().trim()

            if (email.isNotEmpty() && password.isNotEmpty()) {
                lifecycleScope.launch {
                    val db = AppDatabase.getDatabase(this@Login)
                    val user = db.userDao().login(email, password)

                    if (user != null) {
                        val intent = Intent(this@Login, BottomNavbar::class.java).apply {
                            putExtra("USERNAME", user.name)
                            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                        }
                        startActivity(intent)
                        finish()
                    } else {
                        Toast.makeText(this@Login, "Email atau Password salah", Toast.LENGTH_SHORT).show()
                    }
                }
            } else {
                Toast.makeText(this, "Harap isi semua field", Toast.LENGTH_SHORT).show()
            }
        }
        var isPasswordVisible = false

        binding.showPassword.setOnClickListener {
            if (isPasswordVisible) {
                // Sembunyikan password
                binding.Password.transformationMethod = PasswordTransformationMethod.getInstance()
                binding.showPassword.setImageResource(R.drawable.visibility_off)
            } else {
                // Tampilkan password
                binding.Password.transformationMethod = HideReturnsTransformationMethod.getInstance()
                binding.showPassword.setImageResource(R.drawable.visibility_on)
            }
            binding.Password.setSelection(binding.Password.text.length) // jaga posisi kursor
            isPasswordVisible = !isPasswordVisible
        }

        binding.daftar.setOnClickListener {
            val intent = Intent(this, Signup::class.java)
            Toast.makeText(this, "Anda Telah Masuk Ke SignUp Account", Toast.LENGTH_SHORT).show()
            startActivity(intent)
        }
        }
    }