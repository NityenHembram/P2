package com.ndroid.p2.models.product

import androidx.compose.ui.graphics.Color
import java.time.LocalDateTime

/**
 * Data class representing a product in the e-commerce application
 */
data class Product(
    val id: Long,
    val name: String,
    val price: Double,
    val category: String,
    val rating: Double,
    val reviewCount: Int,
    val description: String?,
    val imageUrl: String?,
    val stockQuantity: Int?,
    val brand: String?,
    val createdAt: String?,
    val specifications: List<ProductSpecificationResponse> = emptyList(),
    val reviews: List<Review> = emptyList()
)
