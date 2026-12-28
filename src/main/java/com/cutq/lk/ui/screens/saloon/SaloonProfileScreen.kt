package com.cutq.lk.ui.screens.saloon

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cutq.lk.data.model.Saloon
import com.cutq.lk.data.model.Service
import com.cutq.lk.ui.components.OsmMapPreview
import com.cutq.lk.R
import com.cutq.lk.ui.theme.*

data class Barber(
    val id: String,
    val name: String,
    val level: String,
    val rating: String
)

@Composable
fun SaloonProfileScreen(
    saloon: Saloon,
    onBackClick: () -> Unit,
    onBookNow: (Saloon, Service, String) -> Unit
) {
    var selectedService by remember { mutableStateOf<Service?>(null) }
    var selectedBarber by remember { mutableStateOf<Barber?>(null) }
    val expandedCategory = remember { mutableStateOf("") }

    val barbers = listOf(
        Barber("any", "Any Available Barber", "Assigned automatically", ""),
        Barber("b1", "Kasun Perera", "Senior Barber", "4.9"),
        Barber("b2", "Nuwan Silva", "Junior Barber", "4.6")
    )

    // Outer Box — back button floats here
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CutQBlack)
    ) {
        // Scrollable content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // Header image area — NO back button inside
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(
                        when (saloon.id) {
                            "paul_saloon" -> 180.dp
                            else -> 200.dp
                        }
                    )
                    .background(CutQBlack)
            ) {
                // Layer 1 — Banner image
                androidx.compose.foundation.Image(
                    painter = androidx.compose.ui.res.painterResource(
                        id = when (saloon.id) {
                            "saloon_mirror" -> R.drawable.saloon_mirror_banner
                            "paul_saloon" -> R.drawable.paul_saloon_banner
                            else -> R.drawable.cutq_logo
                        }
                    ),
                    contentDescription = saloon.name,
                    contentScale = androidx.compose.ui.layout.ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.Center)
                )

                // Layer 2 — Dark overlay
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.2f))
                )

                // Layer 3 — Rating badge
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = CutQBlack.copy(alpha = 0.7f),
                    modifier = Modifier
                        .padding(12.dp)
                        .align(Alignment.BottomStart)
                ) {
                    Text(
                        text = "⭐ ${saloon.rating} · 124 reviews",
                        fontSize = 12.sp,
                        color = CutQGold,
                        modifier = Modifier.padding(
                            horizontal = 8.dp, vertical = 4.dp
                        )
                    )
                }
            }

            // Content
            Column(modifier = Modifier.padding(16.dp)) {

                // Saloon name + phone
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = saloon.name,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = CutQWhite
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = null,
                                tint = CutQGrey,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = saloon.address,
                                fontSize = 12.sp,
                                color = CutQGrey
                            )
                        }
                    }
                    Surface(
                        onClick = { },
                        shape = RoundedCornerShape(10.dp),
                        color = CutQSurface,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Phone,
                                contentDescription = "Call",
                                tint = CutQGold,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Info chips + Open Now
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    InfoChip(
                        icon = "",
                        text = "${saloon.openTime} - ${saloon.closeTime}"
                    )
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (saloon.isOpen)
                            Color(0xFF1a3320) else Color(0xFF2a1a1a)
                    ) {
                        Text(
                            text = if (saloon.isOpen)
                                "✅ Open Now" else "❌ Closed",
                            fontSize = 11.sp,
                            color = if (saloon.isOpen)
                                Color(0xFF4CAF50) else Color(0xFFFF4444),
                            modifier = Modifier.padding(
                                horizontal = 8.dp, vertical = 6.dp
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // OSM Map
                if (saloon.lat != 0.0 && saloon.lng != 0.0) {
                    OsmMapPreview(
                        saloonName = saloon.name,
                        address = saloon.address,
                        lat = saloon.lat,
                        lng = saloon.lng,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                }

                HorizontalDivider(color = CutQSurfaceVariant)
                Spacer(modifier = Modifier.height(20.dp))

                // ── STEP 1: SELECT SERVICE ──
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(bottom = 12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .background(CutQGold, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "1",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = CutQBlack
                        )
                    }
                    Text(
                        "Select Service",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = CutQWhite
                    )
                }

                // Categories dropdown
                if (saloon.serviceCategories.isNotEmpty()) {
                    saloon.serviceCategories.forEach { category ->
                        val isExpanded = expandedCategory.value == category.id
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = CutQSurface,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 8.dp)
                                .border(
                                    width = if (isExpanded) 1.5.dp else 0.dp,
                                    color = if (isExpanded) CutQGold
                                    else Color.Transparent,
                                    shape = RoundedCornerShape(12.dp)
                                )
                        ) {
                            Column {
                                Surface(
                                    onClick = {
                                        expandedCategory.value =
                                            if (isExpanded) "" else category.id
                                    },
                                    color = Color.Transparent,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(14.dp),
                                        horizontalArrangement =
                                            Arrangement.SpaceBetween,
                                        verticalAlignment =
                                            Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = category.name,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isExpanded)
                                                CutQGold else CutQWhite
                                        )
                                        Icon(
                                            imageVector = if (isExpanded)
                                                Icons.Default.KeyboardArrowUp
                                            else Icons.Default.KeyboardArrowDown,
                                            contentDescription = null,
                                            tint = if (isExpanded)
                                                CutQGold else CutQGrey,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }

                                if (isExpanded) {
                                    HorizontalDivider(color = CutQSurfaceVariant)
                                    category.services.forEachIndexed { index, service ->
                                        val isSelected =
                                            selectedService?.id == service.id
                                        Surface(
                                            onClick = {
                                                selectedService =
                                                    if (isSelected) null
                                                    else service
                                                selectedBarber = null
                                            },
                                            color = if (isSelected)
                                                CutQGold.copy(alpha = 0.08f)
                                            else Color.Transparent,
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(
                                                        horizontal = 14.dp,
                                                        vertical = 12.dp
                                                    ),
                                                horizontalArrangement =
                                                    Arrangement.SpaceBetween,
                                                verticalAlignment =
                                                    Alignment.CenterVertically
                                            ) {
                                                Row(
                                                    verticalAlignment =
                                                        Alignment.CenterVertically,
                                                    horizontalArrangement =
                                                        Arrangement.spacedBy(10.dp)
                                                ) {
                                                    Box(
                                                        modifier = Modifier
                                                            .size(10.dp)
                                                            .background(
                                                                if (isSelected)
                                                                    CutQGold
                                                                else CutQSurfaceVariant,
                                                                CircleShape
                                                            )
                                                    )
                                                    Column {
                                                        Text(
                                                            text = service.name,
                                                            fontSize = 13.sp,
                                                            fontWeight =
                                                                if (isSelected)
                                                                    FontWeight.Bold
                                                                else FontWeight.Normal,
                                                            color = if (isSelected)
                                                                CutQWhite
                                                            else CutQGrey
                                                        )
                                                        Text(
                                                            text = "${service.duration} mins",
                                                            fontSize = 11.sp,
                                                            color = CutQGrey
                                                        )
                                                    }
                                                }
                                                Text(
                                                    text = "LKR ${service.price}",
                                                    fontSize = 13.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = if (isSelected)
                                                        CutQGold else CutQGrey
                                                )
                                            }
                                        }
                                        if (index < category.services.size - 1) {
                                            HorizontalDivider(
                                                color = CutQSurfaceVariant,
                                                modifier = Modifier.padding(
                                                    horizontal = 14.dp
                                                )
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    // Fallback flat list
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = CutQSurface,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column {
                            saloon.services.forEachIndexed { index, service ->
                                val isSelected = selectedService?.id == service.id
                                Surface(
                                    onClick = {
                                        selectedService =
                                            if (isSelected) null else service
                                        selectedBarber = null
                                    },
                                    color = if (isSelected)
                                        CutQGold.copy(alpha = 0.08f)
                                    else Color.Transparent,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(14.dp),
                                        horizontalArrangement =
                                            Arrangement.SpaceBetween,
                                        verticalAlignment =
                                            Alignment.CenterVertically
                                    ) {
                                        Row(
                                            verticalAlignment =
                                                Alignment.CenterVertically,
                                            horizontalArrangement =
                                                Arrangement.spacedBy(10.dp)
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(10.dp)
                                                    .background(
                                                        if (isSelected) CutQGold
                                                        else CutQSurfaceVariant,
                                                        CircleShape
                                                    )
                                            )
                                            Column {
                                                Text(
                                                    text = service.name,
                                                    fontSize = 13.sp,
                                                    fontWeight = if (isSelected)
                                                        FontWeight.Bold
                                                    else FontWeight.Normal,
                                                    color = if (isSelected)
                                                        CutQWhite else CutQGrey
                                                )
                                                Text(
                                                    text = "${service.duration} mins",
                                                    fontSize = 11.sp,
                                                    color = CutQGrey
                                                )
                                            }
                                        }
                                        Text(
                                            text = "LKR ${service.price}",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isSelected)
                                                CutQGold else CutQGrey
                                        )
                                    }
                                }
                                if (index < saloon.services.size - 1) {
                                    HorizontalDivider(
                                        color = CutQSurfaceVariant,
                                        modifier = Modifier.padding(
                                            horizontal = 14.dp
                                        )
                                    )
                                }
                            }
                        }
                    }
                }

                // Service selected summary
                if (selectedService != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFF1a2a1a)
                    ) {
                        Row(
                            modifier = Modifier.padding(
                                horizontal = 12.dp, vertical = 8.dp
                            ),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                Icons.Default.Check,
                                contentDescription = null,
                                tint = CutQGold,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "${selectedService!!.name} selected · " +
                                        "LKR ${selectedService!!.price} · " +
                                        "${selectedService!!.duration} mins",
                                fontSize = 12.sp,
                                color = CutQGold
                            )
                        }
                    }
                }

                // ── STEP 2: SELECT BARBER ──
                if (selectedService != null) {
                    Spacer(modifier = Modifier.height(20.dp))
                    HorizontalDivider(color = CutQSurfaceVariant)
                    Spacer(modifier = Modifier.height(20.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(bottom = 12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .background(CutQGold, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "2",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = CutQBlack
                            )
                        }
                        Text(
                            "Select Barber",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = CutQWhite
                        )
                    }

                    Column(
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        barbers.forEach { barber ->
                            val isSelected = selectedBarber?.id == barber.id
                            Surface(
                                onClick = { selectedBarber = barber },
                                shape = RoundedCornerShape(12.dp),
                                color = CutQSurface,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(
                                        width = if (isSelected) 1.5.dp else 0.dp,
                                        color = if (isSelected) CutQGold
                                        else Color.Transparent,
                                        shape = RoundedCornerShape(12.dp)
                                    )
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment =
                                        Alignment.CenterVertically,
                                    horizontalArrangement =
                                        Arrangement.spacedBy(12.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(44.dp)
                                            .clip(CircleShape)
                                            .background(CutQSurfaceVariant)
                                            .then(
                                                if (isSelected) Modifier.border(
                                                    2.dp, CutQGold, CircleShape
                                                ) else Modifier
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Person,
                                            contentDescription = null,
                                            tint = if (isSelected)
                                                CutQGold else CutQGrey,
                                            modifier = Modifier.size(22.dp)
                                        )
                                    }

                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = barber.name,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = CutQWhite
                                        )
                                        Text(
                                            text = if (barber.rating.isNotEmpty())
                                                "${barber.level} · ⭐ ${barber.rating}"
                                            else barber.level,
                                            fontSize = 11.sp,
                                            color = CutQGrey
                                        )
                                    }

                                    Box(
                                        modifier = Modifier
                                            .size(18.dp)
                                            .clip(CircleShape)
                                            .background(
                                                if (isSelected) CutQGold
                                                else Color.Transparent
                                            )
                                            .border(
                                                2.dp,
                                                if (isSelected) CutQGold
                                                else CutQGrey,
                                                CircleShape
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (isSelected) {
                                            Icon(
                                                Icons.Default.Check,
                                                contentDescription = null,
                                                tint = CutQBlack,
                                                modifier = Modifier.size(12.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // ── SUMMARY ──
                if (selectedService != null && selectedBarber != null) {
                    Spacer(modifier = Modifier.height(20.dp))
                    HorizontalDivider(color = CutQSurfaceVariant)
                    Spacer(modifier = Modifier.height(16.dp))

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = CutQSurface,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    "Service",
                                    fontSize = 12.sp,
                                    color = CutQGrey
                                )
                                Text(
                                    selectedService!!.name,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = CutQWhite
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    "Barber",
                                    fontSize = 12.sp,
                                    color = CutQGrey
                                )
                                Text(
                                    selectedBarber!!.name,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = CutQWhite
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    "Price",
                                    fontSize = 12.sp,
                                    color = CutQGrey
                                )
                                Text(
                                    "LKR ${selectedService!!.price}",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = CutQGold
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Book Now button
                Button(
                    onClick = {
                        selectedService?.let { service ->
                            onBookNow(
                                saloon,
                                service,
                                selectedBarber?.name ?: "Any"
                            )
                        }
                    },
                    enabled = selectedService != null && selectedBarber != null,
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
                        text = when {
                            selectedService == null -> "Select a Service"
                            selectedBarber == null -> "Select a Barber"
                            else -> "Book Now →"
                        },
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = CutQBlack
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }

        // ── FLOATING BACK BUTTON ──
        // Outside scroll — nothing blocks it
        IconButton(
            onClick = {
                android.util.Log.d("CutQ", "BACK CLICKED")
                onBackClick()
            },
            modifier = Modifier
                .padding(top = 48.dp, start = 12.dp)
                .size(36.dp)
                .background(
                    CutQBlack.copy(alpha = 0.8f),
                    RoundedCornerShape(8.dp)
                )
                .align(Alignment.TopStart)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = CutQGold,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
fun InfoChip(icon: String, text: String) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = CutQSurface
    ) {
        Row(
            modifier = Modifier.padding(
                horizontal = 8.dp, vertical = 6.dp
            ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(icon, fontSize = 11.sp)
            Text(text = text, fontSize = 11.sp, color = CutQGrey)
        }
    }
}

@Composable
fun ServiceCard(
    service: Service,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        color = CutQSurface,
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = if (isSelected) 1.5.dp else 0.dp,
                color = if (isSelected) CutQGold else Color.Transparent,
                shape = RoundedCornerShape(12.dp)
            )
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = service.name,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = CutQWhite
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "${service.duration} mins",
                    fontSize = 12.sp,
                    color = CutQGrey
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "LKR ${service.price}",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = CutQGold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = if (isSelected) CutQGold else CutQSurface,
                    modifier = Modifier.border(
                        1.dp, CutQGold, RoundedCornerShape(6.dp)
                    )
                ) {
                    Text(
                        text = if (isSelected) "Selected ✓" else "Select",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = if (isSelected) CutQBlack else CutQGold,
                        modifier = Modifier.padding(
                            horizontal = 10.dp, vertical = 4.dp
                        )
                    )
                }
            }
        }
    }
}