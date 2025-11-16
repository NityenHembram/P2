package com.ndroid.p2.models

/**
 * Data class representing a user's address
 */
data class Address(
    val street: String,
    val city: String,
    val state: String,
    val zipCode: String,
    val country: String
)
