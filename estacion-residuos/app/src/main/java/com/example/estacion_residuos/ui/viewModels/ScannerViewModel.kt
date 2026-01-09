import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class ScannerViewModel : ViewModel() {

    private val _qrResult = MutableLiveData<String?>()
    val qrResult: LiveData<String?> = _qrResult

    private val _hasPermission = MutableLiveData(false)
    val hasPermission: LiveData<Boolean> = _hasPermission

    private var scanned = false

    fun onQrDetected(result: String) {
        if (!scanned) {
            scanned = true
            _qrResult.value = result
        }
    }

    fun onPermissionGranted() {
        _hasPermission.value = true
    }
}
