package com.example.asg3.data.api

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

data class SignUpRequest(
    val email: String,
    val password: String,
    val returnSecureToken: Boolean = true
)

data class SignInRequest(
    val email: String,
    val password: String,
    val returnSecureToken: Boolean = true
)

data class AuthResponse(
    val idToken: String,
    val email: String,
    val refreshToken: String,
    val expiresIn: String,
    val localId: String
)

data class ErrorResponse(
    val error: ErrorDetail
)

data class ErrorDetail(
    val code: Int,
    val message: String
)

interface AuthApi {
    @POST("v1/accounts:signUp")
    suspend fun signUp(
        @Body request: SignUpRequest,
        @retrofit2.http.Query("key") apiKey: String
    ): Response<AuthResponse>

    @POST("v1/accounts:signInWithPassword")
    suspend fun signIn(
        @Body request: SignInRequest,
        @retrofit2.http.Query("key") apiKey: String
    ): Response<AuthResponse>
}
