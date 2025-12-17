package com.example.estacion_residuos.ui.signup

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.*
import com.example.estacion_residuos.R
import com.example.estacion_residuos.ui.auth.LoginActivity

class RegisterActivity : AppCompatActivity() {

    //ACÁ DEBERÍA CHEQUEAR QUE EL USUARIO NO EXISTA, PERO NO HAY UN ENPOINT
    //TAL VEZ ESO LO DEBERÍAMOS GUARDAR EN LA BD LOCAL, SÓLO DIOS LO SABE

    private lateinit var viewModel: RegisterViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val username = findViewById<EditText>(R.id.etUsername)
        val password = findViewById<EditText>(R.id.etPassword)
        val registerBtn = findViewById<Button>(R.id.btnRegister)
        val loginText = findViewById<TextView>(R.id.linklogin)

        /*
        viewModel = ViewModelProvider(this)[RegisterViewModel::class.java]

        registerBtn.setOnClickListener {
            viewModel.signup(
                username.text.toString(),
                password.text.toString()
            )
        }
         */

        loginText.setOnClickListener {
            finish()
        }

        /*
        viewModel.registerState.observe(this) { state ->
            when (state) {
                is RegisterState.Success -> finish()
                is RegisterState.Error -> showError(state.message)
            }
        }
        */
    }

}