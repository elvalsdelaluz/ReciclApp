package com.example.estacion_residuos.ui.auth
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider

class RegisterActivity : AppCompatActivity() {
   /*
    private lateinit var viewModel: RegisterViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val username = findViewById<EditText>(R.id.etUsername)
        val password = findViewById<EditText>(R.id.etPassword)
        val registerBtn = findViewById<Button>(R.id.btnRegister)

        viewModel = ViewModelProvider(this)[RegisterViewModel::class.java]

        registerBtn.setOnClickListener {
            viewModel.register(
                username.text.toString(),
                password.text.toString()
            )
        }

        viewModel.registerState.observe(this) { state ->
            when (state) {
                is RegisterState.Success -> finish()
                is RegisterState.Error -> showError(state.message)
            }
        }
    }
    */
}
