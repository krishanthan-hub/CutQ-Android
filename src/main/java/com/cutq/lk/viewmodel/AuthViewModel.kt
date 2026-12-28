package com.cutq.lk.viewmodel

import android.app.Activity
import android.util.Log
import androidx.lifecycle.ViewModel
import com.google.firebase.FirebaseException
import com.google.firebase.FirebaseTooManyRequestsException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import java.util.concurrent.TimeUnit

class AuthViewModel : ViewModel() {

    private val auth = FirebaseAuth.getInstance()
    var isLoggedIn = auth.currentUser != null
    private var resendToken: PhoneAuthProvider.ForceResendingToken? = null

    companion object {
        var verificationId = ""
    }

    fun sendOtp(
        phoneNumber: String,
        activity: Activity,
        onCodeSent: () -> Unit,
        onError: (String) -> Unit
    ) {
        Log.d("CutQ_Auth", "sendOtp called: $phoneNumber")

        val callbacks =
            object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {

                override fun onCodeSent(
                    verId: String,
                    token: PhoneAuthProvider.ForceResendingToken
                ) {
                    Log.d("CutQ_Auth", "Code sent! ID: $verId")
                    verificationId = verId
                    resendToken = token
                    onCodeSent()
                }

                override fun onVerificationCompleted(
                    credential: PhoneAuthCredential
                ) {
                    Log.d("CutQ_Auth", "Auto verification completed")
                    signInWithCredential(
                        credential,
                        onSuccess = {},
                        onError = onError
                    )
                }

                override fun onVerificationFailed(
                    e: FirebaseException
                ) {
                    Log.e("CutQ_Auth", "Verification failed: ${e.message}")
                    when (e) {
                        is FirebaseAuthInvalidCredentialsException ->
                            onError("Invalid phone number format.")
                        is FirebaseTooManyRequestsException ->
                            onError("Too many requests. Try again later.")
                        else ->
                            onError(e.message ?: "Verification failed.")
                    }
                }
            }

        val optionsBuilder = PhoneAuthOptions.newBuilder(auth)
            .setPhoneNumber(phoneNumber)
            .setTimeout(60L, TimeUnit.SECONDS)
            .setActivity(activity)
            .setCallbacks(callbacks)

        resendToken?.let {
            optionsBuilder.setForceResendingToken(it)
        }

        PhoneAuthProvider.verifyPhoneNumber(optionsBuilder.build())
        Log.d("CutQ_Auth", "verifyPhoneNumber called")
    }

    fun verifyOtp(
        otp: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        Log.d("CutQ_Auth", "verifyOtp called")
        Log.d("CutQ_Auth", "otp: $otp")
        Log.d("CutQ_Auth", "verificationId: $verificationId")

        if (verificationId.isEmpty()) {
            Log.e("CutQ_Auth", "verificationId is EMPTY")
            onError("Session expired. Please go back and try again.")
            return
        }

        try {
            val credential = PhoneAuthProvider
                .getCredential(verificationId, otp)
            signInWithCredential(credential, onSuccess, onError)
        } catch (e: Exception) {
            Log.e("CutQ_Auth", "credential error: ${e.message}")
            onError("Invalid OTP. Please try again.")
        }
    }

    private fun signInWithCredential(
        credential: PhoneAuthCredential,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        Log.d("CutQ_Auth", "signInWithCredential called")
        auth.signInWithCredential(credential)
            .addOnSuccessListener {
                Log.d("CutQ_Auth", "SUCCESS uid: ${it.user?.uid}")
                isLoggedIn = true
                onSuccess()
            }
            .addOnFailureListener { e ->
                Log.e("CutQ_Auth", "FAILED: ${e.message}")
                when (e) {
                    is FirebaseAuthInvalidCredentialsException ->
                        onError("Wrong OTP. Please try again.")
                    else ->
                        onError(e.message ?: "Sign in failed.")
                }
            }
    }

    fun signOut() {
        auth.signOut()
        isLoggedIn = false
        verificationId = ""
        resendToken = null
    }

    fun getCurrentUserId(): String =
        auth.currentUser?.uid ?: ""

    fun getCurrentPhone(): String =
        auth.currentUser?.phoneNumber ?: ""
}