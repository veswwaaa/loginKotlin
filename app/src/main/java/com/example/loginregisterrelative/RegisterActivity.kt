package com.example.loginregisterrelative

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android. widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx. appcompat.app.AppCompatActivity
import androidx.core.view. ViewCompat
import androidx.core.view.WindowInsetsCompat

class RegisterActivity : AppCompatActivity() {
        private lateinit var etFullName: EditText
        private lateinit var etEmail: EditText
        private lateinit var etPassword: EditText
        private lateinit var etConfirmPassword: EditText
        private lateinit var btnRegister: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //inisialisasi views dari XML
        etFullName = findViewById(R.id.edt_fullname)
        etEmail = findViewById(R.id.edt_email)
        etPassword = findViewById(R.id.edt_password)
        etConfirmPassword = findViewById(R.id.edt_confirmPassword)
        btnRegister = findViewById(R.id.R_btn_1)

        //ketika tombol register di klik
        btnRegister.setOnClickListener {
            val fullName = etFullName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val confirmPassword = etConfirmPassword.text.toString().trim()

        //validation
            if(fullName.isEmpty()){
                etFullName.error = "Nama Lengkap Tidak Boleh Kosong"
                etFullName.requestFocus()
                return@setOnClickListener
            }
            if(email.isEmpty()){
                etEmail.error = "Email Tidak Boleh Kosong"
                etEmail.requestFocus()
                return@setOnClickListener
            }
            if(! isValidEmail(email)) {
                etEmail.error = "format email tidak valid"
                etEmail.requestFocus()
                return@setOnClickListener
            }
            if(password.isEmpty()){
                etPassword.error = "Password Tidak Boleh Kosong"
                etPassword.requestFocus()
                return@setOnClickListener
            }
            if (password.length < 8){
                etPassword.error = "Password Minimal 8 karakter"
                etPassword.requestFocus()
                return@setOnClickListener

            }
            if(password != confirmPassword){
                etConfirmPassword.error = "Password Tidak Cocok"
                etConfirmPassword.requestFocus()
                return@setOnClickListener
            }

            //proses register
            registerUser(fullName, email, password)

        }

    }

    private fun registerUser(fullName: String, email:String, password:String){
        val sharedPref = getSharedPreferences("UserData", Context.MODE_PRIVATE)
        val editor = sharedPref.edit()

        editor.putString("fullName", fullName)
        editor.putString("email", email)
        editor.putString("password", password)
        editor.apply()

        //register berhasil
        Toast.makeText(this,"Register Berhasil! Silahkan Login", Toast.LENGTH_SHORT).show()

        //pindah ke halaman Login
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
        startActivity(intent)
        finish()
    }

    private fun isValidEmail(email: String): Boolean{
        return android. util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

}