package com.example.dronefleet.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.dronefleet.data.model.Drone
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [Drone::class], version = 1, exportSchema = false)
abstract class DroneDatabase : RoomDatabase() {

    abstract fun droneDao(): DroneDao

    companion object {
        @Volatile
        private var INSTANCE: DroneDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): DroneDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DroneDatabase::class.java,
                    "drone_database"
                )
                .addCallback(DroneDatabaseCallback(scope))
                .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class DroneDatabaseCallback(
        private val scope: CoroutineScope
    ) : RoomDatabase.Callback() {

        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                scope.launch(Dispatchers.IO) {
                    populateDatabase(database.droneDao())
                }
            }
        }

        suspend fun populateDatabase(droneDao: DroneDao) {
            val initialDrones = listOf(
                Drone("GA-001", "Survey Drone", 85, "Flying", "Mysore", 120, 48, System.currentTimeMillis()),
                Drone("GA-002", "Spray Drone", 42, "Idle", "Mandya", 0, 0, System.currentTimeMillis()),
                Drone("GA-003", "Mapping Drone", 18, "Charging", "Bangalore", 0, 0, System.currentTimeMillis()),
                Drone("GA-004", "Inspection Drone", 67, "Flying", "Tumkur", 95, 38, System.currentTimeMillis()),
                Drone("GA-005", "Agriculture Drone", 95, "Idle", "Hassan", 0, 0, System.currentTimeMillis())
            )
            droneDao.insertDrones(initialDrones)
        }
    }
}
