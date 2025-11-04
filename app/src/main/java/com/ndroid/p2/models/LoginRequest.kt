package com.ndroid.p2.models

import com.google.gson.annotations.SerializedName


/**
 * Created by Nityen on 23-10-2025.
 */



data class LoginRequest(
    @SerializedName("email") val email:String,
    @SerializedName("password") val password: String
)