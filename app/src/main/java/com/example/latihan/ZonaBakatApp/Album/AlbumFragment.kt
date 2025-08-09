package com.example.latihan.ZonaBakatApp.Album

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager

import com.example.latihan.ZonaBakatApp.Album.api.RetrofitClient
import com.example.latihan.databinding.FragmentAlbumBinding
import kotlinx.coroutines.launch

class AlbumFragment : Fragment() {

    private var _binding: FragmentAlbumBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: AlbumAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAlbumBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = AlbumAdapter { album ->
            val intent = Intent(requireContext(), AlbumDetailActivity::class.java)
            intent.putExtra("ALBUM_DATA", album)
            startActivity(intent)
        }

        binding.recyclerView.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.recyclerView.adapter = adapter

        // Ambil data dari API
// Ambil data dari API
        lifecycleScope.launch {
            try {
                val data = RetrofitClient.instance.getAlbums().take(50).map { item ->
                    // Ganti thumbnailUrl yang menggunakan domain via.placeholder.com (yang error) dengan domain yang valid
                    val fixedThumbnailUrl = item.thumbnailUrl.replace("https://via.placeholder.com", "https://picsum.photos")
                    item.copy(thumbnailUrl = fixedThumbnailUrl)
                }
                adapter.submitList(data)
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Gagal memuat data: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}