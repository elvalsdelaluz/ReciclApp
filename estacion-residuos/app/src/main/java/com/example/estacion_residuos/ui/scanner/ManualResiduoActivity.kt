package com.example.estacion_residuos.ui.scanner

import android.net.Uri
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ImageView
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import com.example.estacion_residuos.R
import com.example.estacion_residuos.data.models.TipoResiduo
import java.io.File
class ManualResiduoActivity : AppCompatActivity() {

    private lateinit var imageUri: Uri



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_manual_residuo)

        val spinner = findViewById<Spinner>(R.id.spinnerTipo)
        val btnConfirmar = findViewById<Button>(R.id.btnConfirmar)

        spinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            TipoResiduo.entries.toTypedArray()
        ).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }

        btnConfirmar.setOnClickListener {
            val tipoSeleccionado = spinner.selectedItem as TipoResiduo

            Toast.makeText(
                this,
                "Residuo registrado como $tipoSeleccionado",
                Toast.LENGTH_SHORT
            ).show()
            finish() // vuelve al Home
        }
        val btnBack = findViewById<Button>(R.id.btnBack)

        btnBack.setOnClickListener {
            finish() // vuelve al Activity anterior
        }
    }
    private val takePicture =
        registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
            if (success) {
                findViewById<ImageView>(R.id.imgPreview)
                    .setImageURI(imageUri)
            }
        }
    private fun createImageUri(): Uri {
        val imageFile = File(filesDir,"residuo_${System.currentTimeMillis()}.jpg")
        return FileProvider.getUriForFile(this, "${packageName}.fileprovider", imageFile)
    }

}
