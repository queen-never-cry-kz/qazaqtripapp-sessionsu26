package com.appai.qazaqtrip

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Update
import androidx.room.Delete
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TripDao {

    @Insert
    suspend fun insertTrip(trip: Trip): Long

    @Update
    suspend fun updateTrip(trip: Trip)

    @Delete
    suspend fun deleteTrip(trip: Trip)

    @Query("SELECT * FROM trips ORDER BY id DESC")
    fun getAllTrips(): Flow<List<Trip>>

    @Query("SELECT * FROM trips WHERE id = :id LIMIT 1")
    suspend fun getTripById(id: Int): Trip?

    @Query("SELECT COUNT(*) FROM trips")
    fun getTripCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM trips WHERE completed = 1")
    fun getCompletedTripCount(): Flow<Int>

    @Query("SELECT COALESCE(SUM(totalBudget), 0) FROM trips")
    fun getTotalBudget(): Flow<Long>

    @Query("""
        SELECT * FROM trips
        WHERE title LIKE '%' || :query || '%'
        OR destination LIKE '%' || :query || '%'
        ORDER BY id DESC
    """)
    fun searchTrips(query: String): Flow<List<Trip>>
}