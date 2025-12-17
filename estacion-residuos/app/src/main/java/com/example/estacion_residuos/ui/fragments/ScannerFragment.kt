import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.estacion_residuos.R
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.OptIn
import androidx.camera.core.CameraSelector
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.content.ContextCompat
import androidx.fragment.app.viewModels
import com.example.estacion_residuos.databinding.FragmentScannerBinding
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.common.InputImage
class ScannerFragment : Fragment(R.layout.fragment_scanner) {

    private var _binding: FragmentScannerBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ScannerViewModel by viewModels()
    val barcodeScanner = BarcodeScanning.getClient()

    private val requestCameraPermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) {
                viewModel.onPermissionGranted()
            } else {
                showPermissionCard("Debes aceptar el permiso para continuar")
            }
        }

    private fun hasCameraPermission(): Boolean =
        ContextCompat.checkSelfPermission(
            requireContext(),
            Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentScannerBinding.bind(view)

        observeViewModel()

        if (hasCameraPermission()) {
            viewModel.onPermissionGranted()
        } else {
            showPermissionCard("Por favor, permite a la app acceder a la cámara")
        }

        binding.buttonPermissions.setOnClickListener {
            requestCameraPermission.launch(Manifest.permission.CAMERA)
        }
    }

    private fun observeViewModel() {
        viewModel.hasPermission.observe(viewLifecycleOwner) { granted ->
            if (granted) {
                showCamera()
                startCamera()
            }
        }

        viewModel.qrResult.observe(viewLifecycleOwner) { result ->
            binding.resultText.text = result
        }
    }
    private fun startCamera() {
        val cameraProviderFuture =
            ProcessCameraProvider.getInstance(requireContext())

        cameraProviderFuture.addListener({
            val cameraProvider = cameraProviderFuture.get()

            val preview = Preview.Builder().build().also {
                it.setSurfaceProvider(binding.cameraPreview.surfaceProvider)
            }

            val imageAnalyzer = ImageAnalysis.Builder()
                .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                .build()
                .also {
                    /*
                    it.setAnalyzer(
                        ContextCompat.getMainExecutor(requireContext())
                    ) { imageProxy ->
                        processImage(imageProxy)
                    }*/
                    it.setAnalyzer(viewModel.cameraExecutor) { imageProxy ->
                        processImage(imageProxy)
                    }

                }

            cameraProvider.unbindAll()
            cameraProvider.bindToLifecycle(
                viewLifecycleOwner,
                CameraSelector.DEFAULT_BACK_CAMERA,
                preview,
                imageAnalyzer
            )

        }, ContextCompat.getMainExecutor(requireContext()))
    }

    @OptIn(ExperimentalGetImage::class)
    private fun processImage(imageProxy: ImageProxy) {
        val mediaImage = imageProxy.image ?: return imageProxy.close()

        val inputImage = InputImage.fromMediaImage(
            mediaImage,
            imageProxy.imageInfo.rotationDegrees
        )

        BarcodeScanning.getClient()
            .process(inputImage)
            .addOnSuccessListener { codes ->
                codes.firstOrNull()?.displayValue?.let {
                    viewModel.onQrDetected(it)
                }
            }
            .addOnCompleteListener {
                imageProxy.close()
            }
    }
    // ---------------------------------------------------
    // UI HELPERS
    // ---------------------------------------------------
    private fun showCamera() {
        binding.cardPermission.visibility = View.GONE
        binding.cameraPreview.visibility = View.VISIBLE
        binding.resultText.visibility = View.VISIBLE
    }

    private fun showPermissionCard(message: String) {
        binding.cardPermission.visibility = View.VISIBLE
        binding.cameraPreview.visibility = View.GONE
        binding.resultText.visibility = View.GONE
        binding.textDescription.text = message
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}