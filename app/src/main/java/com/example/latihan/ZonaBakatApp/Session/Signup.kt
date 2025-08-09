package com.example.latihan.ZonaBakatApp.Session

import android.content.Intent
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.latihan.R
import com.example.latihan.databinding.ActivitySignupBinding
import kotlinx.coroutines.launch

class Signup : AppCompatActivity() {

    private lateinit var binding: ActivitySignupBinding
    private var isPasswordVisible = false
    private var isConfirmPasswordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSignup.setOnClickListener {
            handleSignup()
        }

        binding.tvLogin.setOnClickListener {
            startActivity(Intent(this, Login::class.java))
            Toast.makeText(this, "Anda Telah Masuk Ke Login Account", Toast.LENGTH_SHORT).show()
        }
    }


    private fun handleSignup() {
        val name = binding.etNama.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()
        val confirmPassword = binding.etConfirmPassword.text.toString().trim()
        val interests = binding.etInterests.text.toString().trim()
        val hobbies = binding.etHobbies.text.toString().trim()

        if (!validateInput(name, email, password, confirmPassword)) return

        lifecycleScope.launch {
            try {
                val formattedInterests = formatListInput(interests)
                val formattedHobbies = formatListInput(hobbies)

                val newUser = User(
                    name = name,
                    email = email,
                    password = password,
                    interests = formattedInterests,
                    hobbies = formattedHobbies
                )

                val db = AppDatabase.getDatabase(this@Signup)
                db.userDao().insert(newUser)

                runOnUiThread {
                    Toast.makeText(
                        this@Signup,
                        "Akun berhasil dibuat",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                }

                Log.d("SignupSuccess", "User created: $newUser")
            } catch (e: Exception) {
                runOnUiThread {
                    Toast.makeText(
                        this@Signup,
                        "Gagal membuat akun: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
                Log.e("SignupError", "Error creating user", e)
            }
        }
    }

    private fun validateInput(
        name: String,
        email: String,
        password: String,
        confirmPassword: String
    ): Boolean {
        return when {
            name.isEmpty() -> {
                binding.etNama.error = "Nama tidak boleh kosong"
                false
            }
            email.isEmpty() -> {
                binding.etEmail.error = "Email tidak boleh kosong"
                false
            }
            !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                binding.etEmail.error = "Email tidak valid"
                false
            }
            password.isEmpty() -> {
                binding.etPassword.error = "Password tidak boleh kosong"
                false
            }
            password.length < 6 -> {
                binding.etPassword.error = "Password minimal 6 karakter"
                false
            }
            confirmPassword.isEmpty() -> {
                binding.etConfirmPassword.error = "Konfirmasi password tidak boleh kosong"
                false
            }
            password != confirmPassword -> {
                binding.etConfirmPassword.error = "Password tidak cocok"
                false
            }
            else -> true
        }
    }

    private fun formatListInput(input: String): String {
        return input.split(",")
            .map { it.trim() }
            .filter { it.isNotBlank() }
            .joinToString(",")
    }

    private fun togglePasswordVisibility(
        isVisible: Boolean,
        editText: android.widget.EditText,
        toggleIcon: ImageView
    ) {
        if (isVisible) {
            editText.transformationMethod = HideReturnsTransformationMethod.getInstance()
            toggleIcon.setImageResource(R.drawable.visibility_on)
        } else {
            editText.transformationMethod = PasswordTransformationMethod.getInstance()
            toggleIcon.setImageResource(R.drawable.visibility_off)
        }
        editText.setSelection(editText.text.length)
    }
}
