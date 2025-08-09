package com.example.latihan.ZonaBakatApp.Quiz

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.latihan.R

class QuizAdapter(private val questionList: List<QuizItem>) :
    RecyclerView.Adapter<QuizAdapter.QuestionViewHolder>() {

    inner class QuestionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val questionText: TextView = itemView.findViewById(R.id.tvQuestionText)
        val radioGroup: RadioGroup = itemView.findViewById(R.id.rgOptions)
        val rb1: RadioButton = itemView.findViewById(R.id.rbOption1)
        val rb2: RadioButton = itemView.findViewById(R.id.rbOption2)
        val rb3: RadioButton = itemView.findViewById(R.id.rbOption3)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): QuestionViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_question, parent, false)
        return QuestionViewHolder(view)
    }

    override fun onBindViewHolder(holder: QuestionViewHolder, position: Int) {
        val question = questionList[position]

        holder.questionText.text = "${position + 1}. ${question.question}"
        holder.rb1.text = question.options[0]
        holder.rb2.text = question.options[1]
        holder.rb3.text = question.options[2]

        // Reset pilihan agar tidak tertinggal karena view daur ulang
        holder.radioGroup.setOnCheckedChangeListener(null)
        when (question.userAnswer) {
            0 -> holder.radioGroup.check(holder.rb1.id)
            1 -> holder.radioGroup.check(holder.rb2.id)
            2 -> holder.radioGroup.check(holder.rb3.id)
            else -> holder.radioGroup.clearCheck()
        }

        // Listener untuk simpan jawaban
        holder.radioGroup.setOnCheckedChangeListener { _, checkedId ->
            question.userAnswer = when (checkedId) {
                holder.rb1.id -> 0
                holder.rb2.id -> 1
                holder.rb3.id -> 2
                else -> null
            }
        }
    }

    override fun getItemCount(): Int = questionList.size
}
