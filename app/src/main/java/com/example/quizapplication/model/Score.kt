package com.example.quizapplication.model

data class Score(
    val id: Int = 0,
    val playerName: String,
    val score: Int,
    val date: String // Changed from Long to String
)
