package com.ndroid.p2.screens.viewmodel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ndroid.p2.models.Address
import com.ndroid.p2.models.product.CartItem
import com.ndroid.p2.models.product.Product
import com.ndroid.p2.models.product.ProductResponse
import com.ndroid.p2.models.users.User
import com.ndroid.p2.network.NetworkResult
import com.ndroid.p2.repo.MyRepository
import com.ndroid.p2.utils.SharePreferenceManger
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject


/**
 * Created by Nityen on 31-10-2025.
 */

@HiltViewModel
class HomeViewModel @Inject constructor(val repository: MyRepository, val sharePreferenceManger: SharePreferenceManger) : ViewModel() {

    private val _products = mutableStateListOf<Product>()
    val products: List<Product> = _products

    private val _cart = mutableStateListOf<CartItem>()
    val cart: List<CartItem> = _cart

    private val _wishlist = mutableStateListOf<Product>()
    val wishlist: List<Product> = _wishlist

    //
    var isLoggedIn by mutableStateOf(false)
        private set

    //
    var currentUser by mutableStateOf<User?>(null)
        private set

    var shippingAddress by mutableStateOf<Address?>(null)
        private set

    var selectedCategory by mutableStateOf("All")


    init {
        loadProducts()
        loadProfileData()
        checkLogin()
    }

    fun loadProducts() {
        viewModelScope.launch {
            val response = repository.getProductList()
            when (response) {
                is NetworkResult.Error -> {
                    Log.d("productlist", "loadProducts Error")
                }

                NetworkResult.Loading -> {
                    Log.d("productlist", "loadProducts:Loading")
                }

                is NetworkResult.Success -> {
                    Log.d("productlist", "loadProducts: ${response.data.data}")
                    _products.addAll(response.data.data )
                }
            }
        }

    }


    fun loadProfileData(){
        val userId = sharePreferenceManger.userId
        viewModelScope.launch {
            val response = repository.getUserById(userId.toInt())
            when(response){
                is NetworkResult.Error -> {}
                NetworkResult.Loading -> {}
                is NetworkResult.Success -> {
                    currentUser = response.data?.data
                }
            }
        }

    }


    fun addToCart(product: Product) {
        val existingItem = _cart.find { it.product.id == product.id }
        if (existingItem != null) {
            existingItem.quantity++
        } else {
            _cart.add(CartItem(product, 1))
        }
    }

    fun removeFromCart(productId: Long) {
        _cart.removeIf { it.product.id == productId }
    }

    fun updateCartQuantity(productId: Long, quantity: Int) {
        _cart.find { it.product.id == productId }?.quantity = quantity
    }

    fun toggleWishlist(product: Product) {
        if (_wishlist.any { it.id == product.id }) {
            _wishlist.removeIf { it.id == product.id }
        } else {
            _wishlist.add(product)
        }
    }

    fun isInWishlist(productId: Long): Boolean {
        return _wishlist.any { it.id == productId }
    }

    fun checkLogin() {
        isLoggedIn = sharePreferenceManger.isLoggedIn
    }

    fun logout() {
        isLoggedIn = false
        currentUser = null
        shippingAddress = null
        sharePreferenceManger.clearAuthData()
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