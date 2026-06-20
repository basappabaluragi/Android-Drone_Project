package com.example.dronefleet

import android.app.Application
import com.example.dronefleet.data.local.DroneDatabase
import com.example.dronefleet.data.repository.DroneRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob

class DroneApplication : Application() {

    // Scope for background database operations at application launch
    val applicationScope = CoroutineScope(SupervisorJob())

    // Lazy initialization of Room database and Repository
    val database by lazy { DroneDatabase.getDatabase(this, applicationScope) }
    val repository by lazy { DroneRepository(database.droneDao()) }
}
