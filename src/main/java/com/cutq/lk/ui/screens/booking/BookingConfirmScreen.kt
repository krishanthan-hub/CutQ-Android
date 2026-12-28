package com.cutq.lk.ui.screens.booking

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cutq.lk.data.model.Saloon
import com.cutq.lk.data.model.Service
import com.cutq.lk.ui.theme.*
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Composable
fun BookingConfirmScreen(
    saloon: Saloon,
    service: Service,
    barberName: String,
    date: String,
    time: String,
    onBackClick: () -> Unit,
    onConfirmClick: () -> Unit
) {
    var isLoading by remember { mutableStateOf(false) }

    // Format date nicely
    val formattedDate = try {
        val localDate = LocalDate.parse(date)
        localDate.format(
            DateTimeFormatter.ofPattern("EEEE, MMMM d yyyy")
        )
    } catch (e: Exception) {
        date
    }

    // Calculate estimated finish time
    val estimatedFinish = try {
        val parts = time.split(":")
        val hour = parts[0].toInt()
        val minutePart = parts[1].split(" ")
        val minute = minutePart[0].toInt()
        val amPm = minutePart[1]
        val totalMins = minute + service.duration
        val addHours = totalMins / 60
        val newMinute = totalMins % 60
        var newHour = hour + addHours
        var newAmPm = amPm
        if (newHour >= 12) {
            newAmPm = if (amPm == "AM") "PM" else "AM"
        }
        if (newHour > 12) newHour -= 12
        String.format("%d:%02d %s", newHour, newMinute, newAmPm)
    } catch (e: Exception) {
        "N/A"
    }

    // Generate booking ref
    val bookingRef = "#CQ-${LocalDate.now().toString().replace("-", "")}"

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CutQBlack)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(52.dp))

            // Top bar
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier
                        .size(36.dp)
                        .background(CutQSurface, RoundedCornerShape(8.dp))
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = CutQGold,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Confirm booking",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = CutQWhite
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Ticket card
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = CutQSurface,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    // Gold header
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(CutQGold),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = CutQBlack,
                                modifier = Modifier.size(32.dp)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = saloon.name,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = CutQBlack
                            )
                            Text(
                                text = saloon.address,
                                fontSize = 11.sp,
                                color = CutQBlack.copy(alpha = 0.7f)
                            )
                        }
                    }

                    // Booking ref row
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(CutQSurfaceVariant)
                            .padding(
                                horizontal = 16.dp, vertical = 6.dp
                            ),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "BOOKING REF",
                            fontSize = 10.sp,
                            color = CutQGrey,
                            letterSpacing = androidx.compose.ui.unit.TextUnit(
                                1f,
                                androidx.compose.ui.unit.TextUnitType.Sp
                            )
                        )
                        Text(
                            bookingRef,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = CutQGold,
                            letterSpacing = androidx.compose.ui.unit.TextUnit(
                                2f,
                                androidx.compose.ui.unit.TextUnitType.Sp
                            )
                        )
                    }

                    // Body
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        // Service highlight
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 16.dp)
                        ) {
                            Text(
                                "SERVICE",
                                fontSize = 10.sp,
                                color = CutQGrey,
                                letterSpacing = androidx.compose.ui.unit.TextUnit(
                                    1f,
                                    androidx.compose.ui.unit.TextUnitType.Sp
                                )
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                service.name,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold,
                                color = CutQWhite
                            )
                            Text(
                                "LKR ${service.price}",
                                fontSize = 26.sp,
                                fontWeight = FontWeight.Bold,
                                color = CutQGold
                            )
                        }

                        HorizontalDivider(color = CutQSurfaceVariant)
                        Spacer(modifier = Modifier.height(16.dp))

                        // Details
                        TicketDetailRow(
                            icon = "📅",
                            label = "Date",
                            value = formattedDate
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        TicketDetailRow(
                            icon = "🕐",
                            label = "Time",
                            value = time
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        TicketDetailRow(
                            icon = "👤",
                            label = "Barber",
                            value = barberName
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        TicketDetailRow(
                            icon = "⏱",
                            label = "Duration",
                            value = "${service.duration} mins"
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        TicketDetailRow(
                            icon = "🏁",
                            label = "Est. finish",
                            value = estimatedFinish
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Cancellation policy
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = CutQSurface,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = null,
                        tint = CutQGold,
                        modifier = Modifier.size(18.dp)
                    )
                    Column {
                        Text(
                            "Cancellation policy",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = CutQGold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            "Free cancellation up to 1 hour before your appointment. Late cancellations may affect your booking priority.",
                            fontSize = 11.sp,
                            color = CutQGrey,
                            lineHeight = 16.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // What happens next
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = CutQSurface,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = null,
                        tint = CutQGold,
                        modifier = Modifier.size(18.dp)
                    )
                    Column {
                        Text(
                            "What happens next?",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = CutQGold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            "Your request goes to the barber for approval. You'll get a notification when confirmed or if an alternative time is suggested.",
                            fontSize = 11.sp,
                            color = CutQGrey,
                            lineHeight = 16.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Confirm button
            Button(
                onClick = {
                    isLoading = true
                    onConfirmClick()
                },
                enabled = !isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = CutQGold,
                    disabledContainerColor = CutQGoldDark.copy(alpha = 0.3f)
                )
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        color = CutQBlack,
                        modifier = Modifier.size(22.dp),
                        strokeWidth = 2.dp
                    )
                } else {
                    Text(
                        "Send Booking Request",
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
fun TicketDetailRow(icon: String, label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(icon, fontSize = 14.sp)
            Text(label, fontSize = 13.sp, color = CutQGrey)
        }
        Text(
            value,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = CutQWhite
        )
    }
}