package com.example.dronefleet.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.dronefleet.data.model.Drone
import com.example.dronefleet.data.repository.DroneRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class DashboardStats(
    val total: Int,
    val flying: Int,
    val idle: Int,
    val charging: Int
)

class DroneListViewModel(private val repository: DroneRepository) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _filterStatus = MutableStateFlow("All") // "All", "Flying", "Idle", "Charging"
    val filterStatus = _filterStatus.asStateFlow()

    private val _sortOrder = MutableStateFlow("HighToLow") // "HighToLow", "LowToHigh"
    val sortOrder = _sortOrder.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing = _isRefreshing.asStateFlow()

    // Combined Flow for filtering search, status, and sorting battery percentage
    val filteredDrones: StateFlow<List<Drone>> = combine(
        repository.allDrones,
        _searchQuery,
        _filterStatus,
        _sortOrder
    ) { drones, query, filter, sort ->
        var result = drones

        // 1. Search Query (Filter by Drone ID, Drone Name, or Location)
        if (query.isNotBlank()) {
            result = result.filter { drone ->
                drone.droneId.contains(query, ignoreCase = true) ||
                drone.droneName.contains(query, ignoreCase = true) ||
                drone.location.contains(query, ignoreCase = true)
            }
        }

        // 2. Status Filter
        if (filter != "All") {
            result = result.filter { drone ->
                drone.status.equals(filter, ignoreCase = true)
            }
        }

        // 3. Sorting
        result = when (sort) {
            "HighToLow" -> result.sortedByDescending { it.battery }
            "LowToHigh" -> result.sortedBy { it.battery }
            else -> result
        }

        result
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Unfiltered Dashboard statistics flow
    val dashboardStats: StateFlow<DashboardStats> = repository.allDrones.map { drones ->
        DashboardStats(
            total = drones.size,
            flying = drones.count { it.status.equals("Flying", ignoreCase = true) },
            idle = drones.count { it.status.equals("Idle", ignoreCase = true) },
            charging = drones.count { it.status.equals("Charging", ignoreCase = true) }
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = DashboardStats(0, 0, 0, 0)
    )

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setFilterStatus(status: String) {
        _filterStatus.value = status
    }

    fun setSortOrder(order: String) {
        _sortOrder.value = order
    }

    fun refresh() {
        viewModelScope.launch {
            _isRefreshing.value = true
            try {
                repository.refreshDrones()
            } catch (e: Exception) {
                // handle error
            } finally {
                _isRefreshing.value = false
            }
        }
    }
}

class DroneListViewModelFactory(private val repository: DroneRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DroneListViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DroneListViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
