package com.example.dronefleet.data.repository

import com.example.dronefleet.data.local.DroneDao
import com.example.dronefleet.data.model.Drone
import kotlinx.coroutines.flow.Flow
import kotlin.random.Random

class DroneRepository(private val droneDao: DroneDao) {

    val allDrones: Flow<List<Drone>> = droneDao.getAllDronesFlow()

    fun getDroneByIdFlow(id: String): Flow<Drone?> {
        return droneDao.getDroneByIdFlow(id)
    }

    suspend fun getDroneById(id: String): Drone? {
        return droneDao.getDroneById(id)
    }

    suspend fun refreshDrones() {
        val currentDrones = droneDao.getAllDrones()
        if (currentDrones.isEmpty()) {
            // Re-populate if database is empty
            val initialDrones = listOf(
                Drone("GA-001", "Survey Drone", 85, "Flying", "Mysore", 120, 48, System.currentTimeMillis()),
                Drone("GA-002", "Spray Drone", 42, "Idle", "Mandya", 0, 0, System.currentTimeMillis()),
                Drone("GA-003", "Mapping Drone", 18, "Charging", "Bangalore", 0, 0, System.currentTimeMillis()),
                Drone("GA-004", "Inspection Drone", 67, "Flying", "Tumkur", 95, 38, System.currentTimeMillis()),
                Drone("GA-005", "Agriculture Drone", 95, "Idle", "Hassan", 0, 0, System.currentTimeMillis())
            )
            droneDao.insertDrones(initialDrones)
        } else {
            // Simulate changes to drone telemetry
            val updatedDrones = currentDrones.map { drone ->
                val randomBatteryChange = Random.nextInt(-5, 5)
                val newBattery = (drone.battery + randomBatteryChange).coerceIn(0, 100)

                val newStatus = when (drone.status) {
                    "Flying" -> if (newBattery < 10) "Charging" else "Flying"
                    "Idle" -> if (newBattery < 20) "Charging" else if (Random.nextBoolean()) "Flying" else "Idle"
                    "Charging" -> if (newBattery > 95) "Idle" else "Charging"
                    else -> drone.status
                }

                val newAltitude = if (newStatus == "Flying") Random.nextInt(50, 150) else 0
                val newSpeed = if (newStatus == "Flying") Random.nextInt(20, 80) else 0

                drone.copy(
                    battery = newBattery,
                    status = newStatus,
                    altitude = newAltitude,
                    speed = newSpeed,
                    lastUpdated = System.currentTimeMillis()
                )
            }
            droneDao.insertDrones(updatedDrones)
        }
    }
}
