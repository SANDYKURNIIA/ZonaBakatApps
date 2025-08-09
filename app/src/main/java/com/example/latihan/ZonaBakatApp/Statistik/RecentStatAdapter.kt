package com.example.latihan.ZonaBakatApp.Statistik

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.latihan.R
import com.example.latihan.ZonaBakatApp.Statistik.Database.StatItem

class RecentStatAdapter(private val items: List<StatItem>) : RecyclerView.Adapter<RecentStatAdapter.RecentStatViewHolder>() {

    // ViewHolder untuk menampilkan setiap item statistik
    inner class RecentStatViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titleText: TextView = itemView.findViewById(R.id.titleText)
        val descriptionText: TextView = itemView.findViewById(R.id.descriptionText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecentStatViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_recent_stat, parent, false)
        return RecentStatViewHolder(view)
    }

    override fun onBindViewHolder(holder: RecentStatViewHolder, position: Int) {
        val statItem = items[position]
        holder.titleText.text = statItem.title
        holder.descriptionText.text = statItem.description
    }

    override fun getItemCount(): Int = items.size
}