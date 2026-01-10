package com.example.estacion_residuos.ui.scanner

import ScannerViewModel
import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.annotation.OptIn
import androidx.appcompat.app.AlertDialog.*
import androidx.appcompat.app.AppCompatActivity
import androidx.camera.core.*
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.content.ContextCompat
import com.example.estacion_residuos.data.models.TipoResiduo
import com.example.estacion_residuos.databinding.ActivityScannerBinding
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.common.InputImage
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
        viewModel.hasPermission.observe(this) { granted ->
            if (granted) {
                startCamera()
            }
        }

            viewModel.qrResult.observe(this) { result ->
                result ?: return@observe

                val tipoDetectado = extractTipoResiduo(result)

                if (tipoDetectado == null) {
                    Toast.makeText(this, "QR inválido", Toast.LENGTH_SHORT).show()
                    finish() // vuelve al Home
                    return@observe
                }

                Builder(this)
                    .setTitle("Confirmar material")
                    .setMessage("Se detectó: $tipoDetectado\n¿Es correcto?")
                    .setCancelable(false)
                    .setPositiveButton("Sí") { _, _ ->
                        // QR válido → volver al Home
                        finish()
                    }
                    .setNegativeButton("No") { _, _ ->
                        // Abrir carga manual
                        val intent = Intent(this, ManualResiduoActivity::class.java)
                        intent.putExtra("QR_RAW", result)
                        startActivity(intent)
                        finish()
                    }
                    .show()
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

    private fun extractTipoResiduo(qrValue: String): TipoResiduo? {
        return TipoResiduo.entries.firstOrNull { tipo ->
            qrValue.contains(tipo.name, ignoreCase = true) ||
                    qrValue.contains(tipo.toString(), ignoreCase = true)
        }
    }

}
