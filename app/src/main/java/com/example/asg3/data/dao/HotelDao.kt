package com.example.asg3.data.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.asg3.data.entities.Hotel

@Dao
interface HotelDao {
    @Query("SELECT * FROM hotels")
    fun getAllHotels(): LiveData<List<Hotel>>

    @Query("SELECT * FROM hotels WHERE id = :id")
    fun getHotelById(id: Int): LiveData<Hotel>

    @Insert(onConflict = androidx.room.OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg hotels: Hotel)
}
