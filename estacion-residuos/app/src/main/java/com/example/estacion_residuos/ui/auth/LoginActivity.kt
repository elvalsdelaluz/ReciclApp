package com.example.estacion_residuos.ui.auth

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.estacion_residuos.R
import android.content.Intent
import com.example.estacion_residuos.MainActivity
import com.example.estacion_residuos.data.session.SessionManager


class LoginActivity : AppCompatActivity() {
    private lateinit var viewModel: AuthViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val usernameInput = findViewById<EditText>(R.id.etUsername)
        val passwordInput = findViewById<EditText>(R.id.etPassword)
        val loginButton = findViewById<Button>(R.id.btnLogin)

        viewModel = ViewModelProvider(this)[AuthViewModel::class.java]


        loginButton.setOnClickListener {
            viewModel.login(
                usernameInput.text.toString(),
                passwordInput.text.toString()
            )
        }

        viewModel.loginState.observe(this) { state ->
            when (state) {
                is LoginState.Loading -> Toast.makeText(this, "Cargando...", Toast.LENGTH_SHORT).show()
                is LoginState.Success -> {
                    //Me guardo el token
                    SessionManager.saveToken(this, state.accessToken)
                    //Cambio de pantalla
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                }
                is LoginState.Error -> Toast.makeText(this, "Error: ${state.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
    /* Permite skippear loggin y testear resto de funcionalidades
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val SKIP_LOGIN = true // solo para desarrollo

        if (SKIP_LOGIN) {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
            return
        }

        setContentView(R.layout.activity_login)
    }
    */
    private fun showLoading() {
        // Por ejemplo, mostrar un ProgressBar
    }

    private fun navigateToHome() {
        // Navegar a otra Activity
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

}
