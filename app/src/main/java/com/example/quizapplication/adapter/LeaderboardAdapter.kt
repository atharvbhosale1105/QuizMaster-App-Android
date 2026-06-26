package com.example.quizapplication.adapter

import android.text.format.DateFormat
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.quizapplication.databinding.ItemScoreBinding
import com.example.quizapplication.model.Score
import java.util.Calendar

class LeaderboardAdapter(private val scores: List<Score>) : RecyclerView.Adapter<LeaderboardAdapter.ScoreViewHolder>() {

    class ScoreViewHolder(val binding: ItemScoreBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ScoreViewHolder {
        val binding = ItemScoreBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ScoreViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ScoreViewHolder, position: Int) {
        val score = scores[position]
        holder.binding.apply {
            tvPlayerName.text = score.playerName
            tvPlayerScore.text = "Score: ${score.score}"
            
            val calendar = Calendar.getInstance().apply {
                timeInMillis = score.date
            }
            tvDate.text = DateFormat.format("dd/MM/yyyy HH:mm", calendar).toString()
        }
    }

    override fun getItemCount() = scores.size
}
