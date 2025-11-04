package com.ndroid.p2.models.product

import java.time.LocalDateTime

// Supporting data class for product reviews
data class ReviewResponse(
    val id: Long,
    val rating: Int,
    val comment: String,
    val userName: String,
    val createdAt: LocalDateTime
)
