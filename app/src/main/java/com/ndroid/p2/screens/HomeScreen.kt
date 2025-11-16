package com.ndroid.p2.screens

import android.graphics.drawable.shapes.RoundRectShape
import android.widget.Toolbar
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.AlertDialogDefaults.containerColor
import androidx.compose.material3.Button
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.tooling.preview.Preview
import com.exyte.animatednavbar.AnimatedNavigationBar
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ndroid.p2.models.product.Product
import com.ndroid.p2.screens.components.ProductCard
import com.ndroid.p2.screens.viewmodel.HomeViewModel


/**
 * Created by Nityen on 14-10-2025.
 */


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onProductClick: (Product) -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val categories = viewModel.getCategories()
    val filteredProducts = viewModel.getFilteredProducts()

    Column(
        modifier = Modifier
            .fillMaxSize().background(Color.DarkGray)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .background(Color.Green)
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Shopping App",
                fontWeight = FontWeight.W300,
                color = Color.Black,
                fontSize = 20.sp
            )
        }
        LazyRow(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categories) { category ->
                FilterChip(
                    selected = viewModel.selectedCategory == category,
                    onClick = { viewModel.selectedCategory = category },
                    label = { Text(category) }
                )
            }
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(filteredProducts) { product ->
                ProductCard(
                    product = product,
                    viewModel = viewModel,
                    onClick = { onProductClick(product) }
                )
            }
        }
    }
}

@Composable
fun CustomNavBar(){
//    NavigationBar(
//        modifier = Modifier,
//        containerColor = NavigationBarDefaults.containerColor,
//        contentColor = MaterialTheme.colorScheme.contentColorFor(containerColor)
//        , tonalElevation = NavigationBarDefaults.Elevation
//
//
//    ) {
//
//    }

    var selectedIndex by remember { mutableIntStateOf(0) }
    AnimatedNavigationBar(selectedIndex = selectedIndex,
        barColor = Color.Gray) {
        Button(onClick = {
            selectedIndex = 0
        }) { Text("1") }
        Button(onClick = {
            selectedIndex = 1

        }) { Text("2") }
        Button(onClick = {
            selectedIndex = 2

        }) { Text("3") }
        Button(onClick = {
            selectedIndex = 3

        }) { Text("4") }
        Button(onClick = {
            selectedIndex = 4

        }) { Text("5") }
    }
}









//@Composable
//fun ShoppingAppTheme(content: @Composable () -> Unit) {
//    MaterialTheme(
//        colorScheme = lightColorScheme(
//            primary = Color(0xFF6366F1),
//            secondary = Color(0xFF8B5CF6),
//            background = Color(0xFFF9FAFB),
//            surface = Color.White
//        ),
//        content = content
//    )
//}



