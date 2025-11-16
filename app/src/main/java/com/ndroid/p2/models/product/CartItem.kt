package com.ndroid.p2.models.product

/**
 * Data class representing an item in the shopping cart
 */
data class CartItem(
    val product: Product,
    var quantity: Int
)
