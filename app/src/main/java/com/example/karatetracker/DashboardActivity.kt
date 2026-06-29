package com.example.karatetracker

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class DashboardActivity : AppCompatActivity() {

    private lateinit var txtSessions: TextView
    private lateinit var txtTrainingTime: TextView
    private lateinit var txtBelt: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val trainingButton = findViewById<Button>(R.id.btnTraining)
        val historyButton = findViewById<Button>(R.id.btnHistory)
        val logoutButton = findViewById<Button>(R.id.btnLogout)

        txtSessions = findViewById(R.id.txtSessions)
        txtTrainingTime = findViewById(R.id.txtTrainingTime)
        txtBelt = findViewById(R.id.txtBelt)

        trainingButton.setOnClickListener {
            startActivity(Intent(this, TrainingActivity::class.java))
        }

        historyButton.setOnClickListener {
            startActivity(Intent(this, HistoryActivity::class.java))
        }

        logoutButton.setOnClickListener {

            FirebaseAuth.getInstance().signOut()

            val intent = Intent(this, LoginActivity::class.java)
            intent.flags =
                Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(intent)
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        loadDashboardData()
    }

    private fun loadDashboardData() {

        val userId = FirebaseAuth.getInstance().currentUser!!.uid

        FirebaseFirestore.getInstance()
            .collection("TrainingSessions")
            .whereEqualTo("userId", userId)
            .get()
            .addOnSuccessListener { documents ->

                val totalSessions = documents.size()

                txtSessions.text = totalSessions.toString()

                var totalMinutes = 0

                for (document in documents) {

                    val minutes =
                        document.getString("duration")?.toIntOrNull() ?: 0

                    totalMinutes += minutes
                }

                val hours = totalMinutes / 60
                val minutes = totalMinutes % 60

                if (hours > 0) {
                    txtTrainingTime.text = "$hours hr $minutes min"
                } else {
                    txtTrainingTime.text = "$minutes min"
                }

                val belt = when {
                    totalSessions >= 160 -> "Black Belt"
                    totalSessions >= 120 -> "Brown Belt"
                    totalSessions >= 80 -> "Blue Belt"
                    totalSessions >= 50 -> "Green Belt"
                    totalSessions >= 25 -> "Orange Belt"
                    totalSessions >= 10 -> "Yellow Belt"
                    else -> "White Belt"
                }

                txtBelt.text = belt
            }
    }
}