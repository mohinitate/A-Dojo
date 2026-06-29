package com.example.karatetracker

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        auth = FirebaseAuth.getInstance()

        // Skip login if already signed in
        if (auth.currentUser != null) {
            startActivity(Intent(this, DashboardActivity::class.java))
            finish()
            return
        }

        setContentView(R.layout.activity_login)

        val email = findViewById<EditText>(R.id.etEmail)
        val password = findViewById<EditText>(R.id.etPassword)
        val loginButton = findViewById<Button>(R.id.btnLogin)

        loginButton.setOnClickListener {

            val userEmail = email.text.toString().trim()
            val userPassword = password.text.toString().trim()

            if (userEmail.isEmpty() || userPassword.isEmpty()) {
                Toast.makeText(this, "Please enter Email and Password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            auth.signInWithEmailAndPassword(userEmail, userPassword)
                .addOnSuccessListener {

                    Toast.makeText(this, "Welcome back!", Toast.LENGTH_SHORT).show()

                    startActivity(Intent(this, DashboardActivity::class.java))
                    finish()
                }

                .addOnFailureListener {

                    auth.createUserWithEmailAndPassword(userEmail, userPassword)
                        .addOnSuccessListener {

                            Toast.makeText(
                                this,
                                "Account created successfully!",
                                Toast.LENGTH_SHORT
                            ).show()

                            startActivity(Intent(this, DashboardActivity::class.java))
                            finish()
                        }

                        .addOnFailureListener { e ->

                            Toast.makeText(
                                this,
                                e.message,
                                Toast.LENGTH_LONG
                            ).show()

                        }
                }
        }
    }
}