package com.ndroid.p2.models


/**
 * Created by Nityen on 23-10-2025.
 */


data class LoginResponse(
    val statusCode: Int,
    val message: String,
    val data: AuthData
)

data class AuthData(
    val access_token: String,
    val refresh_token: String
)