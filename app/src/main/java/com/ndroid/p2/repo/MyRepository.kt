package com.ndroid.p2.repo

import com.ndroid.p2.models.LoginRequest
import com.ndroid.p2.models.LoginResponse
import com.ndroid.p2.network.NetworkResult


/**
 * Created by Nityen on 17-10-2025.
 */


interface MyRepository {
    suspend fun login(loginRequest: LoginRequest): NetworkResult<LoginResponse>
}