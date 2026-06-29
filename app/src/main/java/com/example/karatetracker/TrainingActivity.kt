package com.example.karatetracker

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class TrainingActivity : AppCompatActivity() {

    private lateinit var firestore: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_training)

        firestore = FirebaseFirestore.getInstance()

        val technique = findViewById<EditText>(R.id.etTechnique)
        val duration = findViewById<EditText>(R.id.etDuration)
        val notes = findViewById<EditText>(R.id.etNotes)
        val saveButton = findViewById<Button>(R.id.btnSaveTraining)

        saveButton.setOnClickListener {

            val techniqueText = technique.text.toString().trim()
            val durationText = duration.text.toString().trim()
            val notesText = notes.text.toString().trim()

            // Validation
            if (techniqueText.isEmpty() || durationText.isEmpty() || notesText.isEmpty()) {
                Toast.makeText(
                    this,
                    "Please fill all the fields!",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val userId = FirebaseAuth.getInstance().currentUser!!.uid

            val trainingData = hashMapOf(
                "userId" to userId,
                "technique" to techniqueText,
                "duration" to durationText,
                "notes" to notesText,
                "timestamp" to System.currentTimeMillis()
            )

            firestore.collection("TrainingSessions")
                .add(trainingData)
                .addOnSuccessListener {

                    Toast.makeText(
                        this,
                        "Workout Saved Successfully!",
                        Toast.LENGTH_SHORT
                    ).show()

                    val intent = Intent(this, DashboardActivity::class.java)
                    intent.flags =
                        Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP

                    startActivity(intent)
                    finish()
                }
                .addOnFailureListener {

                    Toast.makeText(
                        this,
                        "Failed to Save Workout!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
        }
    }
}