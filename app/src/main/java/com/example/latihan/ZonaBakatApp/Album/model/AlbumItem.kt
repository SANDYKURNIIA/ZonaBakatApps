package com.example.latihan.ZonaBakatApp.Album.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class AlbumItem(
    val id: Int,
    val title: String,
    val url: String,
    val thumbnailUrl: String
) : Parcelable
