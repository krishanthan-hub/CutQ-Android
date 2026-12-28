package com.cutq.lk

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.*
import com.cutq.lk.data.model.Saloon
import com.cutq.lk.data.model.SaloonData
import com.cutq.lk.data.model.Service
import com.cutq.lk.ui.screens.auth.BarberRegisterScreen
import com.cutq.lk.ui.screens.auth.LoginScreen
import com.cutq.lk.ui.screens.auth.OtpScreen
import com.cutq.lk.ui.screens.auth.RegisterScreen
import com.cutq.lk.ui.screens.auth.SplashScreen
import com.cutq.lk.ui.screens.barber.BarberDashboardScreen
import com.cutq.lk.ui.screens.booking.BookingConfirmScreen
import com.cutq.lk.ui.screens.booking.BookingPendingScreen
import com.cutq.lk.ui.screens.booking.SelectSlotScreen
import com.cutq.lk.ui.screens.explore.ExploreScreen
import com.cutq.lk.ui.screens.home.HomeScreen
import com.cutq.lk.ui.screens.mybookings.MyBookingsScreen
import com.cutq.lk.ui.screens.profile.EditProfileScreen
import com.cutq.lk.ui.screens.profile.ProfileScreen
import com.cutq.lk.ui.screens.saloon.SaloonProfileScreen
import com.cutq.lk.ui.theme.CutQTheme
import com.cutq.lk.viewmodel.AuthViewModel

class MainActivity : ComponentActivity() {

    private val authViewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CutQTheme {
                var currentScreen by remember { mutableStateOf("splash") }
                var phoneForOtp by remember { mutableStateOf("") }
                var selectedSaloon: Saloon? by remember { mutableStateOf(null) }
                var selectedService: Service? by remember { mutableStateOf(null) }
                var selectedBarberName by remember { mutableStateOf("") }
                var selectedDate by remember { mutableStateOf("") }
                var selectedTime by remember { mutableStateOf("") }

                when (currentScreen) {

                    "splash" -> SplashScreen(
                        onNavigateToLogin = {
                            if (authViewModel.isLoggedIn) {
                                currentScreen = "home"
                            } else {
                                currentScreen = "login"
                            }
                        }
                    )

                    "login" -> LoginScreen(
                        onContinueWithPhone = { phone ->
                            val formattedPhone = phone.trim()
                            phoneForOtp = formattedPhone
                            android.util.Log.d("CutQ", "Sending OTP to: $formattedPhone")
                            authViewModel.sendOtp(
                                phoneNumber = formattedPhone,
                                activity = this,
                                onCodeSent = {
                                    android.util.Log.d("CutQ", "Code sent!")
                                    currentScreen = "otp"
                                },
                                onError = { error ->
                                    android.util.Log.e("CutQ", "OTP Error: $error")
                                    if (error.contains("17006") ||
                                        error.contains("region")
                                    ) {
                                        Toast.makeText(
                                            this,
                                            "Region restricted. Enable Sri Lanka in Firebase.",
                                            Toast.LENGTH_LONG
                                        ).show()
                                        currentScreen = "otp"
                                    } else {
                                        Toast.makeText(
                                            this, error, Toast.LENGTH_LONG
                                        ).show()
                                    }
                                }
                            )
                        },
                        onContinueWithGoogle = { },
                        onContinueWithFacebook = { },
                        onContinueWithEmail = { },
                        onRegisterClick = { currentScreen = "register" },
                        onBarberRegisterClick = { currentScreen = "barber_register" }
                    )

                    "register" -> {
                        BackHandler { currentScreen = "login" }
                        RegisterScreen(
                            onRegisterClick = { name, phone, email, city ->
                                val formattedPhone = phone.trim()
                                phoneForOtp = formattedPhone
                                authViewModel.sendOtp(
                                    phoneNumber = formattedPhone,
                                    activity = this,
                                    onCodeSent = { currentScreen = "otp" },
                                    onError = { error ->
                                        if (error.contains("17006"))
                                            currentScreen = "otp"
                                        Toast.makeText(
                                            this, error, Toast.LENGTH_LONG
                                        ).show()
                                    }
                                )
                            },
                            onBackClick = { currentScreen = "login" }
                        )
                    }

                    "otp" -> {
                        BackHandler { currentScreen = "login" }
                        OtpScreen(
                            phoneNumber = phoneForOtp,
                            onVerifyClick = { otp ->
                                authViewModel.verifyOtp(
                                    otp = otp,
                                    onSuccess = { currentScreen = "home" },
                                    onError = { error ->
                                        Toast.makeText(
                                            this, error, Toast.LENGTH_LONG
                                        ).show()
                                    }
                                )
                            },
                            onBackClick = { currentScreen = "login" },
                            onResendClick = {
                                authViewModel.sendOtp(
                                    phoneNumber = phoneForOtp,
                                    activity = this,
                                    onCodeSent = {
                                        Toast.makeText(
                                            this,
                                            "OTP resent successfully!",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    },
                                    onError = { error ->
                                        Toast.makeText(
                                            this, error, Toast.LENGTH_LONG
                                        ).show()
                                    }
                                )
                            }
                        )
                    }

                    "barber_register" -> {
                        BackHandler { currentScreen = "login" }
                        BarberRegisterScreen(
                            onBackClick = { currentScreen = "login" },
                            onRegisterSuccess = { currentScreen = "barber_dashboard" }
                        )
                    }

                    "barber_dashboard" -> BarberDashboardScreen(
                        shopName = "Royal Cuts",
                        onSignOut = { currentScreen = "login" }
                    )

                    "home" -> HomeScreen(
                        userName = "Krishanthan",
                        onSaloonClick = { saloonId ->
                            selectedSaloon = SaloonData.getSaloonById(saloonId)
                            currentScreen = "saloon_profile"
                        },
                        onSeeAllFeatured = { },
                        onSeeAllNearby = { },
                        onExploreClick = { currentScreen = "explore" },
                        onProfileClick = { currentScreen = "profile" },
                        onBookingsClick = { currentScreen = "my_bookings" }
                    )

                    "explore" -> {
                        BackHandler { currentScreen = "home" }
                        ExploreScreen(
                            onSaloonClick = { saloonId ->
                                selectedSaloon = SaloonData.getSaloonById(saloonId)
                                currentScreen = "saloon_profile"
                            },
                            onHomeClick = { currentScreen = "home" },
                            onBookingsClick = { currentScreen = "my_bookings" },
                            onProfileClick = { currentScreen = "profile" }
                        )
                    }

                    "profile" -> {
                        BackHandler { currentScreen = "home" }
                        ProfileScreen(
                            userName = "Krishanthan",
                            userPhone = "+94 77 000 0001",
                            userCity = "Negombo",
                            onHomeClick = { currentScreen = "home" },
                            onExploreClick = { currentScreen = "explore" },
                            onBookingsClick = { currentScreen = "my_bookings" },
                            onEditProfileClick = { currentScreen = "edit_profile" },
                            onFavouritesClick = { },
                            onHelpClick = { },
                            onAboutClick = { },
                            onSignOutClick = {
                                authViewModel.signOut()
                                currentScreen = "login"
                            }
                        )
                    }

                    "edit_profile" -> {
                        BackHandler { currentScreen = "profile" }
                        EditProfileScreen(
                            currentName = "Krishanthan",
                            currentPhone = "+94 77 000 0001",
                            currentCity = "Negombo",
                            currentEmail = "",
                            onBackClick = { currentScreen = "profile" },
                            onSaveClick = { name, city, email ->
                                currentScreen = "profile"
                            }
                        )
                    }

                    "my_bookings" -> {
                        BackHandler { currentScreen = "profile" }
                        MyBookingsScreen(
                            onBackClick = { currentScreen = "profile" },
                            onHomeClick = { currentScreen = "home" },
                            onProfileClick = { currentScreen = "profile" },
                            onBookAgainClick = { booking ->
                                currentScreen = "home"
                            }
                        )
                    }

                    "saloon_profile" -> {
                        BackHandler { currentScreen = "home" }
                        selectedSaloon?.let { saloon ->
                            SaloonProfileScreen(
                                saloon = saloon,
                                onBackClick = { currentScreen = "home" },
                                onBookNow = { s, service, barberName ->
                                    selectedSaloon = s
                                    selectedService = service
                                    selectedBarberName = barberName
                                    currentScreen = "select_slot"
                                }
                            )
                        }
                    }

                    "select_slot" -> {
                        BackHandler { currentScreen = "saloon_profile" }
                        selectedSaloon?.let { saloon ->
                            selectedService?.let { service ->
                                SelectSlotScreen(
                                    saloon = saloon,
                                    service = service,
                                    onBackClick = { currentScreen = "saloon_profile" },
                                    onSlotSelected = { date, time ->
                                        selectedDate = date
                                        selectedTime = time
                                        currentScreen = "booking_confirm"
                                    }
                                )
                            }
                        }
                    }

                    "booking_confirm" -> {
                        BackHandler { currentScreen = "select_slot" }
                        selectedSaloon?.let { saloon ->
                            selectedService?.let { service ->
                                BookingConfirmScreen(
                                    saloon = saloon,
                                    service = service,
                                    barberName = selectedBarberName,
                                    date = selectedDate,
                                    time = selectedTime,
                                    onConfirmClick = { currentScreen = "booking_pending" },
                                    onBackClick = { currentScreen = "select_slot" }
                                )
                            }
                        }
                    }

                    "booking_pending" -> {
                        BackHandler { currentScreen = "home" }
                        selectedSaloon?.let { saloon ->
                            selectedService?.let { service ->
                                BookingPendingScreen(
                                    saloonName = saloon.name,
                                    serviceName = service.name,
                                    selectedDate = selectedDate,
                                    selectedTime = selectedTime,
                                    onViewBookings = { currentScreen = "my_bookings" },
                                    onBackToHome = { currentScreen = "home" }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}