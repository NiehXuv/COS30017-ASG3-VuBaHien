package com.example.asg3.data.repository

import com.example.asg3.data.api.AuthApi
import com.example.asg3.data.api.AuthClient
import com.example.asg3.data.api.SignInRequest
import com.example.asg3.data.api.SignUpRequest
import com.example.asg3.data.entities.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject

class UserRepository(private val authApi: AuthApi = AuthClient.api) {
    
    // API Key for Firebase Auth (Web API Key from console)
    private val FIREBASE_API_KEY = "AIzaSyAyCBEZjEE-rUKRxnRpJOH0YRPV_3Tof1c"

    suspend fun signUp(email: String, password: String, name: String): Result<User> = withContext(Dispatchers.IO) {
        try {
            val response = authApi.signUp(
                SignUpRequest(email, password),
                FIREBASE_API_KEY
            )
            
            if (response.isSuccessful) {
                response.body()?.let { authResponse ->
                    val user = User(
                        id = authResponse.localId,
                        email = authResponse.email,
                        displayName = name
                    )
                    
                    // We need to save the extra user details (like name) to the Realtime DB
                    // because Auth only stores email/password by default.
                    try {
                        saveUserToDatabase(user, authResponse.idToken)
                        Result.success(user)
                    } catch (e: Exception) {
                        Result.failure(Exception("Auth worked but failed to save profile: ${e.message}"))
                    }
                } ?: Result.failure(Exception("Server returned empty response"))
            } else {
                // Try to parse the error message from Firebase
                val errorBody = response.errorBody()?.string()
                val errorMessage = try {
                    val json = JSONObject(errorBody ?: "{}")
                    json.getJSONObject("error").getString("message")
                } catch (e: Exception) {
                    "Sign up failed"
                }
                Result.failure(Exception(errorMessage))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Network error: ${e.message}"))
        }
    }

    private suspend fun saveUserToDatabase(user: User, authToken: String) {
        try {
            android.util.Log.d("UserRepository", "Saving user to database: ${user.id}")
            val firebaseApi = com.example.asg3.data.api.RetrofitClient.instance
            val userData = com.example.asg3.data.api.UserData(
                email = user.email,
                displayName = user.displayName,
                photoUrl = user.photoUrl
            )
            val response = firebaseApi.saveUser(user.id, userData, authToken)
            if (response.isSuccessful) {
                android.util.Log.d("UserRepository", "User saved successfully to database")
            } else {
                val errorMsg = "Failed to save user: ${response.errorBody()?.string()}"
                android.util.Log.e("UserRepository", errorMsg)
                // Throw exception to surface error to UI
                throw Exception(errorMsg)
            }
        } catch (e: Exception) {
            android.util.Log.e("UserRepository", "Error saving user to database", e)
            throw e // Propagate error
        }
    }

   suspend fun signIn(email: String, password: String): Result<Pair<User, String>> = withContext(Dispatchers.IO) {
        try {
            val response = authApi.signIn(
                SignInRequest(email, password),
                FIREBASE_API_KEY
            )
            
            if (response.isSuccessful) {
                response.body()?.let { authResponse ->
                    // Verify user exists in Realtime Database
                    try {
                        val firebaseApi = com.example.asg3.data.api.RetrofitClient.instance
                        val userResponse = firebaseApi.getUser(authResponse.localId, authResponse.idToken)
                        
                        if (userResponse.isSuccessful && userResponse.body() != null) {
                            val dbUser = userResponse.body()!!
                            val user = User(
                                id = authResponse.localId,
                                email = dbUser.email,
                                displayName = dbUser.displayName,
                                photoUrl = dbUser.photoUrl
                            )
                            Result.success(Pair(user, authResponse.idToken))
                        } else {
                            Result.failure(Exception("User not found in database. Please contact support."))
                        }
                    } catch (e: Exception) {
                        Result.failure(Exception("Failed to verify user profile: ${e.message}"))
                    }
                } ?: Result.failure(Exception("Empty response from server"))
            } else {
                val errorBody = response.errorBody()?.string()
                val errorMessage = try {
                    // Parse Firebase error JSON
                    val json = JSONObject(errorBody ?: "{}")
                    val error = json.getJSONObject("error")
                    error.getString("message")
                } catch (e: Exception) {
                    "Sign in failed"
                }
                Result.failure(Exception(errorMessage))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Network error: ${e.message}"))
        }
    }
}
