package com.example.latihan.ZonaBakatApp.Profile

import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.latihan.R
import com.example.latihan.ZonaBakatApp.Message.MessageActivity
import com.example.latihan.ZonaBakatApp.Session.AppDatabase
import com.example.latihan.ZonaBakatApp.Session.User
import com.example.latihan.ZonaBakatApp.Session.UserDao
import com.example.latihan.ZonaBakatApp.Settings.SettingsActivity
import com.example.latihan.databinding.FragmentProfileBinding
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import kotlinx.coroutines.launch

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private lateinit var userDao: UserDao // Perubahan di sini
    private lateinit var currentUser: User

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)

        // Inisialisasi database dengan benar
        val db = AppDatabase.getDatabase(requireContext())
        userDao = db.userDao() // Perubahan di sini

        setupToolbar()
        loadUserData()
        setupButtonListeners()

        return binding.root
    }

    private fun setupToolbar() {
        binding.toolbarProfile.apply {
            title = "Profile"
            inflateMenu(R.menu.menu_statistik)
            setNavigationOnClickListener {
                requireActivity().onBackPressedDispatcher.onBackPressed()
            }

            setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.action_settings -> {
                        startActivity(Intent(requireContext(), SettingsActivity::class.java))
                        true
                    }
                    R.id.action_cs -> {
                        startActivity(Intent(requireContext(), MessageActivity::class.java))
                        true
                    }
                    else -> false
                }
            }
        }
    }

    private fun loadUserData() {
        lifecycleScope.launch {
            try {
                currentUser = userDao.getAll().firstOrNull() ?: run {
                    Toast.makeText(requireContext(), "User tidak ditemukan", Toast.LENGTH_SHORT).show()
                    return@launch
                }

                binding.tvFullName.text = currentUser.name

                // Clear existing chips first
                binding.chipGroupInterests.removeAllViews()
                binding.chipGroupHobbies.removeAllViews()

                // Add interests chips
                currentUser.interests.split(",")
                    .filter { it.isNotBlank() }
                    .forEach { interest ->
                        addChip(interest.trim(), binding.chipGroupInterests)
                    }

                // Add hobbies chips
                currentUser.hobbies.split(",")
                    .filter { it.isNotBlank() }
                    .forEach { hobby ->
                        addChip(hobby.trim(), binding.chipGroupHobbies)
                    }

            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun addChip(text: String, chipGroup: ChipGroup) {
        val chip = Chip(requireContext()).apply {
            this.text = text
            isCloseIconVisible = false
            setChipBackgroundColorResource(R.color.chip_background_color)
            setTextColor(ContextCompat.getColor(requireContext(), R.color.black))

            // Tambahkan style jika perlu
            chipStrokeWidth = 1f
            chipStrokeColor = ColorStateList.valueOf(
                ContextCompat.getColor(requireContext(), R.color.grey))
        }
        chipGroup.addView(chip)
    }

    private fun setupButtonListeners() {
        binding.btnEditProfile.setOnClickListener {
            val intent = Intent(requireContext(), EditprofileActivity::class.java).apply {
                putExtra("USER_ID", currentUser.id)
            }
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        // Refresh data ketika kembali dari edit profile
        loadUserData()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}