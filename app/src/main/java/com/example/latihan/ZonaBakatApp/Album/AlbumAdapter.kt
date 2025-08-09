package com.example.latihan.ZonaBakatApp.Album

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.latihan.R
import com.example.latihan.ZonaBakatApp.Album.model.AlbumItem
import com.example.latihan.databinding.ItemAlbumBinding

class AlbumAdapter(private val onClick: (AlbumItem) -> Unit) :
    ListAdapter<AlbumItem, AlbumAdapter.AlbumViewHolder>(DiffCallback()) {

    inner class AlbumViewHolder(val binding: ItemAlbumBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: AlbumItem) {
            binding.title.text = item.title
            Glide.with(binding.imageView.context)
                .load(item.thumbnailUrl)
                .placeholder(R.drawable.placeholder_image) // optional
                .error(R.drawable.placeholder_image) // optional
                .into(binding.imageView)

            binding.root.setOnClickListener { onClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AlbumViewHolder {
        val binding = ItemAlbumBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AlbumViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AlbumViewHolder, position: Int) {
        holder.bind(getItem(position)) // pakai 'getItem' dari ListAdapter
    }

    class DiffCallback : DiffUtil.ItemCallback<AlbumItem>() {
        override fun areItemsTheSame(oldItem: AlbumItem, newItem: AlbumItem) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: AlbumItem, newItem: AlbumItem) = oldItem == newItem
    }
}

