# CutQ - Premium Salon & Barber Booking App 

CutQ is a high-end Android application designed to bridge the gap between customers and premium grooming services. Built with a focus on luxury aesthetics and a seamless user experience, CutQ allows users to discover top-rated salons, manage appointments, and claim exclusive grooming offers.

## Key Features

- **Luxury UI/UX:** A sleek "Gold & Black" premium theme built entirely with Jetpack Compose.
- **Dual Mode Access:** Specialized flows for both **Customers** (discovery & booking) and **Barbers** (dashboard & management).
- **Smart Discovery:** Filter salons by categories (Top Rated, Near Me, Open Now) and search for specific services or barbers.
- **Appointment Management:** Real-time booking requests, history tracking, and status updates.
- **Secure Authentication:** Firebase-powered Phone OTP login with support for region-specific configurations.
- **Promotions & Offers:** Integrated "Limited Offer" claim system for first-time users.

##  Tech Stack

- **UI:** [Jetpack Compose](https://developer.android.com/jetpack/compose) (100% Declarative UI)
- **Architecture:** MVVM (Model-View-ViewModel) with State management
- **Backend:** [Firebase](https://firebase.google.com/) (Auth, Firestore, Cloud Messaging)
- **Networking:** [Retrofit](https://square.github.io/retrofit/) & Gson for API communication
- **Image Loading:** [Coil](https://coil-kt.github.io/coil/)
- **Maps:** [OSMDroid](https://github.com/osmdroid/osmdroid) for location-based discovery
- **Language:** [Kotlin](https://kotlinlang.org/)

## Setup Instructions

To get this project running locally, follow these steps:

1. **Clone the repository:**
   
2.Add Firebase Configuration:
◦
Go to the Firebase Console.
◦
Create a new project and add an Android App with the package name com.cutq.lk.
◦
Download the google-services.json file and place it in the app/ directory.

3.Enable Authentication:
◦
In Firebase Console, enable Phone Authentication.
◦
Make sure to whitelist your local SHA-1 fingerprint in the Firebase project settings.

4.Build & Run:
◦
Open the project in Android Studio (Ladybug or newer).
◦
Sync Gradle and run the app on a physical device or emulator.

## Contributing

This project is open for collaboration! To contribute:

1.Fork the Project

2.Create your Feature Branch (git checkout -b feature/AmazingFeature)

3.Commit your Changes (git commit -m 'Add some AmazingFeature')

4.Push to the Branch (git push origin feature/AmazingFeature)

5.Open a Pull Request
