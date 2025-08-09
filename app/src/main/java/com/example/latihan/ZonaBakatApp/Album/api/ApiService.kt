package com.example.latihan.ZonaBakatApp.Album.api

import com.example.latihan.ZonaBakatApp.Album.model.AlbumItem
import retrofit2.http.GET

interface ApiService {
    @GET("photos")
    suspend fun getAlbums(): List<AlbumItem>
}
