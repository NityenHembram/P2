package com.ndroid.p2.models.users

import kotlinx.serialization.Serializable


/**
 * Created by Nityen on 12-11-2025.
 */


@Serializable
data class UserDetailsResponse(
    val statusCode: Int,
    val message: String,
    val data: User?,       )