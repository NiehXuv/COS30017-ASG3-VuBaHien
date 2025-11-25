package com.example.asg3.data.api

import com.example.asg3.data.entities.Hotel
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

data class UserData(
    val email: String,
    val displayName: String,
    val photoUrl: String
)

interface FirebaseApi {
    @GET("hotels.json")
    suspend fun getHotels(): Response<List<Hotel>?>

    @PUT("users/{userId}.json")
    suspend fun saveUser(
        @Path("userId") userId: String,
        @Body user: UserData,
        @Query("auth") authToken: String? = null
    ): Response<Map<String, Any>>

    @GET("users/{userId}.json")
    suspend fun getUser(
        @Path("userId") userId: String,
        @Query("auth") authToken: String? = null
    ): Response<UserData?>

    @PUT("users/{userId}/bookings/{bookingId}.json")
    suspend fun saveBooking(
        @Path("userId") userId: String,
        @Path("bookingId") bookingId: String,
        @Body booking: com.example.asg3.data.entities.Booking,
        @Query("auth") authToken: String? = null
    ): Response<Map<String, Any>>

    @retrofit2.http.DELETE("users/{userId}/bookings/{bookingId}.json")
    suspend fun deleteBooking(
        @Path("userId") userId: String,
        @Path("bookingId") bookingId: String,
        @Query("auth") authToken: String? = null
    ): Response<Unit>

    @GET("users/{userId}/bookings.json")
    suspend fun getUserBookings(
        @Path("userId") userId: String,
        @Query("auth") authToken: String? = null
    ): Response<Map<String, com.example.asg3.data.entities.Booking>?>

    @PUT("hotels.json")
    suspend fun saveHotels(@Body hotels: List<Hotel>): Response<List<Hotel>>
}
