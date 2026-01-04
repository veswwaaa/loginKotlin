package com.example.loginregisterrelative

import android.content. Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app. AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var imgBack: ImageView
    private lateinit var tvForgotPassword:TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //inisialisasi views dari xml

        etEmail = findViewById(R.id.L_edt_1)
        etPassword = findViewById(R.id.L_edt_2)
        btnLogin = findViewById(R.id.L_btn_1)
        imgBack= findViewById(R.id.L_img_2)

        //tombol back untuk kembali ke mainactivity
        imgBack.setOnClickListener {
            finish()
        }

        //ketika tombol login di klik
        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            //validasi input
            if (email.isEmpty()) {
                etEmail.error = "Email Tidak Boleh Kosong"
                etEmail.requestFocus()
                return@setOnClickListener
            }
            if(! isValidEmail(email)) {
                etEmail.error = "Format email tidak valid"
                etEmail.requestFocus()
                return@setOnClickListener
            }
            if(password. isEmpty()) {
                etPassword.error = "password tidak boleh kosong"
                etPassword.requestFocus()
                return@setOnClickListener
            }
            if(password.length < 8) {
                etPassword.error = "password minimal 8 karakter"
                etPassword.requestFocus()
                return@setOnClickListener
            }
            //proses login
            loginUser(email,password)
        }
    }
    private fun loginUser(email:String, password: String) {
        val sharedPref = getSharedPreferences("UserData", Context.MODE_PRIVATE)
        val savedEmail = sharedPref.getString("email", "")
        val savedPassword = sharedPref.getString("password", "")

        //cek apakah email dan password cocok
        if(email == savedEmail && password == savedPassword) {
            //login berhasil
            Toast.makeText(this, "Login Berhasil!", Toast.LENGTH_SHORT).show()

            //simpan status log
            val editor = sharedPref.edit()
            editor.putBoolean("isLoggedIn",true)
            editor.apply()

            //pindah ke halaman Home
            val intent = Intent(this, HomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()

        }else{
            //Login gagal
            Toast.makeText(this,"Email atau Password salah!", Toast.LENGTH_SHORT).show()
        }
    }

    //fungsi untuk validasi format email

    private fun isValidEmail(email:String): Boolean{
        return   return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
}