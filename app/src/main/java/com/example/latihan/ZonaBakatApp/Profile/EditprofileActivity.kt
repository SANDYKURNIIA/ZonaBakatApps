package com.example.latihan.ZonaBakatApp.Profile

import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.latihan.ZonaBakatApp.Session.User
import com.example.latihan.ZonaBakatApp.Session.UserDao
import com.example.latihan.ZonaBakatApp.Session.AppDatabase
import com.example.latihan.R
import com.example.latihan.databinding.ActivityCourseBinding
import com.example.latihan.databinding.ActivityEditprofileBinding
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch

class EditprofileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditprofileBinding
    private lateinit var userDao: UserDao
    private lateinit var currentUser: User
    private val interestsList = mutableListOf<String>()
    private val hobbiesList = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditprofileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        initDatabase()
        loadUserData()
        setupListeners()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            setDisplayHomeAsUpEnabled(true)
            setHomeAsUpIndicator(R.drawable.back)
            title = "Edit Profile"
        }
    }


    private fun initDatabase() {
        val db = AppDatabase.getDatabase(this)
        userDao = db.userDao()
    }

    private fun loadUserData() {
        lifecycleScope.launch {
            currentUser = userDao.getAll().first().also { user ->
                binding.etName.setText(user.name)

                // Load interests
                user.interests.split(",")
                    .filter { it.isNotBlank() }
                    .forEach { interest ->
                        addChip(interest.trim(), binding.chipGroupInterests, true)
                        interestsList.add(interest.trim())
                    }

                // Load hobbies
                user.hobbies.split(",")
                    .filter { it.isNotBlank() }
                    .forEach { hobby ->
                        addChip(hobby.trim(), binding.chipGroupHobbies, false)
                        hobbiesList.add(hobby.trim())
                    }
            }
        }
    }


    private fun setupListeners() {
        // Input untuk minat/keahlian
        binding.etAddInterest.setOnEditorActionListener { _, _, _ ->
            addInterestOrHobby(
                binding.etAddInterest,
                interestsList,
                binding.chipGroupInterests,
                true
            )
            true
        }

        // Input untuk hobi
        binding.etAddHobby.setOnEditorActionListener { _, _, _ ->
            addInterestOrHobby(
                binding.etAddHobby,
                hobbiesList,
                binding.chipGroupHobbies,
                false
            )
            true
        }

        // Tombol simpan
        binding.btnSave.setOnClickListener {
            if (validateInput()) {
                saveProfile()
            }
        }
    }

    private fun addInterestOrHobby(
        editText: TextInputEditText,
        list: MutableList<String>,
        chipGroup: ChipGroup,
        isInterest: Boolean
    ) {
        val text = editText.text.toString().trim()
        when {
            text.isBlank() -> {
                editText.error = "Tidak boleh kosong"
            }

            list.contains(text) -> {
                editText.error = "Sudah ada dalam daftar"
            }

            else -> {
                addChip(text, chipGroup, isInterest)
                list.add(text)
                editText.text?.clear()
                editText.error = null
            }
        }
    }

    private fun addChip(
        text: String,
        chipGroup: ChipGroup,
        isInterest: Boolean
    ) {
        Chip(this).apply {
            this.text = text
            isCloseIconVisible = true
            setChipBackgroundColorResource(
                if (isInterest) R.color.interest_chip else R.color.hobby_chip
            )
            setOnCloseIconClickListener {
                chipGroup.removeView(this)
                if (isInterest) {
                    interestsList.remove(text)
                } else {
                    hobbiesList.remove(text)
                }
            }
            chipGroup.addView(this)
        }
    }

    private fun validateInput(): Boolean {
        return when {
            binding.etName.text.isNullOrBlank() -> {
                binding.etName.error = "Nama tidak boleh kosong"
                false
            }

            else -> true
        }
    }

    private fun saveProfile() {
        lifecycleScope.launch {
            try {
                userDao.updateProfile(
                    userId = currentUser.id,
                    name = binding.etName.text.toString(),
                    interests = interestsList.joinToString(","),
                    hobbies = hobbiesList.joinToString(",")
                )

                setResult(RESULT_OK)
                finish()
                Snackbar.make(
                    binding.root,
                    "Profil berhasil diperbarui",
                    Snackbar.LENGTH_SHORT
                ).show()
            } catch (e: Exception) {
                Snackbar.make(
                    binding.root,
                    "Gagal menyimpan: ${e.message}",
                    Snackbar.LENGTH_LONG
                ).show()
            }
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