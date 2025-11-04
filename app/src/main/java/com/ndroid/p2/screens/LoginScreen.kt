package com.ndroid.p2.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.ClickableText
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Password
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.ndroid.p2.network.NetworkResult
import com.ndroid.p2.utils.SharePreferenceManger
import com.ndroid.p2.utils.Utilies.Companion.isEmailValid
import com.ndroid.p2.screens.viewmodel.LoginScreenViewmodel

/**
 * Created by Nityen on 16-10-2025.
 */

@Composable
fun LoginScreen(
    viewmodel: LoginScreenViewmodel = hiltViewModel(),
    onNavigateToPlayList: () -> Unit = {},
    sharePreferenceManger: SharePreferenceManger
) {

    var emailText by remember { mutableStateOf("") }
    var passwordText by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var showPasswordError = remember { mutableStateOf(false) }
    var showEmptyEmailError = remember { mutableStateOf(false) }


    // Collect login state
    val loginState by viewmodel.loginState.collectAsState()

    // Handle login state changes
    LaunchedEffect(loginState) {
        when (val currentState = loginState) {
            is NetworkResult.Success -> {
                val loginResponse = currentState.data
                // Store login response in shared ViewModel
                sharePreferenceManger.saveLoginData(loginResponse)
                onNavigateToPlayList()
                viewmodel.resetLoginState()
            }

            is NetworkResult.Error -> {
                // Error handling will be shown in UI
            }

            NetworkResult.Loading -> {
                // Loading state will be shown in UI
            }

            null -> {
                // Initial state
            }
        }
    }




    Scaffold() { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color(0xFFc31432),
                            Color(0xff240b36),
                        ),
                        center = Offset.Infinite,
                        radius = 2000f,
                        tileMode = TileMode.Clamp
                    )
                )
        ) {

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .height(800.dp)
                    .padding(horizontal = 20.dp, vertical = 100.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0, 0, 0, 30))
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "LOG IN",
                        fontSize = 50.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                        modifier = Modifier.padding(vertical = 30.dp)
                    )

                    Column(modifier = Modifier.padding(top = 50.dp, start = 14.dp, end = 14.dp)) {
                        Text(
                            text = "Email",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            modifier = Modifier.padding(vertical = 10.dp)
                        )
                        TextField(
                            value = emailText,
                            onValueChange = {
                                emailText = it
                                showEmptyEmailError.value = false
                            },
                            textStyle = TextStyle(
                                fontSize = 15.sp,
                                fontWeight = FontWeight.ExtraBold
                            ),
                            colors = TextFieldDefaults.colors(
                                unfocusedContainerColor = Color(255, 255, 255, 100),
                                unfocusedIndicatorColor = Color.Transparent,
                                unfocusedTextColor = Color.White,
                                cursorColor = Color.Black,
                                focusedTextColor = Color.White,
                                unfocusedLabelColor = Color.White
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth(),
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Email,
                                imeAction = ImeAction.Next
                            ),
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Filled.Email,
                                    contentDescription = "Email Icon",
                                    tint = Color.White
                                )
                            }
                        )
                        if (!emailText.isEmailValid() && emailText.isNotBlank()) {
                            Text(
                                "Please enter a valid email", fontSize = 12.sp,
                                color = Color.Red
                            )
                        }
                        if (showEmptyEmailError.value) {
                            Text(
                                "Please enter email.", fontSize = 12.sp,
                                color = Color.Red
                            )
                        }
                    }

                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "Password",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            modifier = Modifier.padding(vertical = 10.dp)
                        )
                        TextField(
                            value = passwordText,
                            onValueChange = {
                                passwordText = it
                                showPasswordError.value = false
                            },
                            textStyle = TextStyle(
                                fontSize = 15.sp,
                                fontWeight = FontWeight.ExtraBold
                            ),
                            colors = TextFieldDefaults.colors(
                                unfocusedContainerColor = Color(255, 255, 255, 100),
                                unfocusedTextColor = Color.White,
                                unfocusedIndicatorColor = Color.Transparent,
                                cursorColor = Color.Black,
                                focusedTextColor = Color.White,
                                unfocusedLabelColor = Color.White
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth(),
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Password,
                                imeAction = ImeAction.Done
                            ),
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Filled.Password,
                                    contentDescription = "Password Icon",
                                    tint = Color.White
                                )
                            },
                            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                            trailingIcon = {
                                val image = if (passwordVisible)
                                    Icons.Filled.Visibility
                                else Icons.Filled.VisibilityOff

                                Icon(
                                    imageVector = image,
                                    contentDescription = if (passwordVisible) "Hide password" else "Show password",
                                    tint = Color.White,
                                    modifier = Modifier
                                        .clickable { passwordVisible = !passwordVisible }
                                )
                            }
                        )

                        if (showPasswordError.value) {
                            Text(
                                "Please enter password.", fontSize = 12.sp,
                                color = Color.Red
                            )
                        }
                    }

                    // Error message display
                    if (loginState is NetworkResult.Error) {
                        Text(
                            text = (loginState as NetworkResult.Error).message ?: "Login failed",
                            color = Color.Red,
                            fontSize = 14.sp,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }

                    Button(
                        onClick = {
                            if (emailText.isNotBlank() && passwordText.isNotBlank()) {
                                viewmodel.doLogin(emailText, passwordText)
                            }
                            if(passwordText.isBlank()) {
                                showPasswordError.value = true
                            }
                            if(emailText.isBlank()){
                                showEmptyEmailError.value = true
                            }
                        },
                        enabled = loginState !is NetworkResult.Loading,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp)
                            .height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xff240b36),
                            contentColor = Color.White
                        )
                    ) {
                        when (loginState) {
                            is NetworkResult.Loading -> {
                                Text("Logging in...")
                            }

                            else -> {
                                Text("Log in")
                            }
                        }
                    }

                    RegisterText {}

                }
            }
        }
    }
}


@Composable
fun RegisterText(onRegisterClick: () -> Unit) {

    val text = buildAnnotatedString {
        append("Don't have an account? ")

        // Start an annotation for the clickable part
        pushStringAnnotation(tag = "REGISTER", annotation = "register")

        // Apply style only to “Register”
        withStyle(
            style = SpanStyle(
                color = Color(0xFF6DD5ED), // your accent color
                fontWeight = FontWeight.Bold,
                textDecoration = TextDecoration.Underline
            )
        ) {
            append("Register")
        }

        // End the annotation
        pop()
    }

    ClickableText(
        text = text,
        onClick = { offset ->
            text.getStringAnnotations(tag = "REGISTER", start = offset, end = offset)
                .firstOrNull()?.let {
                    onRegisterClick()
                }
        },
        style = MaterialTheme.typography.bodyMedium.copy(
            color = Color.White,
            fontSize = 16.sp
        ),
        modifier = Modifier.padding(top = 16.dp)
    )
}