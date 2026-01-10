package com.example.estacion_residuos.ui.auth

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.estacion_residuos.R
import android.content.Intent
import android.widget.TextView
import com.example.estacion_residuos.MainActivity
import com.example.estacion_residuos.data.session.SessionManager
import com.example.estacion_residuos.ui.signup.RegisterActivity

class LoginActivity : AppCompatActivity() {
    //Variable para mantener los datos de UI
    private lateinit var viewModel: AuthViewModel
    //Variables de mi UI
    private lateinit var username: EditText
    private lateinit var password: EditText
    private lateinit var btnLogin: Button
    private lateinit var linkRegister: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        initComponents()
        initViewModel()
        initListeners()
        observeViewModel()
    }


    private fun initComponents() {
        username = findViewById<EditText>(R.id.etUsername)
        password = findViewById<EditText>(R.id.etPassword)
        btnLogin = findViewById<Button>(R.id.btnLogin)
        linkRegister = findViewById<TextView>(R.id.linksignup)
    }

    private fun initViewModel() {
        viewModel = ViewModelProvider(this)[AuthViewModel::class.java]
    }

    private fun initListeners() {
        btnLogin.setOnClickListener {
            viewModel.login(
                username.text.toString(),
                password.text.toString()
            )
        }
        linkRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
    private fun observeViewModel() {
        viewModel.loginState.observe(this) { state ->
            when (state) {
                is LoginState.Loading -> showLoading()
                is LoginState.Success -> handleLoginSuccess(state)
                is LoginState.Error -> showError(state.message)
            }
        }
    }

    private fun handleLoginSuccess(state: LoginState.Success) {
        SessionManager.saveToken(this, state.accessToken)
        navigateToHome()
    }

    private fun navigateToHome() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    private fun showLoading() {
        Toast.makeText(this, "Cargando...", Toast.LENGTH_SHORT).show()
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }


}
