package com.example.estacion_residuos

import android.content.Intent
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.estacion_residuos.databinding.ActivityMainBinding
import com.example.estacion_residuos.repository.AuthRepository
import com.example.estacion_residuos.ui.auth.AuthViewModel
import com.example.estacion_residuos.ui.auth.AuthViewModelFactory
import com.example.estacion_residuos.ui.auth.LoginActivity
import com.example.estacion_residuos.ui.auth.SessionState
import com.example.estacion_residuos.ui.scanner.ScannerActivity


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController

    private val authViewModel: AuthViewModel by viewModels {
        val app = application as EstacionReciclajeApplication
        AuthViewModelFactory(AuthRepository())
    }

    //Esto es para refrescar el home al volver del scanner
    private val scannerLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            supportFragmentManager.setFragmentResult(
                "REFRESH_HOME",
                Bundle.EMPTY
            )
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initNavigation()
        observeSession()
    }

    // Navigation
    private fun initNavigation() {
        val navHost = supportFragmentManager
            .findFragmentById(R.id.fragmentContainerView) as NavHostFragment

        navController = navHost.navController

        binding.bottomNavView.setupWithNavController(navController)

        //binding.fabScanner.setOnClickListener {
        //    startActivity(Intent(this, ScannerActivity::class.java))
        //}
        binding.fabScanner.setOnClickListener {
            scannerLauncher.launch(Intent(this, ScannerActivity::class.java))
        }

    }
    // Session handling (LOGOUT)
    private fun observeSession() {
        authViewModel.sessionState.observe(this) { state ->
            if (state is SessionState.LoggedOut) {
                navigateToLogin()
            }
        }
    }

    private fun navigateToLogin() {
        val intent = Intent(this, LoginActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        startActivity(intent)
        finish()
    }
}
