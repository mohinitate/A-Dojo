package com.example.karatetracker

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class HistoryActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: TrainingAdapter
    private val trainingList = ArrayList<TrainingSession>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        recyclerView = findViewById(R.id.recyclerView)

        recyclerView.layoutManager = GridLayoutManager(this, 2)

        adapter = TrainingAdapter(trainingList)
        recyclerView.adapter = adapter

        loadTrainingSessions()
    }

    override fun onResume() {
        super.onResume()
        loadTrainingSessions()
    }

    private fun loadTrainingSessions() {

        val userId = FirebaseAuth.getInstance().currentUser!!.uid

        FirebaseFirestore.getInstance()
            .collection("TrainingSessions")
            .whereEqualTo("userId", userId)
            .get()
            .addOnSuccessListener { documents ->

                trainingList.clear()

                for (document in documents) {

                    val session = TrainingSession(
                        document.id,
                        document.getString("technique") ?: "",
                        document.getString("duration") ?: "",
                        document.getString("notes") ?: ""
                    )

                    trainingList.add(session)
                }

                adapter.notifyDataSetChanged()
            }
    }
}