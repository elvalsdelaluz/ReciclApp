package com.example.estacion_residuos.ui.signup

import android.content.Intent
import android.os.Bundle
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

    //ACÁ DEBERÍA CHEQUEAR QUE EL USUARIO NO EXISTA, PERO NO HAY UN ENPOINT
    //TAL VEZ ESO LO DEBERÍAMOS GUARDAR EN LA BD LOCAL, SÓLO DIOS LO SABE

    private lateinit var viewModel: AuthViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val username = findViewById<EditText>(R.id.etUsername)
        val password = findViewById<EditText>(R.id.etPassword)
        val registerBtn = findViewById<Button>(R.id.btnRegister)
        val loginText = findViewById<TextView>(R.id.linklogin)
        viewModel = ViewModelProvider(this)[AuthViewModel::class.java]

        registerBtn.setOnClickListener {
            viewModel.signup(
                username.text.toString(),
                password.text.toString()
            )
        }

        viewModel.signupState.observe(this) { state ->
            when (state) {
                is LoginState.Loading ->
                    Toast.makeText(this, "Creando usuario...", Toast.LENGTH_SHORT).show()

                is LoginState.Success -> {
                    SessionManager.saveToken(this, state.accessToken)
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                }
                
                is LoginState.Error ->
                    Toast.makeText(this, "Error: ${state.message}", Toast.LENGTH_SHORT).show()

            }
        }

        loginText.setOnClickListener {
            finish()
        }

    }

}