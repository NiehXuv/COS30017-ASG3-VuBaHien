package com.example.asg3.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.asg3.data.entities.User
import com.example.asg3.data.repository.UserRepository
import com.example.asg3.utils.SessionManager
import kotlinx.coroutines.launch

class AuthViewModel(application: Application) : AndroidViewModel(application) {

    private val userRepository = UserRepository()
    private val sessionManager = SessionManager(application)

    private val _currentUser = MutableLiveData<User?>()
    val currentUser: LiveData<User?> = _currentUser

    private val _authState = MutableLiveData<AuthState>()
    val authState: LiveData<AuthState> = _authState

    sealed class AuthState {
        object Idle : AuthState()
        object Loading : AuthState()
        object Success : AuthState()
        data class Error(val message: String) : AuthState()
    }

    init {
        checkCurrentUser()
    }

    private fun checkCurrentUser() {
        if (sessionManager.isLoggedIn()) {
            _currentUser.value = User(
                id = sessionManager.getUserId() ?: "",
                email = sessionManager.getUserEmail() ?: "",
                displayName = sessionManager.getUserName() ?: ""
            )
        }
    }

    fun signUp(email: String, password: String, name: String) {
        _authState.value = AuthState.Loading
        viewModelScope.launch {
            val result = userRepository.signUp(email, password, name)
            result.onSuccess { user ->
                // For signup, we need to sign in afterwards to get the token
                signIn(email, password)
            }.onFailure { error ->
                _authState.value = AuthState.Error(error.message ?: "Sign up failed")
            }
        }
    }

    fun signIn(email: String, password: String) {
        _authState.value = AuthState.Loading
        viewModelScope.launch {
            val result = userRepository.signIn(email, password)
            result.onSuccess { (user, token) ->
                sessionManager.saveUserSession(user.id, user.email, user.displayName, token)
                _currentUser.value = user
                _authState.value = AuthState.Success
                
                // Clear local bookings when signing in
                clearLocalBookings()
            }.onFailure { error ->
                _authState.value = AuthState.Error(error.message ?: "Sign in failed")
            }
        }
    }

    fun signOut() {
        sessionManager.clearSession()
        _currentUser.value = null
        _authState.value = AuthState.Idle
    }

    private fun clearLocalBookings() {
        // TODO: Clear Room database bookings when user signs in
        // This will be implemented when we update booking flow
    }

    fun isLoggedIn(): Boolean = sessionManager.isLoggedIn()
}
