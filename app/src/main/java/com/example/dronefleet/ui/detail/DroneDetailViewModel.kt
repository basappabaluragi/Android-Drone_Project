package com.example.dronefleet.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.dronefleet.data.model.Drone
import com.example.dronefleet.data.repository.DroneRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn

@OptIn(ExperimentalCoroutinesApi::class)
class DroneDetailViewModel(private val repository: DroneRepository) : ViewModel() {

    private val _droneId = MutableStateFlow("")

    // Expose the drone details reactively as its ID changes
    val drone: StateFlow<Drone?> = _droneId.flatMapLatest { id ->
        repository.getDroneByIdFlow(id)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    fun loadDrone(id: String) {
        _droneId.value = id
    }
}

class DroneDetailViewModelFactory(private val repository: DroneRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DroneDetailViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DroneDetailViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
