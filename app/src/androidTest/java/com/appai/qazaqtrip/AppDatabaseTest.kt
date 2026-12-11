package com.appai.qazaqtrip

import android.content.Context
import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AppDatabaseTest {

    private lateinit var database: AppDatabase

    private lateinit var tripDao: TripDao

    @Before
    fun setup() {

        val context: Context =
            InstrumentationRegistry
                .getInstrumentation()
                .targetContext

        database = Room.inMemoryDatabaseBuilder(
            context,
            AppDatabase::class.java
        ).build()

        tripDao = database.tripDao()
    }

    @After
    fun closeDatabase() {

        database.close()
    }

    private fun createTestTrip(): Trip {

        return Trip(
            title = "Көлсайға саяхат",
            destination = "Көлсай көлдері",
            date = "20.12.2026",
            people = 2,
            days = 3,
            transport = 15000L,
            hotel = 8000L,
            food = 4000L,
            extra = 5000L,
            totalBudget = 91000L,
            completed = false
        )
    }

    @Test
    fun insertTrip_savesTripToDatabase() {

        runBlocking {

            val trip = createTestTrip()

            val id = tripDao.insertTrip(trip)

            assertTrue(id > 0)

            val savedTrip = tripDao.getTripById(
                id.toInt()
            )

            assertNotNull(savedTrip)

            assertEquals(
                trip.title,
                savedTrip?.title
            )

            assertEquals(
                trip.totalBudget,
                savedTrip?.totalBudget
            )
        }
    }

    @Test
    fun getAllTrips_returnsSavedTrips() {

        runBlocking {

            tripDao.insertTrip(createTestTrip())

            tripDao.insertTrip(
                createTestTrip().copy(
                    title = "Шарынға саяхат",
                    destination = "Шарын шатқалы"
                )
            )

            val trips = tripDao.getAllTrips().first()

            assertEquals(2, trips.size)
        }
    }

    @Test
    fun updateTrip_changesSavedData() {

        runBlocking {

            val trip = createTestTrip()

            val id = tripDao.insertTrip(trip).toInt()

            val updatedTrip = trip.copy(
                id = id,
                title = "Жаңартылған саяхат",
                people = 4,
                totalBudget = 177000L
            )

            tripDao.updateTrip(updatedTrip)

            val result = tripDao.getTripById(id)

            assertEquals(
                "Жаңартылған саяхат",
                result?.title
            )

            assertEquals(4, result?.people)

            assertEquals(
                177000L,
                result?.totalBudget
            )
        }
    }

    @Test
    fun deleteTrip_removesTripFromDatabase() {

        runBlocking {

            val trip = createTestTrip()

            val id = tripDao.insertTrip(trip).toInt()

            tripDao.deleteTrip(
                trip.copy(id = id)
            )

            val result = tripDao.getTripById(id)

            assertNull(result)

            assertTrue(
                tripDao.getAllTrips().first().isEmpty()
            )
        }
    }

    @Test
    fun completeTrip_updatesCompletedStatus() {

        runBlocking {

            val trip = createTestTrip()

            val id = tripDao.insertTrip(trip).toInt()

            tripDao.updateTrip(
                trip.copy(
                    id = id,
                    completed = true
                )
            )

            val result = tripDao.getTripById(id)

            assertTrue(result?.completed == true)
        }
    }

    @Test
    fun getTripCount_returnsCorrectCount() {

        runBlocking {

            tripDao.insertTrip(createTestTrip())

            tripDao.insertTrip(createTestTrip())

            val count = tripDao.getTripCount().first()

            assertEquals(2, count)
        }
    }

    @Test
    fun getCompletedTripCount_returnsCorrectCount() {

        runBlocking {

            tripDao.insertTrip(createTestTrip())

            tripDao.insertTrip(
                createTestTrip().copy(
                    completed = true
                )
            )

            val count = tripDao
                .getCompletedTripCount()
                .first()

            assertEquals(1, count)
        }
    }

    @Test
    fun getTotalBudget_returnsCorrectSum() {

        runBlocking {

            tripDao.insertTrip(
                createTestTrip().copy(
                    totalBudget = 91000L
                )
            )

            tripDao.insertTrip(
                createTestTrip().copy(
                    totalBudget = 65000L
                )
            )

            val total = tripDao.getTotalBudget().first()

            assertEquals(156000L, total)
        }
    }

    @Test
    fun searchTrips_returnsMatchingTrips() {

        runBlocking {

            tripDao.insertTrip(createTestTrip())

            tripDao.insertTrip(
                createTestTrip().copy(
                    title = "Бурабайға саяхат",
                    destination = "Бурабай"
                )
            )

            val result = tripDao
                .searchTrips("Көлсай")
                .first()

            assertEquals(1, result.size)

            assertEquals(
                "Көлсайға саяхат",
                result.first().title
            )
        }
    }
}