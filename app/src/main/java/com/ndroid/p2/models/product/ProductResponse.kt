package com.ndroid.p2.models.product

import java.math.BigDecimal
import java.time.LocalDateTime

data class ProductResponse(
    val id: Long,
    val name: String,
    val price: BigDecimal,
    val category: String,
    val rating: BigDecimal,
    val reviewCount: Int,
    val description: String?,
    val imageUrl: String?,
    val stockQuantity: Int?,
    val brand: String?,
    val createdAt: LocalDateTime?,
    val specifications: List<ProductSpecificationResponse> = emptyList(),
    val reviews: List<ReviewResponse> = emptyList()
)
