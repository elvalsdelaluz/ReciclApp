package com.example.estacion_residuos.ui.maps

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.estacion_residuos.R

class RecyclingMapActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recycling_map)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, RecyclingMapFragment())
                .commit()
        }
    }
}
