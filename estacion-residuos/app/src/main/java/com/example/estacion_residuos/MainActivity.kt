package com.example.estacion_residuos

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.estacion_residuos.databinding.ActivityMainBinding
import com.example.estacion_residuos.ui.fragments.home.HomeFragment
import com.example.estacion_residuos.ui.fragments.benefit.BenefitFragment
import com.example.estacion_residuos.ui.fragments.moreOptions.MoreOptionsFragment
import com.example.estacion_residuos.ui.fragments.listScans.ListScansFragment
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
                    R.id.list -> ListScansFragment()
                    R.id.benefit -> BenefitFragment()
                    R.id.moreOptions -> MoreOptionsFragment()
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
