package com.ndroid.p2.network

import com.ndroid.p2.models.LoginRequest
import com.ndroid.p2.models.LoginResponse
import com.ndroid.p2.models.product.ProductResponse
import com.ndroid.p2.models.users.User
import com.ndroid.p2.models.users.UserDetailsResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query


/**
 * Created by Nityen on 17-10-2025.
 */


interface RetrofitApiService {
    @POST("auth/login")
    suspend fun login(@Body loginRequest: LoginRequest): Response<LoginResponse>

    @GET("api/products")
    suspend fun getProductList(): Response<ProductResponse>

    @GET("api/users/getUserById")
    suspend fun getUserById(@Query("id") id: Int): Response<UserDetailsResponse>
}