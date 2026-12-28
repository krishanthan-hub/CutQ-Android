package com.cutq.lk.ui.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cutq.lk.ui.theme.*

data class ServiceItem(
    val name: String = "",
    val price: String = "",
    val duration: String = ""
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarberRegisterScreen(
    onBackClick: () -> Unit,
    onRegisterSuccess: () -> Unit
) {
    var currentStep by remember { mutableStateOf(1) }

    // Step 1
    var fullName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    // Step 2
    var shopName by remember { mutableStateOf("") }
    var shopAddress by remember { mutableStateOf("") }
    var shopCity by remember { mutableStateOf("") }
    var shopPhone by remember { mutableStateOf("") }
    var cityExpanded by remember { mutableStateOf(false) }

    // Step 3
    var openTime by remember { mutableStateOf("09:00 AM") }
    var closeTime by remember { mutableStateOf("09:00 PM") }
    val workingDays = remember {
        mutableStateListOf(true, true, true, true, true, true, false)
    }
    val dayNames = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
    var openTimeExpanded by remember { mutableStateOf(false) }
    var closeTimeExpanded by remember { mutableStateOf(false) }

    // Step 4
    val services = remember {
        mutableStateListOf(ServiceItem("Hair Cut", "500", "30"))
    }

    val cities = listOf(
        "Colombo", "Dehiwala", "Wellawatta", "Negombo",
        "Kandy", "Galle", "Matara", "Jaffna", "Batticaloa",
        "Kurunegala", "Ratnapura", "Anuradhapura", "Badulla",
        "Kalutara", "Hambantota", "Polonnaruwa", "Ampara"
    )

    val timeSlots = listOf(
        "06:00 AM", "07:00 AM", "08:00 AM", "09:00 AM",
        "10:00 AM", "11:00 AM", "12:00 PM", "01:00 PM",
        "02:00 PM", "03:00 PM", "04:00 PM", "05:00 PM",
        "06:00 PM", "07:00 PM", "08:00 PM", "09:00 PM",
        "10:00 PM", "11:00 PM", "12:00 AM"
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
                .imePadding()
                .padding(horizontal = 24.dp)
        ) {
            Spacer(modifier = Modifier.height(52.dp))

            // Top bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier
                        .size(40.dp)
                        .background(CutQSurface, RoundedCornerShape(10.dp))
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = CutQGold,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Barber Registration",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = CutQWhite
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Progress bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                repeat(4) { index ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(4.dp)
                            .background(
                                if (index < currentStep) CutQGold
                                else CutQSurfaceVariant,
                                RoundedCornerShape(4.dp)
                            )
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Step labels
            Row(modifier = Modifier.fillMaxWidth()) {
                listOf("Personal", "Shop", "Hours", "Services")
                    .forEachIndexed { index, label ->
                        Text(
                            text = label,
                            fontSize = 13.sp,
                            color = if (index < currentStep)
                                CutQGold else CutQGrey,
                            modifier = Modifier.weight(1f)
                        )
                    }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Step content
            when (currentStep) {

                1 -> {
                    StepHeader(
                        title = "Personal Details",
                        subtitle = "Tell us about yourself"
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    BarberField(
                        label = "Full Name",
                        value = fullName,
                        placeholder = "John Silva",
                        onValueChange = { fullName = it }
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    BarberField(
                        label = "Mobile Number",
                        value = phone,
                        placeholder = "07X XXX XXXX",
                        onValueChange = { if (it.length <= 10) phone = it },
                        keyboardType = KeyboardType.Phone
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    BarberField(
                        label = "Email Address",
                        value = email,
                        placeholder = "you@email.com",
                        onValueChange = { email = it },
                        keyboardType = KeyboardType.Email
                    )
                }

                2 -> {
                    StepHeader(
                        title = "Shop Details",
                        subtitle = "Tell us about your shop"
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    BarberField(
                        label = "Shop Name",
                        value = shopName,
                        placeholder = "e.g. Royal Cuts",
                        onValueChange = { shopName = it }
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    BarberField(
                        label = "Shop Address",
                        value = shopAddress,
                        placeholder = "e.g. 15/A Kawdana Rd",
                        onValueChange = { shopAddress = it }
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        "City",
                        fontSize = 13.sp,
                        color = CutQGrey,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    ExposedDropdownMenuBox(
                        expanded = cityExpanded,
                        onExpandedChange = { cityExpanded = !cityExpanded }
                    ) {
                        OutlinedTextField(
                            value = shopCity,
                            onValueChange = {},
                            readOnly = true,
                            placeholder = {
                                Text("Select city", color = CutQGrey)
                            },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults
                                    .TrailingIcon(expanded = cityExpanded)
                            },
                            shape = RoundedCornerShape(12.dp),
                            colors = barberFieldColors(),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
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
                            cities.forEach { city ->
                                DropdownMenuItem(
                                    text = {
                                        Text(city, color = CutQWhite,
                                            fontSize = 14.sp)
                                    },
                                    onClick = {
                                        shopCity = city
                                        cityExpanded = false
                                    }
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    BarberField(
                        label = "Shop Phone Number",
                        value = shopPhone,
                        placeholder = "07X XXX XXXX",
                        onValueChange = {
                            if (it.length <= 10) shopPhone = it
                        },
                        keyboardType = KeyboardType.Phone
                    )
                }

                3 -> {
                    StepHeader(
                        title = "Working Hours",
                        subtitle = "Set your shop schedule"
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Open time
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                "Opening Time",
                                fontSize = 13.sp,
                                color = CutQGrey
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            ExposedDropdownMenuBox(
                                expanded = openTimeExpanded,
                                onExpandedChange = {
                                    openTimeExpanded = !openTimeExpanded
                                }
                            ) {
                                OutlinedTextField(
                                    value = openTime,
                                    onValueChange = {},
                                    readOnly = true,
                                    trailingIcon = {
                                        ExposedDropdownMenuDefaults
                                            .TrailingIcon(
                                                expanded = openTimeExpanded
                                            )
                                    },
                                    shape = RoundedCornerShape(12.dp),
                                    colors = barberFieldColors(),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(54.dp)
                                        .menuAnchor(
                                            MenuAnchorType.PrimaryNotEditable,
                                            true
                                        )
                                )
                                ExposedDropdownMenu(
                                    expanded = openTimeExpanded,
                                    onDismissRequest = {
                                        openTimeExpanded = false
                                    },
                                    modifier = Modifier.background(CutQSurface)
                                ) {
                                    timeSlots.forEach { time ->
                                        DropdownMenuItem(
                                            text = {
                                                Text(
                                                    time,
                                                    color = CutQWhite,
                                                    fontSize = 13.sp
                                                )
                                            },
                                            onClick = {
                                                openTime = time
                                                openTimeExpanded = false
                                            }
                                        )
                                    }
                                }
                            }
                        }

                        // Close time
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                "Closing Time",
                                fontSize = 13.sp,
                                color = CutQGrey
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            ExposedDropdownMenuBox(
                                expanded = closeTimeExpanded,
                                onExpandedChange = {
                                    closeTimeExpanded = !closeTimeExpanded
                                }
                            ) {
                                OutlinedTextField(
                                    value = closeTime,
                                    onValueChange = {},
                                    readOnly = true,
                                    trailingIcon = {
                                        ExposedDropdownMenuDefaults
                                            .TrailingIcon(
                                                expanded = closeTimeExpanded
                                            )
                                    },
                                    shape = RoundedCornerShape(12.dp),
                                    colors = barberFieldColors(),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(54.dp)
                                        .menuAnchor(
                                            MenuAnchorType.PrimaryNotEditable,
                                            true
                                        )
                                )
                                ExposedDropdownMenu(
                                    expanded = closeTimeExpanded,
                                    onDismissRequest = {
                                        closeTimeExpanded = false
                                    },
                                    modifier = Modifier.background(CutQSurface)
                                ) {
                                    timeSlots.forEach { time ->
                                        DropdownMenuItem(
                                            text = {
                                                Text(
                                                    time,
                                                    color = CutQWhite,
                                                    fontSize = 13.sp
                                                )
                                            },
                                            onClick = {
                                                closeTime = time
                                                closeTimeExpanded = false
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        "Working Days",
                        fontSize = 13.sp,
                        color = CutQGrey,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        dayNames.forEachIndexed { index, day ->
                            Surface(
                                onClick = {
                                    workingDays[index] = !workingDays[index]
                                },
                                shape = RoundedCornerShape(8.dp),
                                color = if (workingDays[index])
                                    CutQGold else CutQSurface,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(40.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = day,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (workingDays[index])
                                            CutQBlack else CutQGrey
                                    )
                                }
                            }
                        }
                    }
                }

                4 -> {
                    StepHeader(
                        title = "Your Services",
                        subtitle = "Add the services you offer"
                    )
                    Spacer(modifier = Modifier.height(24.dp))

                    services.forEachIndexed { index, service ->
                        ServiceRow(
                            service = service,
                            onUpdate = { services[index] = it },
                            onDelete = {
                                if (services.size > 1)
                                    services.removeAt(index)
                            }
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                    }

                    OutlinedButton(
                        onClick = { services.add(ServiceItem()) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp, CutQGoldDark
                        ),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = CutQSurface
                        )
                    ) {
                        Icon(
                            Icons.Default.Add,
                            contentDescription = null,
                            tint = CutQGold,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "Add Another Service",
                            color = CutQGold,
                            fontSize = 14.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Navigation buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (currentStep > 1) {
                    OutlinedButton(
                        onClick = { currentStep-- },
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp),
                        shape = RoundedCornerShape(12.dp),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp, CutQGoldDark
                        ),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = CutQSurface
                        )
                    ) {
                        Text(
                            "Back",
                            color = CutQGold,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                Button(
                    onClick = {
                        if (currentStep < 4) currentStep++
                        else onRegisterSuccess()
                    },
                    enabled = isStepValid(
                        currentStep, fullName, phone,
                        shopName, shopAddress, shopCity, services
                    ),
                    modifier = Modifier
                        .weight(if (currentStep > 1) 2f else 1f)
                        .height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CutQGold,
                        disabledContainerColor = CutQGoldDark.copy(alpha = 0.3f)
                    )
                ) {
                    Text(
                        text = if (currentStep == 4)
                            "Complete Registration" else "Next →",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = CutQBlack
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

fun isStepValid(
    step: Int,
    fullName: String,
    phone: String,
    shopName: String,
    shopAddress: String,
    shopCity: String,
    services: List<ServiceItem>
): Boolean = when (step) {
    1 -> fullName.isNotEmpty() && phone.length >= 9
    2 -> shopName.isNotEmpty() &&
            shopAddress.isNotEmpty() &&
            shopCity.isNotEmpty()
    3 -> true
    4 -> services.all {
        it.name.isNotEmpty() && it.price.isNotEmpty()
    }
    else -> false
}

@Composable
fun StepHeader(title: String, subtitle: String) {
    Text(
        title,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = CutQGold
    )
    Spacer(modifier = Modifier.height(4.dp))
    Text(subtitle, fontSize = 13.sp, color = CutQGrey)
}

@Composable
fun BarberField(
    label: String,
    value: String,
    placeholder: String,
    onValueChange: (String) -> Unit,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    Text(
        label,
        fontSize = 13.sp,
        color = CutQGrey,
        modifier = Modifier.fillMaxWidth()
    )
    Spacer(modifier = Modifier.height(8.dp))
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder, color = CutQGrey) },
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        colors = barberFieldColors(),
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp)
    )
}

@Composable
fun barberFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = CutQGold,
    unfocusedBorderColor = CutQGoldDark,
    focusedTextColor = CutQWhite,
    unfocusedTextColor = CutQWhite,
    cursorColor = CutQGold,
    focusedContainerColor = CutQSurface,
    unfocusedContainerColor = CutQSurface,
    focusedTrailingIconColor = CutQGold,
    unfocusedTrailingIconColor = CutQGrey
)

@Composable
fun ServiceRow(
    service: ServiceItem,
    onUpdate: (ServiceItem) -> Unit,
    onDelete: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = CutQSurface,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            OutlinedTextField(
                value = service.name,
                onValueChange = { onUpdate(service.copy(name = it)) },
                placeholder = {
                    Text(
                        "Service name e.g. Hair Cut",
                        color = CutQGrey
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(10.dp),
                colors = barberFieldColors(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = service.price,
                    onValueChange = { onUpdate(service.copy(price = it)) },
                    placeholder = {
                        Text("Price (LKR)", color = CutQGrey)
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    colors = barberFieldColors(),
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                )
                OutlinedTextField(
                    value = service.duration,
                    onValueChange = {
                        onUpdate(service.copy(duration = it))
                    },
                    placeholder = { Text("Mins", color = CutQGrey) },
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    colors = barberFieldColors(),
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                )
                IconButton(onClick = onDelete) {
                    Icon(
                        Icons.Default.Delete,
                        contentDescription = "Delete",
                        tint = CutQError
                    )
                }
            }
        }
    }
}