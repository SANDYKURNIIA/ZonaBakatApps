package com.example.latihan.ZonaBakatApp.Session

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user")
data class User(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val email: String,
    val password: String,
    val interests: String = "", // Menyimpan minat/keahlian sebagai string dipisah koma
    val hobbies: String = "" // Menyimpan hobi/aktivitas sebagai string dipisah koma
)


