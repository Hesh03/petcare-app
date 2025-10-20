package com.example.quickbus

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class BusListActivity : AppCompatActivity() {

    private lateinit var btnBack: ImageView
    private lateinit var btnSelectSeat1: Button
    private lateinit var btnSelectSeat2: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bus_list)

        initializeViews()
        setupClickListeners()
    }

    private fun initializeViews() {
        btnBack = findViewById(R.id.btn_back)
        btnSelectSeat1 = findViewById(R.id.btn_select_seat_1)
    }

    private fun setupClickListeners() {
        btnBack.setOnClickListener {
            finish()
        }

        btnSelectSeat1.setOnClickListener {
            navigateToSeatSelection()
        }

        btnSelectSeat2.setOnClickListener {
            navigateToSeatSelection()
        }
    }

    private fun navigateToSeatSelection() {
        val intent = Intent(this, SeatSelectionActivity::class.java)
        startActivity(intent)
    }
}