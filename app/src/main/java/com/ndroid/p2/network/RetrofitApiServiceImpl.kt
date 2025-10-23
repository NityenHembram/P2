package com.ndroid.p2.network

import com.ndroid.p2.models.LoginRequest
import com.ndroid.p2.models.LoginResponse
import retrofit2.Response


/**
 * Created by Nityen on 17-10-2025.
 */


class RetrofitApiServiceImpl(private val retrofitApiService: RetrofitApiService) : RetrofitApiService{

    override suspend fun login(loginRequest: LoginRequest): Response<LoginResponse> {
        val response = retrofitApiService.login(loginRequest )
        if(response.isSuccessful){
            return response
        }else{
            throw Exception("Failed to fetch users: ${response.code()}")
        }
    }
}