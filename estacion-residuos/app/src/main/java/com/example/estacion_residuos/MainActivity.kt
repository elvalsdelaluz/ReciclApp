package com.example.estacion_residuos

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.estacion_residuos.data.session.SessionManager
import com.example.estacion_residuos.databinding.ActivityMainBinding
import com.example.estacion_residuos.ui.auth.LoginActivity
import com.example.estacion_residuos.ui.fragments.HomeFragment
import com.example.estacion_residuos.ui.fragments.ProfileFragment
import com.example.estacion_residuos.ui.fragments.SettingsFragment
import com.example.estacion_residuos.ui.fragments.ranking.RankingFragment
import com.example.estacion_residuos.ui.scanner.ScannerActivity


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
                val fragment = when (item.itemId) {
                    R.id.home -> HomeFragment()
                    R.id.list -> RankingFragment()
                    R.id.profile -> ProfileFragment()
                    R.id.settings -> SettingsFragment()
                    else -> null
                }
                fragment?.let {
                    replaceFragment(it)
                    true
                } ?: false
            }

            binding.fabScan.setOnClickListener {
                startActivity(Intent(this, ScannerActivity::class.java))
            }
        }

    private fun replaceFragment(fragment: Fragment){
        supportFragmentManager.beginTransaction()
            .replace(R.id.frame_layout, fragment)
            .commit()
    }
}
