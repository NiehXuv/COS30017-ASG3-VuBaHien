package com.example.asg3.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.asg3.R
import com.example.asg3.data.entities.Booking
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class BookingAdapter(
    private var bookings: List<Booking>,
    private val onDeleteClick: (Booking) -> Unit
) : RecyclerView.Adapter<BookingAdapter.BookingViewHolder>() {

    class BookingViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvHotelName: TextView = view.findViewById(R.id.tvBookingHotelName)
        val tvDates: TextView = view.findViewById(R.id.tvBookingDates)
        val tvGuests: TextView = view.findViewById(R.id.tvBookingGuests)
        val btnDelete: Button = view.findViewById(R.id.btnDeleteBooking)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookingViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_booking, parent, false)
        return BookingViewHolder(view)
    }

    override fun onBindViewHolder(holder: BookingViewHolder, position: Int) {
        val booking = bookings[position]
        holder.tvHotelName.text = booking.hotelName
        
        val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        val checkIn = dateFormat.format(Date(booking.checkInDate))
        val checkOut = dateFormat.format(Date(booking.checkOutDate))
        holder.tvDates.text = "$checkIn - $checkOut"
        
        holder.tvGuests.text = "${booking.guestCount} Guests"
        
        holder.btnDelete.setOnClickListener { onDeleteClick(booking) }
    }

    override fun getItemCount() = bookings.size

    fun updateBookings(newBookings: List<Booking>) {
        bookings = newBookings
        notifyDataSetChanged()
    }
}
