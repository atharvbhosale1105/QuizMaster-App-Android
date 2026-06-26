package com.example.quizapplication.viewmodel

import android.app.Application
import android.os.CountDownTimer
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.quizapplication.database.QuizDbHelper
import com.example.quizapplication.model.Question

class QuizViewModel(application: Application) : AndroidViewModel(application) {
    private val dbHelper = QuizDbHelper(application)
    
    private val _questions = MutableLiveData<List<Question>>()
    val questions: LiveData<List<Question>> get() = _questions

    private val _currentQuestionIndex = MutableLiveData(0)
    val currentQuestionIndex: LiveData<Int> get() = _currentQuestionIndex

    private val _score = MutableLiveData(0)
    val score: LiveData<Int> get() = _score

    private val _timerValue = MutableLiveData(30)
    val timerValue: LiveData<Int> get() = _timerValue

    private val _isQuizFinished = MutableLiveData(false)
    val isQuizFinished: LiveData<Boolean> get() = _isQuizFinished

    private var timer: CountDownTimer? = null

    fun loadQuestions(category: String, difficulty: String) {
        val loadedQuestions = dbHelper.getQuestions(category, difficulty).shuffled()
        _questions.value = loadedQuestions
        _currentQuestionIndex.value = 0
        _score.value = 0
        _isQuizFinished.value = false
        startTimer()
    }

    private fun startTimer() {
        timer?.cancel()
        _timerValue.value = 30
        timer = object : CountDownTimer(30000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                _timerValue.value = (millisUntilFinished / 1000).toInt()
            }

            override fun onFinish() {
                moveToNextQuestion()
            }
        }.start()
    }

    fun validateAnswer(selectedOption: Int) {
        val currentQuestion = _questions.value?.getOrNull(_currentQuestionIndex.value ?: 0)
        if (currentQuestion != null && selectedOption == currentQuestion.correctAnswer) {
            _score.value = (_score.value ?: 0) + 1
        }
        moveToNextQuestion()
    }

    fun moveToPreviousQuestion() {
        val prevIndex = (_currentQuestionIndex.value ?: 0) - 1
        if (prevIndex >= 0) {
            _currentQuestionIndex.value = prevIndex
            startTimer()
        }
    }

    private fun moveToNextQuestion() {
        val nextIndex = (_currentQuestionIndex.value ?: 0) + 1
        if (nextIndex < (_questions.value?.size ?: 0)) {
            _currentQuestionIndex.value = nextIndex
            startTimer()
        } else {
            _isQuizFinished.value = true
            timer?.cancel()
        }
    }

    fun saveScore(playerName: String) {
        dbHelper.saveHighScore(playerName, _score.value ?: 0)
    }

    override fun onCleared() {
        super.onCleared()
        timer?.cancel()
    }
}
