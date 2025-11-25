package com.example.asg3.ui

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.asg3.R
import com.example.asg3.viewmodel.HotelViewModel

class MyBookingsFragment : Fragment(R.layout.fragment_my_bookings) {

    private val viewModel: HotelViewModel by viewModels()
    private lateinit var adapter: BookingAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvBookings = view.findViewById<RecyclerView>(R.id.rvMyBookings)
        val btnBack = view.findViewById<android.widget.ImageButton>(R.id.btnBack)
        
        rvBookings.layoutManager = LinearLayoutManager(context)

        btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        val sessionManager = com.example.asg3.utils.SessionManager(requireContext())

        adapter = BookingAdapter(emptyList()) { booking ->
            val userId = sessionManager.getUserId()
            val token = sessionManager.getAuthToken()
            viewModel.deleteBooking(booking, userId, token)
        }
        rvBookings.adapter = adapter

        // Fetch bookings from Firebase
        if (sessionManager.isLoggedIn()) {
            val userId = sessionManager.getUserId()
            val token = sessionManager.getAuthToken()
            if (userId != null) {
                viewModel.fetchUserBookings(userId, token)
            }
        }

        viewModel.allBookings.observe(viewLifecycleOwner) { bookings ->
            adapter.updateBookings(bookings)
        }
    }
}
