package com.example.desafio

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Patterns
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputLayout

class LoginActivity : AppCompatActivity() {

    private lateinit var tilEmail: TextInputLayout
    private lateinit var edtEmail: EditText
    private lateinit var tilPassword: TextInputLayout
    private lateinit var edtPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var pbLoading: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        tilEmail = findViewById(R.id.til_email)
        edtEmail = findViewById(R.id.edt_email)
        tilPassword = findViewById(R.id.til_password)
        edtPassword = findViewById(R.id.edt_password)
        btnLogin = findViewById(R.id.btn_login)
        pbLoading = findViewById(R.id.pb_loading)

        btnLogin.setOnClickListener {
            val email = edtEmail.text.toString().trim()
            val password = edtPassword.text.toString().trim()

            if (validateInput(email, password)) {
                pbLoading.visibility = View.VISIBLE
                btnLogin.isEnabled = false
                tilEmail.error = null
                tilPassword.error = null
                Handler(Looper.getMainLooper()).postDelayed({
                    pbLoading.visibility = View.GONE
                    btnLogin.isEnabled = true

                    Toast.makeText(this, "Login bem-sucedido!", Toast.LENGTH_SHORT).show()

                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)

                    finish()

                }, 1000)
            }
        }
    }

    private fun validateInput(email: String, password: String): Boolean {
        var isValid = true

        if (email.isEmpty()) {
            tilEmail.error = "O email é obrigatório"
            isValid = false
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tilEmail.error = "Insira um email válido"
            isValid = false
        } else {
            tilEmail.error = null
        }

        if (password.isEmpty()) {
            tilPassword.error = "A senha é obrigatória"
            isValid = false
        } else if (password.length < 6) {
            tilPassword.error = "A senha deve ter pelo menos 6 caracteres"
            isValid = false
        } else {
            tilPassword.error = null
        }
        return isValid
    }
}
