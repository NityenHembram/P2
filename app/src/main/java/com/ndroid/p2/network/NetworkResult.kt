package com.ndroid.p2.network


/**
 * Created by Nityen on 17-10-2025.
 */


sealed class NetworkResult<out T> {
    data class Success<out T> (val data:T): NetworkResult<T>()
    data class Error(val message: String?, val code: Int? = null) : NetworkResult<Nothing>()
    object Loading : NetworkResult<Nothing>()
}