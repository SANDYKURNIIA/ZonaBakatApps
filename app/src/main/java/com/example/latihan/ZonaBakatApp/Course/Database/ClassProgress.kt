package com.example.latihan.ZonaBakatApp.Course.Database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "progress_table")
data class ClassProgress(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val date: String, // Format: yyyy-MM-dd
    val className: String,
    val isCompleted: Boolean
)

