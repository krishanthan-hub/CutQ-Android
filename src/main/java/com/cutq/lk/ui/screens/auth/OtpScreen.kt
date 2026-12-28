package com.cutq.lk.ui.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cutq.lk.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun OtpScreen(
    phoneNumber: String = "+94 77X XXX XXXX",
    onVerifyClick: (String) -> Unit,
    onBackClick: () -> Unit,
    onResendClick: () -> Unit = {}
) {
    var otpValue by remember { mutableStateOf("") }
    var timerSeconds by remember { mutableStateOf(60) }
    var isTimerRunning by remember { mutableStateOf(true) }
    var isLoading by remember { mutableStateOf(false) }
    var showCursor by remember { mutableStateOf(true) }
    val focusRequester = remember { FocusRequester() }

    // Countdown timer
    LaunchedEffect(isTimerRunning) {
        if (isTimerRunning) {
            while (timerSeconds > 0) {
                delay(1000L)
                timerSeconds--
            }
            isTimerRunning = false
        }
    }

    // Blinking cursor
    LaunchedEffect(Unit) {
        while (true) {
            delay(500L)
            showCursor = !showCursor
        }
    }

    // Auto focus keyboard
    LaunchedEffect(Unit) {
        delay(200L)
        focusRequester.requestFocus()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CutQBlack)
            .imePadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(52.dp))

            // Back button
            Row(modifier = Modifier.fillMaxWidth()) {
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
            }

            Spacer(modifier = Modifier.height(28.dp))

            // SMS Icon box
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .background(CutQSurface, RoundedCornerShape(16.dp))
                    .border(1.5.dp, CutQGold, RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "💬", fontSize = 32.sp)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Title
            Text(
                text = "Verify your number",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = CutQWhite,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Subtitle
            Text(
                text = "Enter the 6-digit code sent to",
                fontSize = 14.sp,
                color = CutQGrey,
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = phoneNumber,
                fontSize = 14.sp,
                color = CutQGold,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(36.dp))

            // Hidden input field
            BasicTextField(
                value = otpValue,
                onValueChange = {
                    if (it.length <= 6 && it.all { c -> c.isDigit() }) {
                        otpValue = it
                    }
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.NumberPassword
                ),
                cursorBrush = SolidColor(Color.Transparent),
                modifier = Modifier
                    .size(1.dp)
                    .focusRequester(focusRequester)
            )

            // OTP Boxes
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                repeat(6) { index ->
                    val char = otpValue.getOrNull(index)
                    val isCurrent = index == otpValue.length && otpValue.length < 6
                    val isFilled = index < otpValue.length

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp)
                            .background(CutQSurface, RoundedCornerShape(12.dp))
                            .border(
                                width = if (isCurrent || isFilled) 1.5.dp else 1.dp,
                                color = when {
                                    isCurrent -> CutQGold
                                    isFilled -> CutQGold
                                    else -> CutQGoldDark
                                },
                                shape = RoundedCornerShape(12.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        when {
                            isFilled -> {
                                Text(
                                    text = char.toString(),
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = CutQWhite,
                                    textAlign = TextAlign.Center
                                )
                            }
                            isCurrent -> {
                                Text(
                                    text = if (showCursor) "|" else " ",
                                    fontSize = 22.sp,
                                    color = CutQGold,
                                    fontWeight = FontWeight.Light
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Timer / Resend
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                if (isTimerRunning) {
                    Text(
                        text = "⏱ Resend code in  ",
                        fontSize = 13.sp,
                        color = CutQGrey
                    )
                    Text(
                        text = String.format("00:%02d", timerSeconds),
                        fontSize = 13.sp,
                        color = CutQGold,
                        fontWeight = FontWeight.Bold
                    )
                } else {
                    Text(
                        text = "Didn't receive the code?  ",
                        fontSize = 13.sp,
                        color = CutQGrey
                    )
                    TextButton(
                        onClick = {
                            onResendClick()
                            timerSeconds = 60
                            isTimerRunning = true
                            otpValue = ""
                        },
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Text(
                            text = "Resend",
                            fontSize = 13.sp,
                            color = CutQGold,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Verify Button
            Button(
                onClick = {
                    isLoading = true
                    onVerifyClick(otpValue)
                },
                enabled = otpValue.length == 6 && !isLoading,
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
                        text = "Verify OTP",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = CutQBlack
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}