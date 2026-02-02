package com.example.estacion_residuos.ui.fragments.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.estacion_residuos.data.local.dto.ScanPendiente
import com.example.estacion_residuos.repository.BosqueRepository
import com.example.estacion_residuos.repository.QuizRepository
import kotlinx.coroutines.launch

class HomeViewModelFactory(
    private val bosqueRepository: BosqueRepository,
    private val quizRepository: QuizRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            return HomeViewModel(bosqueRepository, quizRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel")
    }
}

class HomeViewModel(
    private val bosqueRepo: BosqueRepository,
    private val quizRepo: QuizRepository
) : ViewModel() {

    private val _estadoBosque = MutableLiveData<Int>()
    val estadoBosque: LiveData<Int> = _estadoBosque

    private val _bosqueClickeable = MutableLiveData<Boolean>()
    val bosqueClickeable: LiveData<Boolean> = _bosqueClickeable


    private val _navegarAPregunta = MutableLiveData<NavegacionQuiz?>()
    val navegarAPregunta: LiveData<NavegacionQuiz?> = _navegarAPregunta
    private var scanPendiente: ScanPendiente? = null  //Pregunta pendiente



    fun cargarEstado(userId: Int) {
        viewModelScope.launch {
            val estado = bosqueRepo.obtenerEstado(userId)
            _estadoBosque.value = estado

            scanPendiente = quizRepo.obtenerScanPendiente(userId)

            _bosqueClickeable.value =
                scanPendiente != null && estado < BosqueRepository.ESTADO_FINAL
        }
    }

    fun onBosqueClick() {
        scanPendiente?.let {
            _navegarAPregunta.value = NavegacionQuiz(scanId=it.scanId, tipoResiduo=it.tipoResiduo)
        }
    }
    fun onNavegacionConsumida() {
        _navegarAPregunta.value = null
    }
}
