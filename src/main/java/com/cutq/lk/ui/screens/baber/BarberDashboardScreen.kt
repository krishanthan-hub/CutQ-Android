package com.cutq.lk.ui.screens.barber

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cutq.lk.ui.theme.*

data class BookingRequest(
    val id: String,
    val customerName: String,
    val service: String,
    val requestedTime: String,
    val date: String,
    val status: String,
    val isNightBooking: Boolean = false
)

@Composable
fun BarberDashboardScreen(
    shopName: String = "Royal Cuts",
    onSignOut: () -> Unit = {}
) {
    // Sample data — will come from Firestore later
    val pendingBookings = remember {
        mutableStateListOf(
            BookingRequest(
                "1", "Kasun Perera", "Hair Cut",
                "10:00 AM", "Today", "pending", true
            ),
            BookingRequest(
                "2", "Nuwan Silva", "Shaving",
                "11:30 AM", "Today", "pending", false
            ),
            BookingRequest(
                "3", "Amal Jayawardena", "Massage",
                "02:00 PM", "Today", "pending", false
            )
        )
    }

    val confirmedBookings = remember {
        listOf(
            BookingRequest(
                "4", "Ashan Fernando", "Hair Cut",
                "09:00 AM", "Today", "confirmed"
            ),
            BookingRequest(
                "5", "Ravi Kumara", "Shaving",
                "09:30 AM", "Today", "confirmed"
            )
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CutQBlack)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {

            // Top bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp)
                    .padding(top = 36.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        "Good morning,",
                        fontSize = 12.sp,
                        color = CutQGrey
                    )
                    Text(
                        "$shopName ✂️",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = CutQWhite
                    )
                }
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(CutQSurface)
                        .border(1.5.dp, CutQGold, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Person,
                        contentDescription = "Profile",
                        tint = CutQGold,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            // Stats row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                StatCard(
                    value = pendingBookings.size.toString(),
                    label = "Pending",
                    color = CutQGold,
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    value = confirmedBookings.size.toString(),
                    label = "Confirmed",
                    color = Color(0xFF4CAF50),
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    value = (pendingBookings.size +
                            confirmedBookings.size).toString(),
                    label = "Today",
                    color = CutQWhite,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Booking list
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 90.dp)
            ) {
                // Pending section
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "Pending Requests",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = CutQWhite
                        )
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = CutQGold
                        ) {
                            Text(
                                "${pendingBookings.size} new",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = CutQBlack,
                                modifier = Modifier.padding(
                                    horizontal = 10.dp,
                                    vertical = 4.dp
                                )
                            )
                        }
                    }
                }

                items(pendingBookings) { booking ->
                    PendingBookingCard(
                        booking = booking,
                        onAccept = {
                            pendingBookings.remove(booking)
                        },
                        onReject = {
                            pendingBookings.remove(booking)
                        }
                    )
                }

                // Confirmed section
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Confirmed Today",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = CutQWhite
                    )
                }

                items(confirmedBookings) { booking ->
                    ConfirmedBookingCard(booking = booking)
                }
            }
        }

        // Bottom navigation
        BarberBottomNav(
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Composable
fun StatCard(
    value: String,
    label: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = CutQSurface,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                value,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = color
            )
            Text(
                label,
                fontSize = 11.sp,
                color = CutQGrey
            )
        }
    }
}

@Composable
fun PendingBookingCard(
    booking: BookingRequest,
    onAccept: () -> Unit,
    onReject: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = CutQSurface,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .border(
                    width = 0.dp,
                    color = Color.Transparent,
                    shape = RoundedCornerShape(12.dp)
                )
        ) {
            // Gold left border effect
            Row {
                Box(
                    modifier = Modifier
                        .width(3.dp)
                        .height(100.dp)
                        .background(
                            CutQGold,
                            RoundedCornerShape(
                                topStart = 12.dp,
                                bottomStart = 12.dp
                            )
                        )
                )
                Column(
                    modifier = Modifier.padding(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column {
                            Text(
                                booking.customerName,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = CutQWhite
                            )
                            Text(
                                "${booking.service} · ${booking.requestedTime}",
                                fontSize = 12.sp,
                                color = CutQGrey
                            )
                        }
                        if (booking.isNightBooking) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = CutQGold.copy(alpha = 0.15f)
                            ) {
                                Text(
                                    "Overnight",
                                    fontSize = 10.sp,
                                    color = CutQGold,
                                    modifier = Modifier.padding(
                                        horizontal = 8.dp,
                                        vertical = 3.dp
                                    )
                                )
                            }
                        } else {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = CutQGold.copy(alpha = 0.15f)
                            ) {
                                Text(
                                    "Pending",
                                    fontSize = 10.sp,
                                    color = CutQGold,
                                    modifier = Modifier.padding(
                                        horizontal = 8.dp,
                                        vertical = 3.dp
                                    )
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Accept / Reject buttons
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Accept
                        Button(
                            onClick = onAccept,
                            modifier = Modifier
                                .weight(1f)
                                .height(38.dp),
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF1a3320)
                            )
                        ) {
                            Text(
                                "Yes ✓",
                                color = Color(0xFF4CAF50),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        // Reject
                        Button(
                            onClick = onReject,
                            modifier = Modifier
                                .weight(1f)
                                .height(38.dp),
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF2a1a1a)
                            )
                        ) {
                            Text(
                                "No ✗",
                                color = Color(0xFFFF4444),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ConfirmedBookingCard(booking: BookingRequest) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = CutQSurface,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row {
            Box(
                modifier = Modifier
                    .width(3.dp)
                    .height(60.dp)
                    .background(
                        Color(0xFF4CAF50),
                        RoundedCornerShape(
                            topStart = 12.dp,
                            bottomStart = 12.dp
                        )
                    )
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        booking.customerName,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = CutQWhite
                    )
                    Text(
                        "${booking.service} · ${booking.requestedTime}",
                        fontSize = 12.sp,
                        color = CutQGrey
                    )
                }
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = Color(0xFF4CAF50).copy(alpha = 0.15f)
                ) {
                    Text(
                        "Confirmed",
                        fontSize = 10.sp,
                        color = Color(0xFF4CAF50),
                        modifier = Modifier.padding(
                            horizontal = 8.dp,
                            vertical = 3.dp
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun BarberBottomNav(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = Color(0xFF111111),
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            BarberNavItem("🏠", "Dashboard", true)
            BarberNavItem("📅", "Schedule", false)
            BarberNavItem("✂️", "Services", false)
            BarberNavItem("👤", "Profile", false)
        }
    }
}

@Composable
fun BarberNavItem(icon: String, label: String, isSelected: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(icon, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            label,
            fontSize = 10.sp,
            color = if (isSelected) CutQGold else CutQGrey,
            fontWeight = if (isSelected) FontWeight.Bold
            else FontWeight.Normal
        )
    }
}