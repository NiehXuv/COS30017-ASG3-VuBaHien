package com.example.asg3.ui

import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.example.asg3.R
import com.example.asg3.data.entities.Hotel

class HotelDetailFragment : Fragment(R.layout.fragment_hotel_detail) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val ivDetailImage = view.findViewById<ImageView>(R.id.ivDetailImage)
        val tvDetailName = view.findViewById<TextView>(R.id.tvDetailName)
        val tvDetailLocation = view.findViewById<TextView>(R.id.tvDetailLocation)
        val tvDetailPrice = view.findViewById<TextView>(R.id.tvDetailPrice)
        val tvDetailDescription = view.findViewById<TextView>(R.id.tvDetailDescription)
        val btnBookNow = view.findViewById<Button>(R.id.btnBookNow)
        val btnBack = view.findViewById<android.widget.ImageButton>(R.id.btnBack)

        btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        // Get hotel from arguments
        val hotel = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arguments?.getParcelable("hotel", Hotel::class.java)
        } else {
            @Suppress("DEPRECATION")
            arguments?.getParcelable("hotel")
        }

        hotel?.let {
            tvDetailName.text = it.name
            tvDetailLocation.text = it.location
            tvDetailPrice.text = "$${it.pricePerNight} / night"
            tvDetailDescription.text = it.description
            
            Glide.with(this)
                .load(it.imageUrl)
                .centerCrop()
                .into(ivDetailImage)
        }

        btnBookNow.setOnClickListener {
            findNavController().navigate(R.id.action_hotelDetailFragment_to_bookingFragment)
        }
    }
}
