package com.cutq.lk.ui.screens.auth

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cutq.lk.R
import com.cutq.lk.ui.theme.*

@Composable
fun LoginScreen(
    onContinueWithPhone: (String) -> Unit,
    onContinueWithGoogle: () -> Unit,
    onContinueWithFacebook: () -> Unit,
    onContinueWithEmail: () -> Unit,
    onRegisterClick: () -> Unit,
    onBarberRegisterClick: () -> Unit
) {
    var phoneNumber by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CutQBlack)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            // Logo
            Image(
                painter = painterResource(id = R.drawable.cutq_logo),
                contentDescription = "CutQ Logo",
                modifier = Modifier.size(160.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Welcome text
            Text(
                text = "Welcome Back",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = CutQWhite,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Sign in to continue",
                fontSize = 14.sp,
                color = CutQGrey,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(28.dp))

            // Mobile number label
            Text(
                text = "Mobile Number",
                fontSize = 14.sp,
                color = CutQGrey,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Phone input row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Country code box
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = CutQSurface,
                    border = BorderStroke(1.dp, CutQGoldDark),
                    modifier = Modifier
                        .height(54.dp)
                        .width(90.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxSize(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text("🇱🇰", fontSize = 18.sp)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "+94",
                            color = CutQWhite,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                // Phone number field
                OutlinedTextField(
                    value = phoneNumber,
                    onValueChange = {
                        if (it.length <= 9) phoneNumber = it
                    },
                    placeholder = {
                        Text("7X XXX XXXX", color = CutQGrey)
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Phone
                    ),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = CutQGold,
                        unfocusedBorderColor = CutQGoldDark,
                        focusedTextColor = CutQWhite,
                        unfocusedTextColor = CutQWhite,
                        cursorColor = CutQGold,
                        focusedContainerColor = CutQSurface,
                        unfocusedContainerColor = CutQSurface
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Continue Button
            Button(
                onClick = { onContinueWithPhone("+94$phoneNumber".trim()) },
                enabled = phoneNumber.length == 9,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = CutQGold,
                    disabledContainerColor = CutQGoldDark.copy(alpha = 0.3f)
                )
            ) {
                Text(
                    text = "Continue",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = CutQBlack
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Divider OR
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    color = CutQSurfaceVariant
                )
                Text(
                    text = "  or  ",
                    color = CutQGrey,
                    fontSize = 14.sp
                )
                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    color = CutQSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Google Button
            SocialLoginButton(
                text = "Continue with Google",
                iconRes = R.drawable.ic_google,
                onClick = onContinueWithGoogle
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Facebook Button
            SocialLoginButton(
                text = "Continue with Facebook",
                iconRes = R.drawable.ic_facebook,
                onClick = onContinueWithFacebook
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Email Button
            SocialLoginButton(
                text = "Continue with Email",
                iconRes = R.drawable.ic_email,
                onClick = onContinueWithEmail
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Register link
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Don't have an account? ",
                    color = CutQGrey,
                    fontSize = 15.sp
                )
                TextButton(onClick = onRegisterClick) {
                    Text(
                        text = "Sign Up",
                        color = CutQGold,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Barber Register Button
            OutlinedButton(
                onClick = onBarberRegisterClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, CutQGoldDark),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = CutQSurface
                )
            ) {
                Text(
                    text = "Register as a Barber or Shop",
                    color = CutQGold,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun SocialLoginButton(
    text: String,
    iconRes: Int,
    onClick: () -> Unit
) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, CutQSurfaceVariant),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = CutQSurface
        )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = text,
                color = CutQWhite,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}