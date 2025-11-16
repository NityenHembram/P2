package com.ndroid.p2.repo

import com.ndroid.p2.models.LoginRequest
import com.ndroid.p2.models.LoginResponse
import com.ndroid.p2.models.product.ProductResponse
import com.ndroid.p2.models.users.UserDetailsResponse
import com.ndroid.p2.network.NetworkResult
import retrofit2.Response


/**
 * Created by Nityen on 17-10-2025.
 */


interface MyRepository {
    suspend fun login(loginRequest: LoginRequest): NetworkResult<LoginResponse>
    suspend fun getProductList(): NetworkResult<ProductResponse>
    suspend fun getUserById(id: Int): NetworkResult<UserDetailsResponse?>
}