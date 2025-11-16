package com.ndroid.p2.screens.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ndroid.p2.models.product.Review


/**
 * Created by Nityen on 06-11-2025.
 */


@Composable
fun ReviewItem(review: Review) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF9FAFB))
    ) {
//        Column(modifier = Modifier.padding(12.dp)) {
//            Row(
//                modifier = Modifier.fillMaxWidth(),
//                horizontalArrangement = Arrangement.SpaceBetween
//            ) {
//                Text(text = review.userName, fontWeight = FontWeight.SemiBold)
//                Text(text = review.reviewDate, fontSize = 12.sp, color = Color.Gray)
//            }
//
//            Spacer(modifier = Modifier.height(4.dp))
//
//            Row(verticalAlignment = Alignment.CenterVertically) {
//                repeat(5) { index ->
//                    Icon(
//                        Icons.Default.Star,
//                        contentDescription = null,
//                        tint = if (index < review.rating) Color(0xFFFFC107) else Color.LightGray,
//                        modifier = Modifier.size(16.dp)
//                    )
//                }
//            }
//
//            Spacer(modifier = Modifier.height(8.dp))
//
//            Text(text = review.comment, fontSize = 14.sp, color = Color.DarkGray)
//        }
    }
}