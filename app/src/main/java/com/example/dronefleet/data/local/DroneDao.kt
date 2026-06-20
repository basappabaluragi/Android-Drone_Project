package com.example.dronefleet.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.dronefleet.data.model.Drone
import kotlinx.coroutines.flow.Flow

@Dao
interface DroneDao {
    @Query("SELECT * FROM drones")
    fun getAllDronesFlow(): Flow<List<Drone>>

    @Query("SELECT * FROM drones")
    suspend fun getAllDrones(): List<Drone>

    @Query("SELECT * FROM drones WHERE droneId = :id")
    fun getDroneByIdFlow(id: String): Flow<Drone?>

    @Query("SELECT * FROM drones WHERE droneId = :id")
    suspend fun getDroneById(id: String): Drone?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDrones(drones: List<Drone>)

    @Query("DELETE FROM drones")
    suspend fun clearAllDrones()
}
