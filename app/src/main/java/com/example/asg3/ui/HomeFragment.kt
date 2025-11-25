package com.example.asg3.ui

import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.example.asg3.R
import com.example.asg3.viewmodel.HotelViewModel

class HomeFragment : Fragment(R.layout.fragment_home) {

    private val viewModel: HotelViewModel by viewModels()
    private lateinit var hotelAdapter: HotelAdapter
    private val indicators = mutableListOf<View>()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val bannerViewPager = view.findViewById<ViewPager2>(R.id.bannerViewPager)
        val rvFeaturedHotels = view.findViewById<RecyclerView>(R.id.rvFeaturedHotels)
        val tvSeeAll = view.findViewById<TextView>(R.id.tvSeeAll)
        val tvGreeting = view.findViewById<TextView>(R.id.tvGreeting)
        val ivAvatar = view.findViewById<com.google.android.material.imageview.ShapeableImageView>(R.id.ivAvatar)

        // Update greeting with user name if logged in
        val sessionManager = com.example.asg3.utils.SessionManager(requireContext())
        if (sessionManager.isLoggedIn()) {
            val userName = sessionManager.getUserName()
            if (!userName.isNullOrEmpty()) {
                tvGreeting.text = "HELLO ${userName.uppercase()}"
            }
        } else {
            tvGreeting.text = "HELLO USER"
        }

        ivAvatar.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_profileFragment)
        }
        
        // Setup indicators
        indicators.add(view.findViewById(R.id.indicator1))
        indicators.add(view.findViewById(R.id.indicator2))
        indicators.add(view.findViewById(R.id.indicator3))

        // Banner carousel with dummy URLs
        val bannerUrls = listOf(
            "https://images.unsplash.com/photo-1542314831-068cd1dbfeeb",
            "https://images.unsplash.com/photo-1571896349842-33c89424de2d",
            "https://images.unsplash.com/photo-1566073771259-6a8506099945"
        )
        
        val bannerAdapter = BannerAdapter(bannerUrls)
        bannerViewPager.adapter = bannerAdapter
        
        // Setup ViewPager indicator
        bannerViewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                updateIndicators(position)
            }
        })

        // Navigate to hotel list on "See all" click
        tvSeeAll.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_hotelListFragment)
        }

        // Setup featured hotels RecyclerView
        rvFeaturedHotels.layoutManager = LinearLayoutManager(context)
        hotelAdapter = HotelAdapter(emptyList()) { hotel ->
            val bundle = Bundle().apply {
                putParcelable("hotel", hotel)
            }
            findNavController().navigate(
                R.id.action_homeFragment_to_hotelDetailFragment,
                bundle
            )
        }
        rvFeaturedHotels.adapter = hotelAdapter

        // Observe hotels from ViewModel
        viewModel.allHotels.observe(viewLifecycleOwner) { hotels ->
            // Show only first 4 hotels as featured
            hotelAdapter.updateHotels(hotels.take(4))
        }
    }

    private fun updateIndicators(position: Int) {
        indicators.forEachIndexed { index, view ->
            val drawable = if (index == position) {
                R.drawable.indicator_active
            } else {
                R.drawable.indicator_inactive
            }
            view.background = ContextCompat.getDrawable(requireContext(), drawable)
        }
    }
}
