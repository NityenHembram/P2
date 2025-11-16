package com.ndroid.p2.models.users

import com.ndroid.p2.models.product.ProductResponse

// Model class for User

data class User(
    val id: Int,
    val name: String,
    val email: String,
    val phone: String,
    val createdAt: String,
    val updatedAt: String,
    val address: String?,
    val cart: Any?, // Replace Any with actual Cart model if available
    val orders: Any?,
    val reviews: Any?,
    val wishlistProducts: List<ProductResponse> = listOf()
)

