package com.cutq.lk.ui.screens.auth

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    onRegisterClick: (String, String, String, String) -> Unit,
    onBackClick: () -> Unit
) {
    var fullName by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }

    val sriLankaCities = listOf(
        "Colombo", "Negombo", "Kandy", "Galle", "Matara",
        "Jaffna", "Trincomalee", "Batticaloa", "Anuradhapura",
        "Ratnapura", "Kurunegala", "Badulla", "Kalutara",
        "Gampaha", "Hambantota", "Polonnaruwa", "Ampara"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CutQBlack)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(52.dp))

            // Top bar with back button
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = CutQGold
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Create Account",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = CutQWhite
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Logo
            Image(
                painter = painterResource(id = R.drawable.cutq_logo),
                contentDescription = "CutQ Logo",
                modifier = Modifier.size(100.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Join CutQ today",
                fontSize = 16.sp,
                color = CutQGrey,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Full Name
            Text(
                text = "Full Name",
                fontSize = 14.sp,
                color = CutQGrey,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = fullName,
                onValueChange = { fullName = it },
                placeholder = { Text("John Silva", color = CutQGrey) },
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

            Spacer(modifier = Modifier.height(16.dp))

            // Mobile Number
            Text(
                text = "Mobile Number",
                fontSize = 14.sp,
                color = CutQGrey,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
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

                OutlinedTextField(
                    value = phoneNumber,
                    onValueChange = {
                        if (it.length <= 9) phoneNumber = it
                    },
                    placeholder = { Text("7X XXX XXXX", color = CutQGrey) },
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

            Spacer(modifier = Modifier.height(16.dp))

            // Email
            Text(
                text = "Email Address (Optional)",
                fontSize = 14.sp,
                color = CutQGrey,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                placeholder = { Text("example@email.com", color = CutQGrey) },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email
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

            Spacer(modifier = Modifier.height(16.dp))

            // City Dropdown
            Text(
                text = "City",
                fontSize = 14.sp,
                color = CutQGrey,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded },
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = city,
                    onValueChange = {},
                    readOnly = true,
                    placeholder = { Text("Select your city", color = CutQGrey) },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = CutQGold,
                        unfocusedBorderColor = CutQGoldDark,
                        focusedTextColor = CutQWhite,
                        unfocusedTextColor = CutQWhite,
                        cursorColor = CutQGold,
                        focusedContainerColor = CutQSurface,
                        unfocusedContainerColor = CutQSurface,
                        focusedTrailingIconColor = CutQGold,
                        unfocusedTrailingIconColor = CutQGrey
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .menuAnchor(MenuAnchorType.PrimaryNotEditable, true)
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false },
                    modifier = Modifier.background(CutQSurface)
                ) {
                    sriLankaCities.forEach { cityName ->
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = cityName,
                                    color = CutQWhite,
                                    fontSize = 14.sp
                                )
                            },
                            onClick = {
                                city = cityName
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Register Button
            Button(
                onClick = {
                    onRegisterClick(fullName, "+94$phoneNumber", email, city)
                },
                enabled = fullName.isNotEmpty() &&
                        phoneNumber.length == 9 &&
                        city.isNotEmpty(),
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
                    text = "Create Account",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = CutQBlack
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Already have account
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 32.dp)
            ) {
                Text(
                    text = "Already have an account? ",
                    color = CutQGrey,
                    fontSize = 15.sp
                )
                TextButton(onClick = onBackClick) {
                    Text(
                        text = "Login",
                        color = CutQGold,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}