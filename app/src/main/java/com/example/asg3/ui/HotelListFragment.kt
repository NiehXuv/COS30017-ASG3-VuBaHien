package com.example.asg3.ui

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.asg3.R
import com.example.asg3.data.entities.Hotel
import com.example.asg3.viewmodel.HotelViewModel

class HotelListFragment : Fragment(R.layout.fragment_hotel_list) {

    private lateinit var adapter: HotelAdapter
    private val viewModel: HotelViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvHotels = view.findViewById<RecyclerView>(R.id.rvHotels)
        val btnMyBookings = view.findViewById<android.widget.Button>(R.id.btnMyBookings)
        val btnBack = view.findViewById<android.widget.ImageButton>(R.id.btnBack)
        
        rvHotels.layoutManager = LinearLayoutManager(context)

        btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        btnMyBookings.setOnClickListener {
            findNavController().navigate(R.id.action_hotelListFragment_to_myBookingsFragment)
        }

        adapter = HotelAdapter(emptyList()) { hotel ->
            val bundle = Bundle().apply {
                putParcelable("hotel", hotel)
            }
            findNavController().navigate(
                R.id.action_hotelListFragment_to_hotelDetailFragment,
                bundle
            )
        }
        rvHotels.adapter = adapter

        viewModel.allHotels.observe(viewLifecycleOwner) { hotels ->
            adapter.updateHotels(hotels)
        }
    }
}
