package com.ndroid.p2.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ndroid.p2.screens.viewmodel.HomeViewModel

@Composable
fun CheckoutDialog(
    viewModel: HomeViewModel,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
                     Text("Order Confirmation")
                },
        text = {
            Column {
                Text("Order Summary", fontWeight = FontWeight.SemiBold)

                Spacer(modifier = Modifier.height(8.dp))

                viewModel.cart.forEach { item ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("${item.product.name} x${item.quantity}")
                        Text("${String.format("%.2f", item.product.price * item.quantity)}")
                    }
                }

                Divider(modifier = Modifier.padding(vertical = 8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Total", fontWeight = FontWeight.Bold)
                    Text(
                        "${String.format("%.2f", viewModel.getCartTotal())}",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF6366F1)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text("Shipping To:", fontWeight = FontWeight.SemiBold)
                viewModel.shippingAddress?.let { address ->
                    Text(address.street, fontSize = 14.sp)
                    Text("${address.city}, ${address.state} ${address.zipCode}", fontSize = 14.sp)
                    Text(address.country, fontSize = 14.sp)
                }
            }
        },
        confirmButton = {
            Button(onClick = onConfirm) {
                Text("Confirm Order")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}