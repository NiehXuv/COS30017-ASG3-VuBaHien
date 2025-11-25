package com.example.asg3.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.asg3.data.AppDatabase
import com.example.asg3.data.entities.Booking
import com.example.asg3.data.entities.Hotel
import com.example.asg3.data.repository.HotelRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class HotelViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: HotelRepository
    val allHotels: LiveData<List<Hotel>>
    val allBookings: LiveData<List<Booking>>

    init {
        val hotelDao = AppDatabase.getDatabase(application).hotelDao()
        val bookingDao = AppDatabase.getDatabase(application).bookingDao()
        repository = HotelRepository(hotelDao, bookingDao)
        allHotels = repository.allHotels
        allBookings = repository.allBookings
        
        viewModelScope.launch(Dispatchers.IO) {
            repository.fetchHotels()
        }
    }

    fun insertBooking(booking: Booking) = viewModelScope.launch(Dispatchers.IO) {
        repository.insertBooking(booking)
    }

    fun deleteBooking(booking: Booking, userId: String? = null, authToken: String? = null) = viewModelScope.launch(Dispatchers.IO) {
        repository.deleteBooking(booking, userId, authToken)
    }

    fun fetchUserBookings(userId: String, authToken: String?) = viewModelScope.launch(Dispatchers.IO) {
        repository.fetchUserBookings(userId, authToken)
    }
}
