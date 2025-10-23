package com.ndroid.p2.network

import com.ndroid.p2.models.LoginRequest
import com.ndroid.p2.models.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST


/**
 * Created by Nityen on 17-10-2025.
 */


interface RetrofitApiService {

    @POST("auth/login")
    suspend fun login(@Body loginRequest: LoginRequest): Response<LoginResponse>
}