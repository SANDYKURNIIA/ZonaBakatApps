package com.example.latihan.ZonaBakatApp.ManageAccount

import android.app.AlertDialog
import android.os.Bundle
import android.text.InputType
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.latihan.ZonaBakatApp.Session.AppDatabase
import com.example.latihan.ZonaBakatApp.Session.User
import com.example.latihan.ZonaBakatApp.Session.UserAdapter
import com.example.latihan.databinding.DialogEditUserBinding
import com.example.latihan.databinding.FragmentManageAccountBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import com.google.android.material.snackbar.Snackbar

class ManageFragment : Fragment(), UserAdapter.OnUserActionListener {

    private var _binding: FragmentManageAccountBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: UserAdapter
    private lateinit var db: AppDatabase
    private var userList: List<User> = emptyList()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentManageAccountBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        (requireActivity() as AppCompatActivity).setSupportActionBar(binding.toolbar)
        (requireActivity() as AppCompatActivity).supportActionBar?.title = "Manage Account"
        db = AppDatabase.getDatabase(requireContext())
        setupRecyclerView()
        loadUserData()
    }

    private fun setupRecyclerView() {
        adapter = UserAdapter(userList, this)
        binding.recyclerViewUser.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewUser.adapter = adapter
    }

    private fun loadUserData() {
        lifecycleScope.launch {
            val users = withContext(Dispatchers.IO) {
                db.userDao().getAll()
            }
            userList = users
            adapter = UserAdapter(userList, this@ManageFragment)
            binding.recyclerViewUser.adapter = adapter
        }
    }

    override fun onDelete(user: User) {
        AlertDialog.Builder(requireContext())
            .setTitle("Konfirmasi Hapus")
            .setMessage("Apakah Anda yakin ingin menghapus akun '${user.name}'?")
            .setPositiveButton("Hapus") { _, _ ->
                lifecycleScope.launch {
                    withContext(Dispatchers.IO) {
                        db.userDao().delete(user)
                    }
                    loadUserData()
                    Snackbar.make(binding.root, "User '${user.name}' telah dihapus", Snackbar.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }
    override fun onEdit(user: User) {
        val dialogBinding = DialogEditUserBinding.inflate(LayoutInflater.from(requireContext()))

        dialogBinding.editName.setText(user.name)
        dialogBinding.editEmail.setText(user.email)
        dialogBinding.editPassword.setText(user.password)

        var isPasswordVisible = false
        dialogBinding.btnTogglePassword.setOnClickListener {
            isPasswordVisible = !isPasswordVisible
            dialogBinding.editPassword.inputType = if (isPasswordVisible)
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            else
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD

            dialogBinding.editPassword.setSelection(dialogBinding.editPassword.text?.length ?: 0)
        }

        AlertDialog.Builder(requireContext())
            .setTitle("Edit User")
            .setView(dialogBinding.root)
            .setPositiveButton("Simpan") { _, _ ->
                val newName = dialogBinding.editName.text.toString().trim()
                val newEmail = dialogBinding.editEmail.text.toString().trim()
                val newPassword = dialogBinding.editPassword.text.toString().trim()

                if (newName.isEmpty() || newEmail.isEmpty() || newPassword.isEmpty()) {
                    Snackbar.make(binding.root, "Semua kolom harus diisi", Snackbar.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                val updatedUser = user.copy(
                    name = newName,
                    email = newEmail,
                    password = newPassword
                )

                lifecycleScope.launch {
                    withContext(Dispatchers.IO) {
                        db.userDao().update(updatedUser)
                    }
                    loadUserData()
                    Snackbar.make(binding.root, "User berhasil diperbarui", Snackbar.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
