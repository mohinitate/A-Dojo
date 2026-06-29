package com.example.karatetracker

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class SessionDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_session_details)

        val txtTechnique = findViewById<TextView>(R.id.txtTechnique)
        val txtDuration = findViewById<TextView>(R.id.txtDuration)
        val txtNotes = findViewById<TextView>(R.id.txtNotes)
        val btnDelete = findViewById<Button>(R.id.btnDelete)

        val documentId = intent.getStringExtra("documentId")

        txtTechnique.text = intent.getStringExtra("technique")
        txtDuration.text = intent.getStringExtra("duration") + " min"
        txtNotes.text = intent.getStringExtra("notes")

        btnDelete.setOnClickListener {

            if (documentId != null) {

                FirebaseFirestore.getInstance()
                    .collection("TrainingSessions")
                    .document(documentId)
                    .delete()
                    .addOnSuccessListener {

                        Toast.makeText(
                            this,
                            "Session Deleted",
                            Toast.LENGTH_SHORT
                        ).show()

                        finish()

                    }
                    .addOnFailureListener {

                        Toast.makeText(
                            this,
                            "Delete Failed",
                            Toast.LENGTH_SHORT
                        ).show()

                    }
            }
        }
    }
}