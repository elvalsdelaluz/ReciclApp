package com.example.estacion_residuos.ui.scanner

import com.example.estacion_residuos.ui.viewModels.ScannerViewModel
import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.annotation.OptIn
import android.widget.TextView
import android.widget.ScrollView
import androidx.appcompat.app.AlertDialog.*
import androidx.appcompat.app.AlertDialog

import androidx.appcompat.app.AppCompatActivity
import androidx.camera.core.*
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.content.ContextCompat
import com.example.estacion_residuos.data.models.TipoResiduo
import com.example.estacion_residuos.databinding.ActivityScannerBinding
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.common.InputImage
import org.json.JSONObject
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class ScannerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityScannerBinding
    private val viewModel: ScannerViewModel by viewModels()
    private lateinit var cameraExecutor: ExecutorService

    // -------------------------
    // PERMISOS
    // -------------------------
    private val requestCameraPermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) {
                viewModel.onPermissionGranted()
            } else {
                showPermissionMessage("Debes aceptar el permiso para continuar")
            }
        }

    private fun hasCameraPermission(): Boolean =
        ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED

    // -------------------------
    // LIFECYCLE
    // -------------------------
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityScannerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        cameraExecutor = Executors.newSingleThreadExecutor()

        observeViewModel()

        if (hasCameraPermission()) {
            viewModel.onPermissionGranted()
        } else {
            requestCameraPermission.launch(Manifest.permission.CAMERA)
        }

        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        cameraExecutor.shutdown()
    }

    // -------------------------
    // VIEWMODEL
    // -------------------------
    private fun observeViewModel() {
        // Permiso cámara
        viewModel.hasPermission.observe(this) { granted ->
            if (granted) startCamera() }

        // Resultado del QR
        viewModel.qrResult.observe(this) { qrRaw ->
            qrRaw ?: return@observe

            try {
                // Parseo directo del JSON (sin helpers)
                val json = JSONObject(qrRaw)

                val idResiduo = json.getString("ID Residuo")
                val tipoResiduo = json.getString("Tipo Residuo")

                Builder(this)
                    .setTitle("Confirmar material")
                    .setMessage("Se detectó: $tipoResiduo\n¿Es correcto?")
                    .setCancelable(false)
                    .setPositiveButton("Sí") { _, _ ->
                        viewModel.reclamarResiduo(idResiduo)
                    }
                    .setNegativeButton("No") { _, _ ->
                        finish() // vuelve al Home o flujo anterior
                    }
                    .show()

            } catch (e: Exception) {
                Toast.makeText(
                    this,
                    "QR inválido",
                    Toast.LENGTH_SHORT
                ).show()
                finish()
            }
        }

        // Resultado del POST
        viewModel.reclamoExitoso.observe(this) { ok ->
            Toast.makeText(
                this,
                if (ok) "Residuo registrado correctamente"
                else "Error al registrar el residuo",
                Toast.LENGTH_SHORT
            ).show()
            finish()
        }

        viewModel.error.observe(this) { msg ->
            msg ?: return@observe
            Log.d("error", msg)
            Toast.makeText(
                this,
                "ERROR: $msg",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    // -------------------------
    // CAMERA
    // -------------------------
    private fun startCamera() {
        val cameraProviderFuture = ProcessCameraProvider.getInstance(this)

        cameraProviderFuture.addListener({
            val cameraProvider = cameraProviderFuture.get()

            val preview = Preview.Builder().build().also {
                it.setSurfaceProvider(binding.previewView.surfaceProvider)
            }

            val analyzer = ImageAnalysis.Builder()
                .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                .build()
                .also {
                    it.setAnalyzer(cameraExecutor) { imageProxy ->
                        processImage(imageProxy)
                    }
                }

            cameraProvider.unbindAll()
            cameraProvider.bindToLifecycle(
                this,
                CameraSelector.DEFAULT_BACK_CAMERA,
                preview,
                analyzer
            )

        }, ContextCompat.getMainExecutor(this))
    }

    @OptIn(ExperimentalGetImage::class)
    private fun processImage(imageProxy: ImageProxy) {
        val mediaImage = imageProxy.image ?: return imageProxy.close()

        val image = InputImage.fromMediaImage(
            mediaImage,
            imageProxy.imageInfo.rotationDegrees
        )

        BarcodeScanning.getClient()
            .process(image)
            .addOnSuccessListener { codes ->
                codes.firstOrNull()?.displayValue?.let {
                    viewModel.onQrDetected(it)
                }
            }
            .addOnCompleteListener {
                imageProxy.close()
            }
    }

    // -------------------------
    // UI HELPERS
    // -------------------------
    private fun showPermissionMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}
