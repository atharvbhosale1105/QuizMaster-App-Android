package com.example.quizapplication.view

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.quizapplication.database.QuizDbHelper
import com.example.quizapplication.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val score = intent.getIntExtra("SCORE", 0)
        val total = intent.getIntExtra("TOTAL", 0)
        val playerName = intent.getStringExtra("PLAYER_NAME") ?: "Player"

        binding.tvScore.text = "$score/$total"
        // Show player name on result screen
        binding.tvResultTitle.text = "Great job, $playerName!"

        // Automatically save score on result screen creation or keep the button
        // The user asked to fix duplicate saving.
        
        binding.btnSaveScore.setOnClickListener {
            saveScoreAndGoHome(playerName, score)
        }

        binding.btnRestart.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }
    }

    private fun saveScoreAndGoHome(name: String, score: Int) {
        val dbHelper = QuizDbHelper(this)
        dbHelper.saveHighScore(name, score)
        
        Toast.makeText(this, "Score saved successfully!", Toast.LENGTH_SHORT).show()
        val intent = Intent(this, HomeActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
        startActivity(intent)
        finish()
    }
}
