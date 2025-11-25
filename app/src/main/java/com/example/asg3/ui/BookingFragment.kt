package com.example.asg3.ui

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.asg3.R
import com.example.asg3.data.entities.Booking
import com.example.asg3.viewmodel.HotelViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class BookingFragment : Fragment(R.layout.fragment_booking) {

    private val viewModel: HotelViewModel by viewModels()
    private lateinit var sessionManager: com.example.asg3.utils.SessionManager
    private val calendar = java.util.Calendar.getInstance()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        sessionManager = com.example.asg3.utils.SessionManager(requireContext())

        val etCheckIn = view.findViewById<EditText>(R.id.etCheckInDate)
        val etCheckOut = view.findViewById<EditText>(R.id.etCheckOutDate)
        val etGuestCount = view.findViewById<EditText>(R.id.etGuestCount)
        val btnConfirm = view.findViewById<Button>(R.id.btnConfirmBooking)
        val btnBack = view.findViewById<android.widget.ImageButton>(R.id.btnBack)

        // Disable manual input for dates
        etCheckIn.keyListener = null
        etCheckOut.keyListener = null

        etCheckIn.setOnClickListener {
            showDatePicker(etCheckIn)
        }

        etCheckOut.setOnClickListener {
            showDatePicker(etCheckOut)
        }

        btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        btnConfirm.setOnClickListener {
            val checkIn = etCheckIn.text.toString()
            val checkOut = etCheckOut.text.toString()
            val guests = etGuestCount.text.toString().toIntOrNull() ?: 1

            if (checkIn.isNotEmpty() && checkOut.isNotEmpty()) {
                if (!sessionManager.isLoggedIn()) {
                    Toast.makeText(context, "Please login to book", Toast.LENGTH_SHORT).show()
                    findNavController().navigate(R.id.action_bookingFragment_to_loginFragment)
                    return@setOnClickListener
                }

                // Create the booking object to send
                val booking = Booking(
                    hotelId = 1, // TODO: Get this from navigation args
                    hotelName = "Grand Plaza", // TODO: Get this from navigation args
                    checkInDate = parseDate(checkIn),
                    checkOutDate = parseDate(checkOut),
                    guestCount = guests,
                    totalPrice = 250.0, // Placeholder price
                    firebaseId = "booking_${System.currentTimeMillis()}" // Generate ID here
                )

                saveBookingToFirebase(booking)
            } else {
                Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun showDatePicker(editText: EditText) {
        val datePickerDialog = android.app.DatePickerDialog(
            requireContext(),
            { _, year, month, dayOfMonth ->
                val selectedDate = "$dayOfMonth/${month + 1}/$year"
                editText.setText(selectedDate)
            },
            calendar.get(java.util.Calendar.YEAR),
            calendar.get(java.util.Calendar.MONTH),
            calendar.get(java.util.Calendar.DAY_OF_MONTH)
        )
        datePickerDialog.show()
    }

    private fun parseDate(dateString: String): Long {
        val sdf = java.text.SimpleDateFormat("dd/MM/yyyy", java.util.Locale.getDefault())
        return sdf.parse(dateString)?.time ?: System.currentTimeMillis()
    }

    private fun saveBookingToFirebase(booking: Booking) {
        val userId = sessionManager.getUserId() ?: return
        val authToken = sessionManager.getAuthToken()
        
        // Use the ID generated in the booking object
        val bookingId = booking.firebaseId

        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val response = com.example.asg3.data.api.RetrofitClient.instance.saveBooking(
                    userId,
                    bookingId,
                    booking,
                    authToken
                )
                
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful) {
                        Toast.makeText(context, "Booking Confirmed & Saved!", Toast.LENGTH_SHORT).show()
                        // Also save locally if needed
                        viewModel.insertBooking(booking)
                        findNavController().navigate(R.id.action_bookingFragment_to_myBookingsFragment)
                    } else {
                        Toast.makeText(context, "Failed to save booking: ${response.message()}", Toast.LENGTH_SHORT).show()
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
