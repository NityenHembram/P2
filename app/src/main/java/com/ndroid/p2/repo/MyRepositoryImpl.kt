package com.ndroid.p2.repo

import android.net.Network
import android.util.Log
import com.google.gson.Gson
import com.ndroid.p2.models.LoginRequest
import com.ndroid.p2.models.LoginResponse
import com.ndroid.p2.models.product.ProductResponse
import com.ndroid.p2.models.users.UserDetailsResponse
import com.ndroid.p2.network.NetworkResult
import com.ndroid.p2.network.RetrofitApiService
import retrofit2.Response
/**
 * Created by Nityen on 17-10-2025.
 */
class MyRepositoryImpl(private val retrofitApiService: RetrofitApiService) : MyRepository {
    override suspend fun login(loginRequest: LoginRequest): NetworkResult<LoginResponse> {
        return try {
            val response = retrofitApiService.login(loginRequest)

            if (response.isSuccessful) {
                // HTTP 200 - check internal status
                response.body()?.let { loginResponse ->
                    if (loginResponse.statusCode == 200 && loginResponse.data != null) {
                        NetworkResult.Success(loginResponse)
                    } else {
                        NetworkResult.Error(loginResponse.message ?: "Login failed")
                    }
                } ?: NetworkResult.Error("Empty response body")
            } else {
                // HTTP 400/500 - but might still have JSON body with error details
                val errorBody = response.errorBody()?.string()
                try {
                    // Try to parse the error body as JSON
                    val gson = Gson()
                    val errorResponse = gson.fromJson(errorBody, LoginResponse::class.java)
                    NetworkResult.Error(errorResponse.message ?: "Login failed")
                } catch (e: Exception) {
                    // If parsing fails, return generic error
                    NetworkResult.Error("HTTP ${response.code()}: ${response.message()}")
                }
            }
        } catch (e: Exception) {
            NetworkResult.Error(e.message ?: "Network error")
        }
    }


    override suspend fun getProductList(): NetworkResult<ProductResponse> {
        val productList = retrofitApiService.getProductList()
        Log.d("newlist", "getProductList: ${productList.errorBody()}")
        return try {
            if (productList.isSuccessful) {
                productList.body()?.let { response ->
                    NetworkResult.Success(response)
                } ?: NetworkResult.Error("List Is Empty")
            } else {
                NetworkResult.Error("Something went wrong", 201)
            }
        } catch (e: Exception) {
            NetworkResult.Error(e.message ?: "Network error")
        }
    }

    override suspend fun getUserById(id: Int): NetworkResult<UserDetailsResponse?> {
        return try {
            val response = retrofitApiService.getUserById(id)
            if (response.isSuccessful && response.body() != null) {
                NetworkResult.Success(response.body())
            } else {
                val errorBody = response.errorBody()?.string()
                val errorMsg =
                    if (!errorBody.isNullOrEmpty()) errorBody else "Something went wrong"
                NetworkResult.Error(errorMsg)
            }
        } catch (e: Exception) {
            NetworkResult.Error(e.message ?: "Network error")
        }
    }
}
