package com.cutq.lk.ui.screens.profile

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.cutq.lk.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfileScreen(
    currentName: String = "Krishanthan",
    currentPhone: String = "+94 77 000 0001",
    currentCity: String = "Negombo",
    currentEmail: String = "",
    onBackClick: () -> Unit = {},
    onSaveClick: (String, String, String) -> Unit = { _, _, _ -> }
) {
    var name by remember { mutableStateOf(currentName) }
    var city by remember { mutableStateOf(currentCity) }
    var email by remember { mutableStateOf(currentEmail) }
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }
    var cityExpanded by remember { mutableStateOf(false) }
    var isSaving by remember { mutableStateOf(false) }

    val cities = listOf(
        "Colombo", "Negombo", "Kandy", "Galle", "Matara",
        "Jaffna", "Trincomalee", "Batticaloa", "Anuradhapura",
        "Ratnapura", "Kurunegala", "Badulla", "Kalutara",
        "Gampaha", "Hambantota", "Polonnaruwa", "Ampara",
        "Dehiwala", "Wellawatta", "Mount Lavinia"
    )

    // Image picker launcher
    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        selectedImageUri = uri
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CutQBlack)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .imePadding()
        ) {
            Spacer(modifier = Modifier.height(52.dp))

            // Top bar
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier
                        .size(38.dp)
                        .background(CutQSurface, RoundedCornerShape(10.dp))
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = CutQGold,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Text(
                    text = "Edit Profile",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = CutQWhite
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Profile photo picker
            Box(
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                // Avatar
                Box(
                    modifier = Modifier
                        .size(90.dp)
                        .clip(CircleShape)
                        .background(CutQSurfaceVariant)
                        .border(2.5.dp, CutQGold, CircleShape)
                        .clickable { imagePickerLauncher.launch("image/*") },
                    contentAlignment = Alignment.Center
                ) {
                    if (selectedImageUri != null) {
                        AsyncImage(
                            model = selectedImageUri,
                            contentDescription = "Profile Photo",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = null,
                            tint = CutQGold,
                            modifier = Modifier.size(44.dp)
                        )
                    }
                }

                // Camera button
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(CutQGold)
                        .border(2.dp, CutQBlack, CircleShape)
                        .align(Alignment.BottomEnd)
                        .clickable { imagePickerLauncher.launch("image/*") },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.CameraAlt,
                        contentDescription = "Change Photo",
                        tint = CutQBlack,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Tap to change photo",
                fontSize = 11.sp,
                color = CutQGrey,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Full Name
            EditFieldLabel("FULL NAME")
            Spacer(modifier = Modifier.height(6.dp))
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                placeholder = { Text("Enter your name", color = CutQGrey) },
                leadingIcon = {
                    Icon(
                        Icons.Default.Person,
                        contentDescription = null,
                        tint = CutQGold,
                        modifier = Modifier.size(18.dp)
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = editFieldColors(),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Phone Number — locked
            EditFieldLabel("PHONE NUMBER")
            Spacer(modifier = Modifier.height(6.dp))
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = CutQSurface,
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        CutQSurfaceVariant,
                        RoundedCornerShape(12.dp)
                    )
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        Icons.Default.Phone,
                        contentDescription = null,
                        tint = CutQGrey,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = currentPhone,
                        fontSize = 14.sp,
                        color = CutQGrey,
                        modifier = Modifier.weight(1f)
                    )
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = CutQSurfaceVariant
                    ) {
                        Row(
                            modifier = Modifier.padding(
                                horizontal = 6.dp, vertical = 3.dp
                            ),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Icon(
                                Icons.Default.Lock,
                                contentDescription = null,
                                tint = CutQGrey,
                                modifier = Modifier.size(10.dp)
                            )
                            Text(
                                "Fixed",
                                fontSize = 10.sp,
                                color = CutQGrey
                            )
                        }
                    }
                }
            }
            Text(
                text = "Phone number cannot be changed",
                fontSize = 10.sp,
                color = CutQGrey,
                modifier = Modifier.padding(start = 4.dp, top = 4.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // City dropdown
            EditFieldLabel("CITY")
            Spacer(modifier = Modifier.height(6.dp))
            ExposedDropdownMenuBox(
                expanded = cityExpanded,
                onExpandedChange = { cityExpanded = !cityExpanded }
            ) {
                OutlinedTextField(
                    value = city,
                    onValueChange = {},
                    readOnly = true,
                    leadingIcon = {
                        Icon(
                            Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = CutQGold,
                            modifier = Modifier.size(18.dp)
                        )
                    },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults
                            .TrailingIcon(expanded = cityExpanded)
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = editFieldColors(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(
                            MenuAnchorType.PrimaryNotEditable,
                            true
                        )
                )
                ExposedDropdownMenu(
                    expanded = cityExpanded,
                    onDismissRequest = { cityExpanded = false },
                    modifier = Modifier.background(CutQSurface)
                ) {
                    cities.forEach { cityName ->
                        DropdownMenuItem(
                            text = {
                                Text(
                                    cityName,
                                    color = CutQWhite,
                                    fontSize = 14.sp
                                )
                            },
                            onClick = {
                                city = cityName
                                cityExpanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Email optional
            EditFieldLabel("EMAIL (OPTIONAL)")
            Spacer(modifier = Modifier.height(6.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                placeholder = {
                    Text("Add email address", color = CutQGrey)
                },
                leadingIcon = {
                    Icon(
                        Icons.Default.Email,
                        contentDescription = null,
                        tint = CutQGold,
                        modifier = Modifier.size(18.dp)
                    )
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email
                ),
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = editFieldColors(),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Save button
            Button(
                onClick = {
                    isSaving = true
                    onSaveClick(name, city, email)
                },
                enabled = name.isNotEmpty() && !isSaving,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = CutQGold,
                    disabledContainerColor = CutQGoldDark.copy(alpha = 0.3f)
                )
            ) {
                if (isSaving) {
                    CircularProgressIndicator(
                        color = CutQBlack,
                        modifier = Modifier.size(22.dp),
                        strokeWidth = 2.dp
                    )
                } else {
                    Text(
                        "Save Changes",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = CutQBlack
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun EditFieldLabel(text: String) {
    Text(
        text = text,
        fontSize = 10.sp,
        color = CutQGrey,
        letterSpacing = 0.5.sp,
        modifier = Modifier.padding(start = 4.dp)
    )
}

@Composable
fun editFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = CutQGold,
    unfocusedBorderColor = CutQGoldDark,
    focusedTextColor = CutQWhite,
    unfocusedTextColor = CutQWhite,
    cursorColor = CutQGold,
    focusedContainerColor = CutQSurface,
    unfocusedContainerColor = CutQSurface,
    focusedLeadingIconColor = CutQGold,
    unfocusedLeadingIconColor = CutQGold,
    focusedTrailingIconColor = CutQGold,
    unfocusedTrailingIconColor = CutQGrey
)