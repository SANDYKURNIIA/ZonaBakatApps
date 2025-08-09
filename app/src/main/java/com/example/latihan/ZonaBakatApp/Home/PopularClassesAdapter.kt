package com.example.latihan.ZonaBakatApp.Home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.latihan.databinding.ItemClassBinding

class PopularClassesAdapter(
    private var classes: List<data_class>,
    private val onJoinClick: (data_class) -> Unit // Tambahkan callback
) : RecyclerView.Adapter<PopularClassesAdapter.ClassViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ClassViewHolder {
        val binding = ItemClassBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ClassViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ClassViewHolder, position: Int) {
        val course = classes[position]
        holder.bind(course, onJoinClick)
    }

    override fun getItemCount(): Int = classes.size

    fun updateClasses(newClasses: List<data_class>) {
        classes = newClasses
        notifyDataSetChanged()
    }

    class ClassViewHolder(private val binding: ItemClassBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(dataclass: data_class, onJoinClick: (data_class) -> Unit) {
            binding.courseTitle.text = dataclass.title
            binding.courseRating.text = dataclass.rating
            binding.courseStudents.text = dataclass.student
            binding.courseImage.setImageResource(dataclass.imageRes)

            binding.btnJoin.setOnClickListener {
                onJoinClick(dataclass) // Panggil callback saat tombol diklik
            }
        }
    }
}
