package com.cutq.lk.ui.screens.mybookings

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cutq.lk.ui.theme.*

data class BookingItem(
    val id: String,
    val saloonName: String,
    val serviceName: String,
    val barberName: String,
    val date: String,
    val time: String,
    val price: Int,
    val status: String
)

@Composable
fun MyBookingsScreen(
    onBackClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    onBookAgainClick: (BookingItem) -> Unit = {}
) {
    var selectedFilter by remember { mutableStateOf("All") }
    val filters = listOf("All", "Pending", "Confirmed", "Done")

    val allBookings = listOf(
        BookingItem(
            "1", "Saloon Mirror", "Hair Cut",
            "Kasun Perera", "July 7, 2026", "10:00 AM",
            300, "confirmed"
        ),
        BookingItem(
            "2", "Paul Saloon", "Beard Trimming",
            "Any Barber", "July 8, 2026", "02:00 PM",
            400, "pending"
        ),
        BookingItem(
            "3", "Saloon Mirror", "Shaving",
            "Nuwan Silva", "June 30, 2026", "11:00 AM",
            200, "completed"
        )
    )

    val filteredBookings = remember(selectedFilter) {
        when (selectedFilter) {
            "Pending" -> allBookings.filter { it.status == "pending" }
            "Confirmed" -> allBookings.filter { it.status == "confirmed" }
            "Done" -> allBookings.filter { it.status == "completed" }
            else -> allBookings
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CutQBlack)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 80.dp)
        ) {
            Spacer(modifier = Modifier.height(52.dp))

            // Top bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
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
                    text = "My Bookings",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = CutQWhite
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Filter tabs
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                filters.forEach { filter ->
                    val isSelected = selectedFilter == filter
                    Surface(
                        onClick = { selectedFilter = filter },
                        shape = RoundedCornerShape(20.dp),
                        color = if (isSelected) CutQGold else CutQSurface,
                        modifier = Modifier.height(32.dp)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.padding(horizontal = 16.dp)
                        ) {
                            Text(
                                text = filter,
                                fontSize = 12.sp,
                                fontWeight = if (isSelected)
                                    FontWeight.Bold else FontWeight.Normal,
                                color = if (isSelected) CutQBlack else CutQGrey
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Bookings list
            if (filteredBookings.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("📅", fontSize = 48.sp)
                        Text(
                            "No bookings found",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = CutQWhite
                        )
                        Text(
                            "Your bookings will appear here",
                            fontSize = 13.sp,
                            color = CutQGrey,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(bottom = 24.dp)
                ) {
                    item {
                        Text(
                            text = "Showing ${filteredBookings.size} booking${if (filteredBookings.size > 1) "s" else ""}",
                            fontSize = 11.sp,
                            color = CutQGrey,
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                    }

                    items(filteredBookings) { booking ->
                        BookingCard(
                            booking = booking,
                            onCancelClick = { },
                            onViewClick = { },
                            onBookAgainClick = { onBookAgainClick(booking) }
                        )
                    }
                }
            }
        }

        // Bottom nav bar
        com.cutq.lk.ui.screens.home.BottomNavBar(
            modifier = Modifier.align(Alignment.BottomCenter),
            selectedTab = "bookings",
            onHomeClick = onHomeClick,
            onExploreClick = { },
            onBookingsClick = { },
            onProfileClick = onProfileClick
        )
    }
}

@Composable
fun BookingCard(
    booking: BookingItem,
    onCancelClick: () -> Unit,
    onViewClick: () -> Unit,
    onBookAgainClick: () -> Unit
) {
    val statusColor = when (booking.status) {
        "confirmed" -> Color(0xFF4CAF50)
        "pending" -> CutQGold
        "completed" -> CutQGrey
        "cancelled" -> Color(0xFFFF4444)
        else -> CutQGrey
    }

    val statusLabel = when (booking.status) {
        "confirmed" -> "Confirmed"
        "pending" -> "Pending"
        "completed" -> "Completed"
        "cancelled" -> "Cancelled"
        else -> booking.status
    }

    Surface(
        shape = RoundedCornerShape(14.dp),
        color = CutQSurface,
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 0.dp,
                color = Color.Transparent,
                shape = RoundedCornerShape(14.dp)
            )
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            // Colored left border
            Box(
                modifier = Modifier
                    .width(3.dp)
                    .fillMaxHeight()
                    .background(
                        statusColor,
                        RoundedCornerShape(
                            topStart = 14.dp,
                            bottomStart = 14.dp
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp)
            ) {
                // Header row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = booking.saloonName,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (booking.status == "completed")
                                CutQGrey else CutQWhite
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = "${booking.serviceName} · ${booking.barberName}",
                            fontSize = 11.sp,
                            color = CutQGrey
                        )
                        Text(
                            text = "📅 ${booking.date} · ${booking.time}",
                            fontSize = 11.sp,
                            color = CutQGrey
                        )
                    }

                    // Status badge
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = statusColor.copy(alpha = 0.15f)
                    ) {
                        Text(
                            text = statusLabel,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            color = statusColor,
                            modifier = Modifier.padding(
                                horizontal = 10.dp, vertical = 4.dp
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Footer row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "LKR ${booking.price}",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (booking.status == "completed")
                            CutQGrey else CutQGold
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        when (booking.status) {
                            "completed" -> {
                                Button(
                                    onClick = onBookAgainClick,
                                    shape = RoundedCornerShape(8.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = CutQGold
                                    ),
                                    contentPadding = PaddingValues(
                                        horizontal = 12.dp, vertical = 6.dp
                                    ),
                                    modifier = Modifier.height(32.dp)
                                ) {
                                    Text(
                                        "Book Again",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = CutQBlack
                                    )
                                }
                            }
                            "cancelled" -> {
                                Button(
                                    onClick = onBookAgainClick,
                                    shape = RoundedCornerShape(8.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = CutQSurfaceVariant
                                    ),
                                    contentPadding = PaddingValues(
                                        horizontal = 12.dp, vertical = 6.dp
                                    ),
                                    modifier = Modifier.height(32.dp)
                                ) {
                                    Text(
                                        "Rebook",
                                        fontSize = 11.sp,
                                        color = CutQWhite
                                    )
                                }
                            }
                            else -> {
                                OutlinedButton(
                                    onClick = onCancelClick,
                                    shape = RoundedCornerShape(8.dp),
                                    border = androidx.compose.foundation.BorderStroke(
                                        1.dp, CutQSurfaceVariant
                                    ),
                                    colors = ButtonDefaults.outlinedButtonColors(
                                        containerColor = CutQSurfaceVariant
                                    ),
                                    contentPadding = PaddingValues(
                                        horizontal = 12.dp, vertical = 6.dp
                                    ),
                                    modifier = Modifier.height(32.dp)
                                ) {
                                    Text(
                                        "Cancel",
                                        fontSize = 11.sp,
                                        color = CutQGrey
                                    )
                                }

                                Button(
                                    onClick = onViewClick,
                                    shape = RoundedCornerShape(8.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = CutQGold
                                    ),
                                    contentPadding = PaddingValues(
                                        horizontal = 12.dp, vertical = 6.dp
                                    ),
                                    modifier = Modifier.height(32.dp)
                                ) {
                                    Text(
                                        "View",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = CutQBlack
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}