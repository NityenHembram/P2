package com.ndroid.p2.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ndroid.p2.models.LoginResponse
import com.ndroid.p2.utils.SharePreferenceManger

/**
 * Created by Nityen on 23-10-2025.
 */

@Composable
fun PlayListScreen(
    onLogoutClick: () -> Unit = {},
    sharePreferenceManger: SharePreferenceManger,
    loginResponse: LoginResponse? = null
) {
    Scaffold { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Welcome to PlayList Screen!",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(16.dp)
                )

                // Display LoginResponse data if available
                loginResponse?.let { response ->
                    Text(
                        text = "Status: ${response.message}",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Text(
                        text = "Status Code: ${response.statusCode}",
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    response.data?.let { authData ->
                        Text(
                            text = "Access Token: ${authData.access_token.take(20)}...",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Text(
                            text = "Refresh Token: ${authData.refresh_token.take(20)}...",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                } ?: run {
                    Text(
                        text = "No login data available",
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.error
                    )
                }

//                Button(onClick = {
//                    sharedDataViewModel.clearLoginResponse()
//                    onLogoutClick()
//                },
//                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)) {
//                    Text(
//                        text = "Log out",
//                        fontSize = 24.sp,
//                        fontWeight = FontWeight.Bold,
//                        color = MaterialTheme.colorScheme.error,
//                        modifier = Modifier.padding(16.dp)
//                    )
//                }
            }

        }
    }
}
