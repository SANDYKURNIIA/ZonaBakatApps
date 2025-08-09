import com.example.latihan.ZonaBakatApp.Statistik.Database.StatItem
import com.example.latihan.ZonaBakatApp.Statistik.RecentStatAdapter
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.latihan.databinding.FragmentStatistikBinding

class StatistikFragment : Fragment() {

    private var _binding: FragmentStatistikBinding? = null
    private val binding get() = _binding!!

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: RecentStatAdapter
    private lateinit var statItems: List<StatItem>
    private var username: String? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStatistikBinding.inflate(inflater, container, false)

        // Ambil username dari Intent
        username = requireActivity().intent.getStringExtra("USERNAME") ?: "Guest"
        // Set username di greetingText
        binding.greetingText.text = "Hi, $username"

        // Inisialisasi RecyclerView
        recyclerView = binding.recyclerRecent
        recyclerView.layoutManager = LinearLayoutManager(context)

        // Contoh data untuk RecyclerView
        statItems = listOf(
            StatItem("Pencapaian Belajar", "30% Kelas Selesai"),
            StatItem("Waktu Belajar", "5 Jam"),
            StatItem("Materi yang Diselesaikan", "12 Materi")
        )

        // Inisialisasi Adapter dan set ke RecyclerView
        adapter = RecentStatAdapter(statItems)
        recyclerView.adapter = adapter

        // Setup Toolbar
        val toolbar = binding.toolbarStatistik
        toolbar.title = "Statistik"
        toolbar.setNavigationOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }

        toolbar.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                else -> false
            }
        }


        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}