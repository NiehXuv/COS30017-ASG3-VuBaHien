package com.example.asg3.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.asg3.R
import com.example.asg3.data.entities.Hotel

class HotelAdapter(
    private var hotels: List<Hotel>,
    private val onHotelClick: (Hotel) -> Unit
) : RecyclerView.Adapter<HotelAdapter.HotelViewHolder>() {

    class HotelViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivImage: ImageView = view.findViewById(R.id.ivHotelImage)
        val tvName: TextView = view.findViewById(R.id.tvHotelName)
        val tvLocation: TextView = view.findViewById(R.id.tvLocation)
        val tvPrice: TextView = view.findViewById(R.id.tvPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HotelViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_hotel, parent, false)
        return HotelViewHolder(view)
    }

    override fun onBindViewHolder(holder: HotelViewHolder, position: Int) {
        val hotel = hotels[position]
        holder.tvName.text = hotel.name
        holder.tvLocation.text = hotel.location
        holder.tvPrice.text = "$${hotel.pricePerNight} / night"
        
        Glide.with(holder.itemView.context)
            .load(hotel.imageUrl)
            .centerCrop()
            .into(holder.ivImage)
        
        holder.itemView.setOnClickListener { onHotelClick(hotel) }
    }

    override fun getItemCount() = hotels.size

    fun updateHotels(newHotels: List<Hotel>) {
        hotels = newHotels
        notifyDataSetChanged()
    }
}
