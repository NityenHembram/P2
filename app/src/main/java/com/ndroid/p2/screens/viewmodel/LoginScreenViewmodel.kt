package com.ndroid.p2.screens.viewmodel

import android.net.NetworkRequest
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ndroid.p2.models.LoginRequest
import com.ndroid.p2.models.LoginResponse
import com.ndroid.p2.network.NetworkResult
import com.ndroid.p2.repo.MyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


/**
 * Created by Nityen on 17-10-2025.
 */


@HiltViewModel
class LoginScreenViewmodel @Inject constructor(private val repository: MyRepository) : ViewModel() {

    private val _loginState = MutableStateFlow<NetworkResult<LoginResponse>?>(null)
    val loginState: StateFlow<NetworkResult<LoginResponse>?> = _loginState.asStateFlow()

    fun doLogin(email: String, password: String) {
        viewModelScope.launch {
            _loginState.value = NetworkResult.Loading

            val result = repository.login(LoginRequest(email, password))
            _loginState.value = result


            when(result) {
                is NetworkResult.Success -> {
                    val loginResponse = result.data
                    Log.d("loginResult", "Login successful: ${loginResponse.message}")
                    Log.d("loginResult", "Access token: ${loginResponse.data?.access_token}")
                    Log.d("loginResult", "Refresh token: ${loginResponse.data?.refresh_token}")
                }
                is NetworkResult.Error -> {
                    Log.e("loginResult", "Login failed: $result")
                    Log.e("loginResult", "Error Code: ${result.code}")
                }
                NetworkResult.Loading -> {
                    Log.d("loginResult", "Loading...")
                }
            }
        }
    }

    fun resetLoginState() {
        _loginState.value = null
    }
}