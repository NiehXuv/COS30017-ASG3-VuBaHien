package com.example.asg3.data.repository

import android.util.Log
import androidx.lifecycle.LiveData
import com.example.asg3.data.api.RetrofitClient
import com.example.asg3.data.dao.BookingDao
import com.example.asg3.data.dao.HotelDao
import com.example.asg3.data.entities.Booking
import com.example.asg3.data.entities.Hotel

class HotelRepository(private val hotelDao: HotelDao, private val bookingDao: BookingDao) {

    val allHotels: LiveData<List<Hotel>> = hotelDao.getAllHotels()
    val allBookings: LiveData<List<Booking>> = bookingDao.getAllBookings()

    suspend fun fetchHotels() {
        try {
            val response = RetrofitClient.instance.getHotels()
            if (response.isSuccessful) {
                val hotels = response.body()
                if (!hotels.isNullOrEmpty()) {
                    hotelDao.insertAll(*hotels.toTypedArray())
                }
            }
        } catch (e: Exception) {
            Log.e("HotelRepository", "Error fetching hotels", e)
        }
    }

    fun getHotelById(id: Int): LiveData<Hotel> {
        return hotelDao.getHotelById(id)
    }

    suspend fun insertBooking(booking: Booking) {
        bookingDao.insertBooking(booking)
    }

    suspend fun updateBooking(booking: Booking) {
        bookingDao.updateBooking(booking)
    }

    suspend fun deleteBooking(booking: Booking, userId: String? = null, authToken: String? = null) {
        // Delete from local DB
        bookingDao.deleteBooking(booking)
        
        // Delete from Firebase
        if (booking.firebaseId.isNotEmpty() && userId != null && authToken != null) {
            try {
                RetrofitClient.instance.deleteBooking(userId, booking.firebaseId, authToken)
            } catch (e: Exception) {
                Log.e("HotelRepository", "Error deleting booking from Firebase", e)
            }
        }
    }

    suspend fun insertHotels(vararg hotels: Hotel) {
        hotelDao.insertAll(*hotels)
    }

    suspend fun fetchUserBookings(userId: String, authToken: String?) {
        try {
            val response = RetrofitClient.instance.getUserBookings(userId, authToken)
            if (response.isSuccessful) {
                val bookingsMap = response.body()
                if (!bookingsMap.isNullOrEmpty()) {
                    // Map the firebaseId (key) to the booking object
                    val bookings = bookingsMap.map { (key, booking) ->
                        booking.copy(firebaseId = key)
                    }
                    bookingDao.deleteAll() // Clear local bookings first to sync with remote
                    bookingDao.insertAll(*bookings.toTypedArray())
                } else {
                    bookingDao.deleteAll() // Clear local if remote is empty
                }
            }
        } catch (e: Exception) {
            Log.e("HotelRepository", "Error fetching user bookings", e)
        }
    }
}
