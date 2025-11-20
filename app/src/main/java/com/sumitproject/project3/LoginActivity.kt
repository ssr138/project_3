package com.sumitproject.project3

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.PersistableBundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val username = findViewById<EditText>(R.id.etUsername)
        val password = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val user = username.text.toString()
            val pass = password.text.toString()
            if (user == "admin" && pass == "1234"){
                Toast.makeText(this, "login successful", Toast.LENGTH_SHORT).show()
            } else{
                Toast.makeText(this, "Invalid Credential", Toast.LENGTH_SHORT).show()
            }
        }
    }
}