package com.example.latihan.ZonaBakatApp.Course.Database

import androidx.room.Dao
import androidx.room.Query

@Dao
interface ProgressDao {

    @Query("SELECT COUNT(*) FROM progress_table WHERE date = :today AND isCompleted = 1")
    suspend fun getCompletedCountForToday(today: String): Int
}
