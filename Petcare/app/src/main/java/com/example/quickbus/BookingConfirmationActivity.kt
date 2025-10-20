package com.example.quickbus

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class BookingConfirmationActivity : AppCompatActivity() {

    private lateinit var btnDownloadTicket: Button
    private lateinit var btnHome: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking_confirmation)

        initializeViews()
        setupClickListeners()
    }

    private fun initializeViews() {
        btnDownloadTicket = findViewById(R.id.btn_download_ticket)
        btnHome = findViewById(R.id.btn_home)
    }

    private fun setupClickListeners() {
        btnDownloadTicket.setOnClickListener {
            // Implement download functionality
        }

        btnHome.setOnClickListener {
            navigateToHome()
        }
    }

    private fun navigateToHome() {
        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        startActivity(intent)
    }
}