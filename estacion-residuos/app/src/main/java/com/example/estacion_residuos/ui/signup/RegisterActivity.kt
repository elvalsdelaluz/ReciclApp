package com.example.estacion_residuos.ui.signup

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import android.widget.*
import androidx.lifecycle.ViewModelProvider
import com.example.estacion_residuos.MainActivity
import com.example.estacion_residuos.R
import com.example.estacion_residuos.data.session.SessionManager
import com.example.estacion_residuos.ui.auth.AuthViewModel
import com.example.estacion_residuos.ui.auth.LoginActivity
import com.example.estacion_residuos.ui.auth.LoginState

class RegisterActivity : AppCompatActivity() {
    //Variable para mantener los datos de UI
    private lateinit var viewModel: AuthViewModel
    //Variables de mi UI
    private lateinit var username: EditText
    private lateinit var password: EditText
    private lateinit var btnRegister: Button
    private lateinit var linkLogin: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)
        initComponents()
        initViewModel()
        initListeners()
        observeViewModel()

    }

    private fun initComponents() {
        username = findViewById<EditText>(R.id.etUsername)
        password = findViewById<EditText>(R.id.etPassword)
        btnRegister = findViewById<Button>(R.id.btnRegister)
        linkLogin = findViewById<TextView>(R.id.linklogin)
    }

    private fun initViewModel() {
        viewModel = ViewModelProvider(this)[AuthViewModel::class.java]
    }

    private fun initListeners() {
        btnRegister.setOnClickListener {
            viewModel.signup(
                username.text.toString(),
                password.text.toString()
            )
        }
        linkLogin.setOnClickListener {
            finish()
        }
    }

    private fun observeViewModel() {
        viewModel.signupState.observe(this) { state ->
            when (state) {
                is LoginState.Loading -> showLoading()
                is LoginState.Success -> handleLoginSuccess(state)
                is LoginState.Error -> showFieldError(state.message)
            }
        }
    }

    private fun showLoading() {
        Toast.makeText(this, "Creando usuario...", Toast.LENGTH_SHORT).show()
    }
    private fun handleLoginSuccess(state: LoginState.Success) {
        SessionManager.saveToken(this, state.accessToken)
        navigateToHome()
    }

    private fun navigateToHome() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    private fun showFieldError(message: String) {
        Toast.makeText(this, "Error: ${message}", Toast.LENGTH_SHORT).show()
    }






}