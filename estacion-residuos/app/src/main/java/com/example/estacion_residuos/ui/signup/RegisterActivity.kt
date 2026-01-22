package com.example.estacion_residuos.ui.signup

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import android.widget.*
import androidx.core.widget.doAfterTextChanged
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
    //Variables de la UI para ocultar/mostrar la contraseña
    private lateinit var ivTogglePassword: ImageView
    private var isPasswordVisible = false
    //Variables para las validaciones
    private lateinit var tvUsernameError: TextView
    private lateinit var tvPasswordError: TextView
    private lateinit var tvRegisterError: TextView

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
        ivTogglePassword = findViewById(R.id.ivTogglePassword)
        tvUsernameError = findViewById(R.id.tvUsernameError)
        tvPasswordError = findViewById(R.id.tvPasswordError)
        tvRegisterError = findViewById<TextView>(R.id.tvRegisterError)
    }

    private fun initViewModel() {
        viewModel = ViewModelProvider(this)[AuthViewModel::class.java]
    }

    private fun initListeners() {
        username.doAfterTextChanged {
            clearInputError(username,tvUsernameError)
            hideError(tvRegisterError)
        }

        password.doAfterTextChanged {
            clearInputError(password,tvPasswordError)
            hideError(tvRegisterError)
        }

        btnRegister.setOnClickListener {
            clearFieldErrors()

            if (isFormValid()) {
            viewModel.signup(
                username.text.toString(),
                password.text.toString()
            )
                }
        }

        linkLogin.setOnClickListener {
            finish()
        }

        ivTogglePassword.setOnClickListener {
            isPasswordVisible = !isPasswordVisible

            if (isPasswordVisible) {
                password.inputType =
                    InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                ivTogglePassword.setImageResource(R.drawable.ic_eye_open)
            } else {
                password.inputType =
                    InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                ivTogglePassword.setImageResource(R.drawable.ic_eye_closed)
            }

            password.setSelection(password.text.length)
        }
    }

    private fun isFormValid(): Boolean {
        var isValid = true

        if (username.text.isBlank()) {
            showInputError(
                username,
                tvUsernameError,
                "El usuario no puede estar vacío"
            )
            isValid = false
        }

        if (password.text.isBlank()) {
            showInputError(
                password,
                tvPasswordError,
                "La contraseña no puede estar vacía"
            )
            isValid = false
        }

        return isValid
    }

    private fun observeViewModel() {
        viewModel.signupState.observe(this) { state ->
            when (state) {
                is LoginState.Loading -> showLoading()
                is LoginState.Success -> handleLoginSuccess(state)
                is LoginState.Error -> showFieldError(tvRegisterError, state.message)
            }
        }
    }

    private fun showLoading() {
        Toast.makeText(this, "Creando usuario...", Toast.LENGTH_SHORT).show()
    }
    private fun handleLoginSuccess(state: LoginState.Success) {
        SessionManager.saveToken(this, state.accessToken, state.refreshToken)
        navigateToHome()
    }

    private fun navigateToHome() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    private fun showFieldError(errorView: TextView, message: String) {
        errorView.text = message
        errorView.visibility = View.VISIBLE
    }

    private fun hideError(errorView: TextView) {
        errorView.visibility = View.GONE
    }

    private fun clearFieldErrors() {
        hideError(tvUsernameError)
        hideError(tvPasswordError)
    }

    private fun showInputError(
        editText: EditText,
        errorView: TextView,
        message: String
    ) {
        editText.setBackgroundResource(R.drawable.bg_input_error)
        errorView.text = message
        errorView.visibility = View.VISIBLE
    }

    private fun clearInputError(
        editText: EditText,
        errorView: TextView
    ) {
        editText.setBackgroundResource(R.drawable.bg_input_normal)
        errorView.visibility = View.GONE
    }

}