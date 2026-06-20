package com.example.dronefleet.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "drones")
data class Drone(
    @PrimaryKey
    val droneId: String,
    val droneName: String,
    val battery: Int,
    val status: String, // "Flying", "Idle", "Charging"
    val location: String,
    val altitude: Int = 120, // dummy default in meters
    val speed: Int = 45,     // dummy default in km/h
    val lastUpdated: Long = System.currentTimeMillis() // timestamp for last updated time
)
