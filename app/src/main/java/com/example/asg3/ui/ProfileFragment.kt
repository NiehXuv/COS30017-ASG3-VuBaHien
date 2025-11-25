package com.example.asg3.ui

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.asg3.R
import com.example.asg3.viewmodel.AuthViewModel

class ProfileFragment : Fragment(R.layout.fragment_profile) {

    private val authViewModel: AuthViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvUserName = view.findViewById<TextView>(R.id.tvUserName)
        val tvUserEmail = view.findViewById<TextView>(R.id.tvUserEmail)
        val btnMyBookings = view.findViewById<Button>(R.id.btnMyBookings)
        val btnSignIn = view.findViewById<Button>(R.id.btnSignIn)
        val btnSignOut = view.findViewById<Button>(R.id.btnSignOut)
        val btnBack = view.findViewById<android.widget.ImageButton>(R.id.btnBack)

        btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        btnMyBookings.setOnClickListener {
            findNavController().navigate(R.id.action_profileFragment_to_myBookingsFragment)
        }

        btnSignIn.setOnClickListener {
            findNavController().navigate(R.id.action_profileFragment_to_loginFragment)
        }

        btnSignOut.setOnClickListener {
            authViewModel.signOut()
            findNavController().navigateUp()
        }

        authViewModel.currentUser.observe(viewLifecycleOwner) { user ->
            if (user != null) {
                tvUserName.text = user.displayName.ifEmpty { user.email }
                tvUserEmail.text = user.email
                btnSignIn.visibility = View.GONE
                btnSignOut.visibility = View.VISIBLE
                btnMyBookings.visibility = View.VISIBLE
            } else {
                tvUserName.text = "Guest User"
                tvUserEmail.text = "Not signed in"
                btnSignIn.visibility = View.VISIBLE
                btnSignOut.visibility = View.GONE
                btnMyBookings.visibility = View.GONE
            }
        }
    }
}
