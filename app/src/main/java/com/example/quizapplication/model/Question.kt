package com.example.quizapplication.model

import java.io.Serializable

data class Question(
    val id: Int = 0,
    val question: String,
    val option1: String,
    val option2: String,
    val option3: String,
    val option4: String,
    val correctAnswer: Int,
    val category: String,
    val difficulty: String
) : Serializable
