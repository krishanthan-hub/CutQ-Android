package com.cutq.lk.ui.screens.booking

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cutq.lk.ui.theme.*

@Composable
fun BookingPendingScreen(
    saloonName: String,
    serviceName: String,
    selectedDate: String,
    selectedTime: String,
    onViewBookings: () -> Unit,
    onBackToHome: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CutQBlack),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Clock icon circle
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(CutQSurface),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(96.dp)
                        .clip(CircleShape)
                        .background(CutQSurface),
                    contentAlignment = Alignment.Center
                ) {
                    Text("⏱", fontSize = 44.sp)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Booking Requested!",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = CutQWhite,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Your booking request has been sent to $saloonName. We'll notify you once the barber confirms.",
                fontSize = 14.sp,
                color = CutQGrey,
                textAlign = TextAlign.Center,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Booking summary
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = CutQSurface,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    PendingDetailRow("Saloon", saloonName)
                    HorizontalDivider(color = CutQSurfaceVariant)
                    PendingDetailRow("Service", serviceName)
                    HorizontalDivider(color = CutQSurfaceVariant)
                    PendingDetailRow("Time", "$selectedTime, $selectedDate")
                    HorizontalDivider(color = CutQSurfaceVariant)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "Status",
                            fontSize = 13.sp,
                            color = CutQGrey
                        )
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = CutQGold.copy(alpha = 0.15f)
                        ) {
                            Text(
                                "Pending Approval",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = CutQGold,
                                modifier = Modifier.padding(
                                    horizontal = 10.dp,
                                    vertical = 4.dp
                                )
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // View bookings button
            Button(
                onClick = onViewBookings,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = CutQGold
                )
            ) {
                Text(
                    "View My Bookings",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = CutQBlack
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Back to home button
            OutlinedButton(
                onClick = onBackToHome,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(14.dp),
                border = androidx.compose.foundation.BorderStroke(
                    1.dp, CutQGoldDark
                ),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = CutQSurface
                )
            ) {
                Text(
                    "Back to Home",
                    fontSize = 16.sp,
                    color = CutQGold,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
fun PendingDetailRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, fontSize = 13.sp, color = CutQGrey)
        Text(
            value,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = CutQWhite
        )
    }
}