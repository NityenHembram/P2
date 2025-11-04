package com.ndroid.p2.screens.viewmodel

import androidx.compose.foundation.layout.add
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.ndroid.p2.models.product.ProductResponse


/**
 * Created by Nityen on 31-10-2025.
 */


class HomeViewModel : ViewModel() {


    private val _products = mutableStateListOf<ProductResponse>()
    val products: List<ProductResponse> = _products

    private val _cart = mutableStateListOf<CartItem>()
    val cart: List<CartItem> = _cart

    private val _wishlist = mutableStateListOf<ProductResponse>()
    val wishlist: List<ProductResponse> = _wishlist

    var isLoggedIn by mutableStateOf(false)
        private set

    var currentUser by mutableStateOf<User?>(null)
        private set

    var shippingAddress by mutableStateOf<Address?>(null)
        private set

    var selectedCategory by mutableStateOf("All")

    init {
        loadProducts()
    }


}

fun addToCart(product: ProductResponse) {
    val existingItem = _cart.find { it.product.id == product.id }
    if (existingItem != null) {
        existingItem.quantity++
    } else {
        _cart.add(CartItem(product, 1))
    }
}

fun removeFromCart(productId: Int) {
    _cart.removeIf { it.product.id == productId }
}

fun updateCartQuantity(productId: Int, quantity: Int) {
    _cart.find { it.product.id == productId }?.quantity = quantity
}

fun toggleWishlist(product: ProductResponse) {
    if (_wishlist.any { it.id == product.id }) {
        _wishlist.removeIf { it.id == product.id }
    } else {
        _wishlist.add(product)
    }
}

fun isInWishlist(productId: Int): Boolean {
    return _wishlist.any { it.id == productId }
}

fun login(email: String, password: String) {
    currentUser = User("John Doe", email, "+1234567890")
    isLoggedIn = true
}

fun logout() {
    isLoggedIn = false
    currentUser = null
    shippingAddress = null
}

fun saveAddress(address: Address) {
    shippingAddress = address
}

fun clearCart() {
    _cart.clear()
}

fun getCategories(): List<String> {
    return listOf("All") + products.map { it.category }.distinct()
}

fun getFilteredProducts(): List<Product> {
    return if (selectedCategory == "All") {
        products
    } else {
        products.filter { it.category == selectedCategory }
    }
}

fun getCartTotal(): Double {
    return cart.sumOf { it.product.price * it.quantity }
}
}


}