package com.example.latihan.ZonaBakatApp.Quiz

data class QuizItem(
    val question: String,
    val options: List<String>,
    val correctAnswer: Int,
    var userAnswer: Int? = null
)
