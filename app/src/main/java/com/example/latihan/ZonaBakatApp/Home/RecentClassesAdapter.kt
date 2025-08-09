package com.example.latihan.ZonaBakatApp.Home

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.latihan.R

class RecentClassesAdapter(private val items: List<RecentClass>) :
    RecyclerView.Adapter<RecentClassesAdapter.RecentClassViewHolder>() {

    inner class RecentClassViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val initial: TextView = itemView.findViewById(R.id.recentInitial)
        val title: TextView = itemView.findViewById(R.id.recentTitle)
        val subtitle: TextView = itemView.findViewById(R.id.recentSubtitle)
        val openButton: Button = itemView.findViewById(R.id.recentOpenButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecentClassViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_recent_class, parent, false)
        return RecentClassViewHolder(view)
    }

    override fun onBindViewHolder(holder: RecentClassViewHolder, position: Int) {
        val item = items[position]
        holder.initial.text = item.initial
        holder.title.text = item.title
        holder.subtitle.text = item.subtitle

        holder.openButton.setOnClickListener {
            // Tindakan saat tombol Open ditekan
        }
    }

    override fun getItemCount() = items.size
}
