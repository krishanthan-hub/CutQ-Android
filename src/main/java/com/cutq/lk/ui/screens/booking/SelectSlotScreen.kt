package com.cutq.lk.ui.screens.booking

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cutq.lk.data.model.Saloon
import com.cutq.lk.data.model.Service
import com.cutq.lk.ui.theme.*
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

@Composable
fun SelectSlotScreen(
    saloon: Saloon,
    service: Service,
    onBackClick: () -> Unit,
    onSlotSelected: (String, String) -> Unit
) {
    var selectedDateIndex by remember { mutableStateOf(0) }
    var selectedSlot by remember { mutableStateOf("") }

    val today = LocalDate.now()
    val dates = (0..6).map { today.plusDays(it.toLong()) }

    // Sample time slots — will come from Firestore later
    val timeSlots = listOf(
        Pair("10:00 AM", true),
        Pair("10:30 AM", true),
        Pair("11:00 AM", true),
        Pair("11:30 AM", false),
        Pair("12:00 PM", true),
        Pair("12:30 PM", true),
        Pair("01:00 PM", true),
        Pair("01:30 PM", false),
        Pair("02:00 PM", true),
        Pair("02:30 PM", true),
        Pair("03:00 PM", true),
        Pair("03:30 PM", false),
        Pair("04:00 PM", true),
        Pair("04:30 PM", true),
        Pair("05:00 PM", true),
        Pair("05:30 PM", false),
        Pair("06:00 PM", true),
        Pair("06:30 PM", true),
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
                    text = "Select a time slot",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = CutQWhite
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Selected service summary
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = CutQSurface,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            "Selected service",
                            fontSize = 11.sp,
                            color = CutQGold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            service.name,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = CutQWhite
                        )
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            "${service.duration} mins",
                            fontSize = 11.sp,
                            color = CutQGrey
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            "LKR ${service.price}",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = CutQGold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Date selector
            Text(
                "Select date",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = CutQWhite
            )
            Spacer(modifier = Modifier.height(10.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                dates.forEachIndexed { index, date ->
                    val isSelected = selectedDateIndex == index
                    Surface(
                        onClick = {
                            selectedDateIndex = index
                            selectedSlot = ""
                        },
                        shape = RoundedCornerShape(10.dp),
                        color = if (isSelected) CutQGold else CutQSurface,
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(
                            modifier = Modifier.padding(
                                vertical = 10.dp
                            ),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = date.dayOfWeek.getDisplayName(
                                    TextStyle.SHORT, Locale.getDefault()
                                ).uppercase(),
                                fontSize = 9.sp,
                                color = if (isSelected)
                                    CutQBlack else CutQGrey
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = date.dayOfMonth.toString(),
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected)
                                    CutQBlack else CutQWhite
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Time slots
            Text(
                "Available times",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = CutQWhite
            )
            Spacer(modifier = Modifier.height(10.dp))

            // Grid of time slots
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.height(240.dp),
                userScrollEnabled = false
            ) {
                items(timeSlots) { (time, isAvailable) ->
                    val isSelected = selectedSlot == time
                    Surface(
                        onClick = {
                            if (isAvailable) selectedSlot = time
                        },
                        shape = RoundedCornerShape(8.dp),
                        color = when {
                            isSelected -> CutQGold
                            !isAvailable -> CutQSurfaceVariant
                            else -> CutQSurface
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .then(
                                if (isAvailable && !isSelected)
                                    Modifier.border(
                                        1.dp,
                                        CutQGoldDark,
                                        RoundedCornerShape(8.dp)
                                    )
                                else Modifier
                            )
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.padding(vertical = 10.dp)
                        ) {
                            Text(
                                text = time,
                                fontSize = 11.sp,
                                fontWeight = if (isSelected)
                                    FontWeight.Bold else FontWeight.Normal,
                                color = when {
                                    isSelected -> CutQBlack
                                    !isAvailable -> CutQGrey
                                    else -> CutQWhite
                                }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Legend
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                LegendItem(color = CutQGold, label = "Selected")
                LegendItem(
                    color = CutQSurface,
                    label = "Available",
                    hasBorder = true
                )
                LegendItem(color = CutQSurfaceVariant, label = "Booked")
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Continue button
            Button(
                onClick = {
                    val selectedDate = dates[selectedDateIndex]
                    onSlotSelected(
                        selectedDate.toString(),
                        selectedSlot
                    )
                },
                enabled = selectedSlot.isNotEmpty(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = CutQGold,
                    disabledContainerColor = CutQGoldDark.copy(alpha = 0.3f)
                )
            ) {
                Text(
                    text = if (selectedSlot.isEmpty())
                        "Select a time slot" else "Continue →",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = CutQBlack
                )
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun LegendItem(
    color: Color,
    label: String,
    hasBorder: Boolean = false
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .background(color, RoundedCornerShape(3.dp))
                .then(
                    if (hasBorder) Modifier.border(
                        1.dp, CutQGoldDark, RoundedCornerShape(3.dp)
                    ) else Modifier
                )
        )
        Text(label, fontSize = 11.sp, color = CutQGrey)
    }
}