package com.example.karatetracker

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TrainingAdapter(
    private val trainingList: ArrayList<TrainingSession>
) : RecyclerView.Adapter<TrainingAdapter.TrainingViewHolder>() {

    class TrainingViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val txtTechnique: TextView = itemView.findViewById(R.id.txtTechnique)
        val txtDuration: TextView = itemView.findViewById(R.id.txtDuration)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TrainingViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_training, parent, false)

        return TrainingViewHolder(view)
    }

    override fun onBindViewHolder(holder: TrainingViewHolder, position: Int) {

        val session = trainingList[position]

        holder.txtTechnique.text = "🥋 ${session.technique}"
        holder.txtDuration.text = "⏱ ${session.duration} min"

        holder.itemView.setOnClickListener {

            val intent = Intent(holder.itemView.context, SessionDetailsActivity::class.java)

            intent.putExtra("documentId", session.documentId)
            intent.putExtra("technique", session.technique)
            intent.putExtra("duration", session.duration)
            intent.putExtra("notes", session.notes)

            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return trainingList.size
    }
}