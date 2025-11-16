package com.ndroid.p2.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.ndroid.p2.models.product.Product
import com.ndroid.p2.screens.components.AddressDialog
import com.ndroid.p2.screens.components.LoginDialog
import com.ndroid.p2.screens.viewmodel.HomeViewModel
import com.ndroid.p2.utils.SharePreferenceManger


/**
 * Created by Nityen on 06-11-2025.
 */


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductHomeScreen(sharePreferenceManger: SharePreferenceManger, controller: NavHostController) {
    val viewModel: HomeViewModel = hiltViewModel()
    var selectedScreen by remember { mutableStateOf("home") }
    var selectedProduct by remember { mutableStateOf<Product?>(null) }
    var showCheckout by remember { mutableStateOf(false) }
    var showLogin by remember { mutableStateOf(false) }
    var showAddress by remember { mutableStateOf(false) }
    val colorList = listOf(Color.Green, Color.LightGray, Color.Yellow, Color.Blue)
    var selectedColor by remember { mutableStateOf(Color.Green) }

    Scaffold(
//        topBar = {
//            Row(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .height(48.dp)
//                    .background(selectedColor)
//                    .padding(horizontal = 16.dp),
//                verticalAlignment = Alignment.CenterVertically
//            ) {
//
//            }
//        },
        bottomBar = {
            NavigationBar(
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Home") },
                    selected = selectedScreen == "home",
                    onClick = {
                        selectedScreen = "home"
                        selectedProduct = null
                        selectedColor = colorList[0]
                    }
                )
                NavigationBarItem(
                    icon = {
                        BadgedBox(
                            badge = {
                                if (viewModel.cart.isNotEmpty()) {
                                    Badge { Text(viewModel.cart.size.toString()) }
                                }
                            }
                        ) {
                            Icon(Icons.Default.ShoppingCart, contentDescription = "Cart")
                        }
                    },
                    label = { Text("Cart") },
                    selected = selectedScreen == "cart",
                    onClick = {
                        selectedScreen = "cart"
                        selectedProduct = null
                        selectedColor = colorList[1]
1
                    }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                    label = { Text("Profile") },
                    selected = selectedScreen == "profile",
                    onClick = {
                        selectedScreen = "profile"
                        selectedProduct = null
                        selectedColor = colorList[2]

                    }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Settings, contentDescription = "Settings") },
                    label = { Text("Settings") },
                    selected = selectedScreen == "settings",
                    onClick = {
                        selectedScreen = "settings"
                        selectedProduct = null
                        selectedColor = colorList[3]
                    }
                )
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            when {
                selectedProduct != null -> {
                    ProductDetailScreen(
                        product = selectedProduct!!,
                        viewModel = viewModel,
                        onBack = { selectedProduct = null },
                        onBuyNow = {
                            if (viewModel.isLoggedIn) {
                                if (viewModel.shippingAddress != null) {
                                    showCheckout = true
                                } else {
                                    showAddress = true
                                }
                            } else {
                                showLogin = true
                            }
                        }
                    )
                }
                selectedScreen == "home" -> {
                    HomeScreen(
                        viewModel = viewModel,
                        onProductClick = { selectedProduct = it }
                    )
                }
                selectedScreen == "cart" -> {
                    CartScreen(
                        viewModel = viewModel,
                        onCheckout = {
                            if (viewModel.isLoggedIn) {
                                if (viewModel.shippingAddress != null) {
                                    showCheckout = true
                                } else {
                                    showAddress = true
                                }
                            } else {
                                showLogin = true
                            }
                        },
                        onProductClick = { selectedProduct = it }
                    )
                }
                selectedScreen == "profile" -> {
                    ProfileScreen(viewModel = viewModel,sharePreferenceManger, controller)
                }
                selectedScreen == "settings" -> {
                    SettingsScreen(viewModel = viewModel)
                }
            }
        }

        if (showLogin) {
            LoginDialog(
                onDismiss = { showLogin = false },
                onLogin = { email, password ->
                    showLogin = false
                    showAddress = true
                }
            )
        }

        if (showAddress) {
            AddressDialog(
                onDismiss = { showAddress = false },
                onSave = { address ->
                    viewModel.saveAddress(address)
                    showAddress = false
                    showCheckout = true
                }
            )
        }

        if (showCheckout) {
            CheckoutDialog(
                viewModel = viewModel,
                onDismiss = { showCheckout = false },
                onConfirm = {
                    viewModel.clearCart()
                    showCheckout = false
                    selectedScreen = "home"
                }
            )
        }
    }
}