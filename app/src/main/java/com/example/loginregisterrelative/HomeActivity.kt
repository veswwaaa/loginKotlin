package com.example.loginregisterrelative

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android. widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx. appcompat.app.AppCompatActivity
import androidx.core.view. ViewCompat
import androidx.core.view.WindowInsetsCompat

class HomeActivity : AppCompatActivity() {

    private lateinit var tvWelcome: TextView
    private lateinit var btnLogout: Button

    override fun onCreate(savedInstanceState:  Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout. activity_home)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvWelcome = findViewById(R. id.tv_welcome)
        btnLogout = findViewById(R.id.btn_logout)

        // Ambil data user dari SharedPreferences
        val sharedPref = getSharedPreferences("UserData", Context.MODE_PRIVATE)
        val fullName = sharedPref.getString("fullName", "User")

        tvWelcome.text = "Welcome, $fullName!\n\nYou have successfully logged in!"

        // Tombol Logout
        btnLogout. setOnClickListener {
            // Hapus status login
            val editor = sharedPref.edit()
            editor.putBoolean("isLoggedIn", false)
            editor.apply()

            // Kembali ke MainActivity
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}