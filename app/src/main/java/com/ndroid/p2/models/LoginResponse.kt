package com.ndroid.p2.models

import kotlinx.serialization.Serializable

/**
 * Created by Nityen on 23-10-2025.
 */

@Serializable
data class LoginResponse(
    val statusCode: Int,
    val message: String,
    val data: AuthData?
)

@Serializable
data class AuthData(
    val access_token: String,
    val refresh_token: String,
    val id: Long
)