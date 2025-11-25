package com.example.asg3.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookings")
data class Booking(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val hotelId: Int,
    val hotelName: String,
    val checkInDate: Long,
    val checkOutDate: Long,
    val guestCount: Int,
    val totalPrice: Double,
    val firebaseId: String = ""
)
