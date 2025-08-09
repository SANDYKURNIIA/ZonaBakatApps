package com.example.latihan.ZonaBakatApp.Home

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.example.latihan.R
import com.example.latihan.ZonaBakatApp.Course.Database.AppDatabase
import com.example.latihan.ZonaBakatApp.Course.CourseActivity
import com.example.latihan.ZonaBakatApp.Cuaca.api.WeatherApiClient
import com.example.latihan.databinding.FragmentHomeBinding
import kotlinx.coroutines.launch
import java.time.LocalDate

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: PopularClassesAdapter
    private lateinit var recentAdapter: RecentClassesAdapter
    private val apiKey = "ee72ec44a5a04a24250caf60bf19344e"
    private var username: String? = null

    private val allClasses = listOf(
        data_class("Design", "UI/UX Design", "UI/UX Class", "150k menyukai", R.drawable.ui),
        data_class("Software", "Python Bootcamp", "Python for Everyone", "200k menyukai", R.drawable.python_machine_learning_solutions),
        data_class("Networking", "Networking Essentials", "Learn Networking", "10k menyukai", R.drawable.networking),
        data_class("Marketing", "Digital Marketing", "Marketing 101", "20k menyukai", R.drawable.marketing),
        data_class("Hacking", "Ethical Hacking", "Become a PenTester", "30k menyukai", R.drawable.hacking),
        data_class("Development", "Web Development", "Learn Web Dev", "50k menyukai", R.drawable.web),
        data_class("Fitness", "Fitness Essentials", "Get Fit", "100k menyukai", R.drawable.fitness)
    )

    private var filteredClasses: List<data_class> = allClasses

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
//
//        arguments?.let {
//            val imageUriString = it.getString("image_uri")
//            val latitude = it.getDouble("latitude")
//            val longitude = it.getDouble("longitude")
//
//            if (!imageUriString.isNullOrEmpty()) {
//                val imageUri = Uri.parse(imageUriString)
//                Glide.with(this).load(imageUri).into(binding.imagePreview)
//            }
//
//            binding.textLocation.text = "Latitude: $latitude\nLongitude: $longitude"
//        }
        val recentItems = listOf(
            RecentClass("JS", "JavaScript Basics", "Belajar JS dari nol"),
            RecentClass("UI", "UI Design", "Dasar-dasar desain UI"),
            RecentClass("AI", "AI 101", "Pengenalan Artificial Intelligence")
        )

        recentAdapter = RecentClassesAdapter(recentItems)
        binding.recyclerViewRecentClasses.layoutManager =
            LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        binding.recyclerViewRecentClasses.adapter = recentAdapter

        val db = AppDatabase.getDatabase(requireContext())
        val dao = db.progressDao()

        lifecycleScope.launch {
            val today = LocalDate.now().toString() // yyyy-MM-dd
            val completedCount = dao.getCompletedCountForToday(today)

            binding.textCompletedCount.text = "$completedCount Kelas Selesai"
            binding.textProgressNote.text = if (completedCount > 0)
                "Bagus! Terus belajar" else "Ayo mulai kelasmu hari ini"
        }

        adapter = PopularClassesAdapter(filteredClasses) { selectedClass ->
            val intent = Intent(requireContext(), CourseActivity::class.java).apply {
                putExtra("TITLE", selectedClass.title)
                putExtra("CATEGORY", selectedClass.category)
            }
            startActivity(intent)
        }

        binding.recyclerViewPopularClasses.layoutManager = GridLayoutManager(context, 2)
        binding.recyclerViewPopularClasses.adapter = adapter

//        setupButtons()

        username = requireActivity().intent.getStringExtra("USERNAME") ?: "Guest"
        binding.usernameText.text = "$username"

        fetchWeather("Pekanbaru")
    }

//    private fun setupButtons() {
//        binding.buttonSoftware.setOnClickListener { filterClassesByCategory("Software") }
//        binding.buttonDesign.setOnClickListener { filterClassesByCategory("Design") }
//        binding.buttonNetworking.setOnClickListener { filterClassesByCategory("Networking") }
//        binding.buttonMarketing.setOnClickListener { filterClassesByCategory("Marketing") }
//        binding.buttonHacking.setOnClickListener { filterClassesByCategory("Hacking") }
//        binding.buttonDevelopment.setOnClickListener { filterClassesByCategory("Development") }
//        binding.buttonFitness.setOnClickListener { filterClassesByCategory("Fitness") }
//    }

    private fun filterClassesByCategory(category: String) {
        filteredClasses = allClasses.filter { it.category == category }
        adapter.updateClasses(filteredClasses)
    }

    private fun fetchWeather(city: String) {
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val response = WeatherApiClient.apiService.getCurrentWeather(
                    city = city,
                    apiKey = apiKey
                )

                val temp = response.main.temp
                val descEn = response.weather.firstOrNull()?.description ?: "-"
                val descId = translateWeatherDescription(descEn)
                val cityName = response.name
                val iconCode = response.weather.firstOrNull()?.icon ?: "01d"
                val iconUrl = "https://openweathermap.org/img/wn/${iconCode}@2x.png"

                _binding?.let { binding ->
                    binding.textCity.text = cityName
                    binding.textTemperature.text = "${temp}°C"
                    binding.textWeatherDesc.text = descId.replaceFirstChar { it.uppercase() }

                    Glide.with(this@HomeFragment)
                        .load(iconUrl)
                        .into(binding.weatherIcon)
                }

            } catch (e: Exception) {
                _binding?.let { binding ->
                    binding.textCity.text = "Gagal memuat"
                    binding.textTemperature.text = "--°C"
                    binding.textWeatherDesc.text = "Cuaca tidak tersedia"
                }
            }
        }
    }
    private fun translateWeatherDescription(desc: String): String {
        return when (desc.lowercase()) {
            "clear sky" -> "Langit cerah"
            "few clouds" -> "Sedikit berawan"
            "scattered clouds" -> "Berawan sebagian"
            "broken clouds" -> "Berawan"
            "overcast clouds" -> "Mendung"
            "light rain" -> "Hujan ringan"
            "moderate rain" -> "Hujan sedang"
            "heavy intensity rain" -> "Hujan lebat"
            "thunderstorm" -> "Badai petir"
            "snow" -> "Salju"
            "mist" -> "Berkabut"
            else -> desc // fallback kalau belum diterjemahkan
        }
    }



    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
