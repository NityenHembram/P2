package com.ndroid.p2.repo

import com.ndroid.p2.models.LoginRequest
import com.ndroid.p2.models.LoginResponse
import com.ndroid.p2.network.NetworkResult
import com.ndroid.p2.network.RetrofitApiService


/**
 * Created by Nityen on 17-10-2025.
 */


class MyRepositoryImpl(private val retrofitApiService: RetrofitApiService) : MyRepository {
    override suspend fun login(loginRequest: LoginRequest): NetworkResult<LoginResponse> {
        return try {
            val response = retrofitApiService.login(loginRequest)
            if (response.isSuccessful) {
                response.body()?.let { loginResponse ->
                    NetworkResult.Success(loginResponse)
                } ?: NetworkResult.Error("Empty response body")
            } else {
                NetworkResult.Error("HTTP ${response.code()}: ${response.message()}")
            }
        } catch (e: Exception) {
            NetworkResult.Error(e.message)
        }
    }
}
