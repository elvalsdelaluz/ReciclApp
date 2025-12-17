package com.example.estacion_residuos

import ScannerFragment
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.estacion_residuos.databinding.ActivityMainBinding
import com.example.estacion_residuos.ui.auth.LoginActivity
import com.example.estacion_residuos.ui.fragments.HomeFragment
import android.content.Intent
import com.example.estacion_residuos.data.session.SessionManager
import com.example.estacion_residuos.ui.fragments.ranking.RankingFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            replaceFragment(HomeFragment())
        }

        binding.bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.home -> {
                    replaceFragment(HomeFragment())
                    true
                }
                R.id.scan_code -> {
                    replaceFragment(ScannerFragment())
                    true
                }
                R.id.logout -> {
                    SessionManager.clearSession(this)
                    val intent = Intent(this, LoginActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    true
                }
                R.id.title_scans -> {
                    replaceFragment(RankingFragment())
                    true
                }
                else -> false
            }
        }

    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.frame_layout, fragment)
            .commit()
    }
}
