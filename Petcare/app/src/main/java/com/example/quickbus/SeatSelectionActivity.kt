package com.example.quickbus

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class SeatSelectionActivity : AppCompatActivity() {

    private lateinit var btnBackSeat: ImageView
    private lateinit var btnBookTicket: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_seat_selection)

        initializeViews()
        setupClickListeners()
    }

    private fun initializeViews() {
        btnBackSeat = findViewById(R.id.btn_back_seat)
        btnBookTicket = findViewById(R.id.btn_book_ticket)
    }

    private fun setupClickListeners() {
        btnBackSeat.setOnClickListener {
            finish()
        }

        btnBookTicket.setOnClickListener {
            navigateToConfirmation()
        }
    }

    private fun navigateToConfirmation() {
        val intent = Intent(this, BookingConfirmationActivity::class.java)
        startActivity(intent)
    }
}