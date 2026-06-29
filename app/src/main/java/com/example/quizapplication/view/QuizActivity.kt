package com.example.quizapplication.view

import android.content.Intent
import android.os.Bundle
import android.widget.RadioButton
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.quizapplication.R
import com.example.quizapplication.databinding.ActivityQuizBinding
import com.example.quizapplication.viewmodel.QuizViewModel

class QuizActivity : AppCompatActivity() {
    private lateinit var binding: ActivityQuizBinding
    private val viewModel: QuizViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityQuizBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val category = intent.getStringExtra("CATEGORY") ?: "Math"
        val difficulty = intent.getStringExtra("DIFFICULTY") ?: "Easy"
        val playerName = intent.getStringExtra("PLAYER_NAME") ?: "Player"

        binding.tvPlayerGreeting.text = "Hello, $playerName"

        viewModel.loadQuestions(category, difficulty)

        observeViewModel(playerName)

        binding.btnNext.setOnClickListener {
            val selectedId = binding.radioGroupOptions.checkedRadioButtonId
            if (selectedId != -1) {
                val selectedRadioButton = findViewById<RadioButton>(selectedId)
                val index = binding.radioGroupOptions.indexOfChild(selectedRadioButton)
                viewModel.validateAnswer(index + 1)
                binding.radioGroupOptions.clearCheck()
            } else {
                Toast.makeText(this, "Please select an option", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnPrevious.setOnClickListener {
            viewModel.moveToPreviousQuestion()
        }
    }

    private fun observeViewModel(playerName: String) {
        viewModel.questions.observe(this) { questions ->
            if (questions.isEmpty()) {
                Toast.makeText(this, "No questions found for this category", Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        viewModel.currentQuestionIndex.observe(this) { index ->
            val questions = viewModel.questions.value
            if (questions != null && index < questions.size) {
                val question = questions[index]
                binding.tvQuestion.text = question.question
                binding.rbOption1.text = question.option1
                binding.rbOption2.text = question.option2
                binding.rbOption3.text = question.option3
                binding.rbOption4.text = question.option4
                binding.tvQuestionCount.text = getString(R.string.question_count_format, index + 1, questions.size)
            }
        }

        viewModel.timerValue.observe(this) { value ->
            binding.tvTimer.text = getString(R.string.timer_format, value)
            binding.progressBarTimer.progress = value
        }

        viewModel.isQuizFinished.observe(this) { isFinished ->
            if (isFinished) {
                val intent = Intent(this, ResultActivity::class.java)
                intent.putExtra("SCORE", viewModel.score.value)
                intent.putExtra("TOTAL", viewModel.questions.value?.size)
                intent.putExtra("PLAYER_NAME", playerName)
                startActivity(intent)
                finish()
            }
        }
    }
}
