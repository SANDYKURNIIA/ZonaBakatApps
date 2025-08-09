package com.example.latihan.ZonaBakatApp.Quiz

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.latihan.databinding.FragmentQuizBinding

class QuizFragment : Fragment() {

    private var _binding: FragmentQuizBinding? = null
    private val binding get() = _binding!!

    private lateinit var quizAdapter: QuizAdapter
    private val quizList = listOf(
        QuizItem("Apa itu Internet?", listOf("Jaringan komputer global", "Program komputer", "Perangkat keras"), 0),
        QuizItem("Apa fungsi utama dari browser?", listOf("Membuat gambar", "Menampilkan situs web", "Mengedit video"), 1),
        QuizItem("Contoh alamat website disebut?", listOf("URL", "IP", "RAM"), 0)
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentQuizBinding.inflate(inflater, container, false)

        // Setup RecyclerView
        quizAdapter = QuizAdapter(quizList)
        binding.rvQuiz.layoutManager = LinearLayoutManager(requireContext())
        binding.rvQuiz.adapter = quizAdapter

        // Start Quiz
        binding.btnStartQuiz.setOnClickListener {
            binding.ivQuizIllustration.visibility = View.GONE
            binding.btnStartQuiz.visibility = View.GONE
            binding.rvQuiz.visibility = View.VISIBLE
            binding.btnSubmit.visibility = View.VISIBLE
        }

        // Submit Quiz
        binding.btnSubmit.setOnClickListener {
            var correctCount = 0
            quizList.forEachIndexed { index, quiz ->
                if (quiz.userAnswer == quiz.correctAnswer) correctCount++
            }

            Toast.makeText(
                requireContext(),
                "Kamu menjawab benar $correctCount dari ${quizList.size} soal",
                Toast.LENGTH_LONG
            ).show()
        }
        // Setup Toolbar
        val toolbar = binding.toolbarQuiz
        toolbar.title = "Quiz"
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
