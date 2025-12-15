package com.example.estacion_residuos.ui.auth

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider

class LoginActivity : AppCompatActivity() {

    private lateinit var viewModel: LoginViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val usernameInput = findViewById<EditText>(R.id.etUsername)
        val passwordInput = findViewById<EditText>(R.id.etPassword)
        val loginButton = findViewById<Button>(R.id.btnLogin)

        viewModel = ViewModelProvider(this)[LoginViewModel::class.java]

        loginButton.setOnClickListener {
            viewModel.login(
                usernameInput.text.toString(),
                passwordInput.text.toString()
            )
        }

        viewModel.loginState.observe(this) { state ->
            when (state) {
                is LoginState.Loading -> showLoading()
                is LoginState.Success -> navigateToHome()
                is LoginState.Error -> showError(state.message)
            }
        }
    }
}
