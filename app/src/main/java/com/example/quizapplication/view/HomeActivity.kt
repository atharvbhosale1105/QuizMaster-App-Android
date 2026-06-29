package com.example.quizapplication.view

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.example.quizapplication.databinding.ActivityHomeBinding

class HomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupSpinners()

        binding.btnStartQuiz.setOnClickListener {
            val name = binding.etPlayerName.text.toString().trim()
            if (name.isEmpty()) {
                binding.tilPlayerName.error = "Name is required"
                return@setOnClickListener
            }
            binding.tilPlayerName.error = null
            
            val category = binding.spinnerCategory.selectedItem.toString()
            val difficulty = binding.spinnerDifficulty.selectedItem.toString()
            
            val intent = Intent(this, QuizActivity::class.java).apply {
                putExtra("PLAYER_NAME", name)
                putExtra("CATEGORY", category)
                putExtra("DIFFICULTY", difficulty)
            }
            startActivity(intent)
        }

        binding.btnLeaderboard.setOnClickListener {
            startActivity(Intent(this, LeaderboardActivity::class.java))
        }
    }

    private fun setupSpinners() {
        val categories = arrayOf("Math", "Science", "General Knowledge")
        val difficulties = arrayOf("Easy", "Medium", "Hard")

        val catAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
        catAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerCategory.adapter = catAdapter

        val diffAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, difficulties)
        diffAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerDifficulty.adapter = diffAdapter
    }
}
