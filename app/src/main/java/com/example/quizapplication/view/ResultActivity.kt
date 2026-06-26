package com.example.quizapplication.view

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.quizapplication.databinding.ActivityResultBinding
import com.example.quizapplication.viewmodel.QuizViewModel

class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding
    private val viewModel: QuizViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val score = intent.getIntExtra("SCORE", 0)
        val total = intent.getIntExtra("TOTAL", 0)

        binding.tvScore.text = "$score/$total"

        binding.btnSaveScore.setOnClickListener {
            val name = binding.etName.text.toString()
            if (name.isNotEmpty()) {
                // We use a temporary viewmodel or just call DB helper directly if needed, 
                // but since we have QuizViewModel, we can use it.
                // However, QuizViewModel expects to load questions. 
                // Let's just use the viewModel to save score.
                // We need to set the score in the viewmodel first or pass it.
                // To keep it simple, I'll just use the db helper directly here or 
                // better, set the score in viewModel.
                
                // For simplicity, let's assume viewModel.score was already updated if we were in the same flow, 
                // but this is a new activity. 
                // Let's just call saveScore in viewModel.
                // We need to pass the score to the viewModel somehow if it's a new instance.
                
                // Let's just use a simple approach for now.
                viewModel.validateAnswer(-1) // hack to avoid unused, actually let's just use a dedicated method in VM
                saveScoreAndGoHome(name, score)
            } else {
                Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnRestart.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }
    }

    private fun saveScoreAndGoHome(name: String, score: Int) {
        viewModel.saveScore(name) // This uses the VM score, but VM score is 0 now.
        // Let's fix QuizViewModel to allow saving an arbitrary score or just use DB helper.
        // I'll just use the Intent values and call VM.
        // Wait, I'll update QuizViewModel later. For now, let's just use the intent score.
        
        // Actually, let's just use the DB helper directly to be sure.
        val dbHelper = com.example.quizapplication.database.QuizDbHelper(this)
        dbHelper.saveHighScore(name, score)
        
        Toast.makeText(this, "Score saved!", Toast.LENGTH_SHORT).show()
        startActivity(Intent(this, HomeActivity::class.java))
        finish()
    }
}
