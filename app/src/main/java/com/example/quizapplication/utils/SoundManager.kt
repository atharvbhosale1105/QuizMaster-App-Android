package com.example.quizapplication.utils

import android.content.Context
import android.media.MediaPlayer
import com.example.quizapplication.R

class SoundManager(private val context: Context) {
    private var mediaPlayer: MediaPlayer? = null

    fun playCorrectSound() {
        // Placeholder: Replace with actual sound resource
        // playSound(R.raw.correct)
    }

    fun playWrongSound() {
        // Placeholder: Replace with actual sound resource
        // playSound(R.raw.wrong)
    }

    private fun playSound(resId: Int) {
        mediaPlayer?.release()
        mediaPlayer = MediaPlayer.create(context, resId)
        mediaPlayer?.start()
    }
}
