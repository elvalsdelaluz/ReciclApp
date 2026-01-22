package com.example.estacion_residuos.ui.scanner

import android.net.Uri
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import androidx.lifecycle.lifecycleScope
import com.example.estacion_residuos.R
import com.example.estacion_residuos.data.models.ReporteResiduo
import com.example.estacion_residuos.data.models.TipoResiduo
import com.example.estacion_residuos.repository.ReporteResiduoRepository
import kotlinx.coroutines.launch
import java.io.File
class ManualResiduoActivity : AppCompatActivity() {

    private lateinit var imageUri: Uri
    private var hasImage = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_manual_residuo)

        val spinner = findViewById<Spinner>(R.id.spinnerTipo)
        val btnConfirmar = findViewById<Button>(R.id.btnConfirmar)
        val btnBack = findViewById<Button>(R.id.btnBack)
        val btnFoto = findViewById<FrameLayout>(R.id.btnFoto)
        val etComentarios = findViewById<EditText>(R.id.etComentarios)

        // Spinner con tipos de residuos
        spinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            TipoResiduo.entries
        ).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }

        // Tomar foto
        btnFoto.setOnClickListener {
            try {
                imageUri = createImageUri()
                takePicture.launch(imageUri)
            } catch (e: Exception) {
                Toast.makeText(this, "Error al abrir la cámara", Toast.LENGTH_SHORT).show()
                e.printStackTrace()
            }
        }

        // Reportar
        btnConfirmar.setOnClickListener {

            val reporte = ReporteResiduo(
                categoriaSugerida = spinner.selectedItem as TipoResiduo,
                comentario = etComentarios.text.toString(),
                imageUri = imageUri
            )

            val repository = ReporteResiduoRepository(this)

            lifecycleScope.launch {

                val result = true//repository.enviarReporte(reporte)

                if (result) {/*.isSuccess iría con la llamada a la api*/
                    Toast.makeText(
                        this@ManualResiduoActivity,
                        "Reporte enviado correctamente",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                } else {
                    Toast.makeText(
                        this@ManualResiduoActivity,
                        "Error al enviar reporte",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        btnBack.setOnClickListener { finish() }
    }

    private val takePicture =
        registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
            if (success) {
                hasImage = true
                findViewById<ImageView>(R.id.imgPreview)
                    .setImageURI(imageUri)
            }
        }

    private fun createImageUri(): Uri {
        val imageFile = File(filesDir, "residuo_${System.currentTimeMillis()}.jpg")
        return FileProvider.getUriForFile(
            this,
            "${packageName}.fileprovider",
            imageFile
        )
    }
}
