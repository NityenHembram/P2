package com.ndroid.p2.models.product

/**
 * Data class representing a product review
 */
data class Review(
    val id:Long,
    val userName: String,
    val rating: Float,
    val comment: String,
    val reviewDate: String
)
