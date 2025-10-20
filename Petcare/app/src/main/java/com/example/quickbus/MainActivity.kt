package com.example.quickbus

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class MainActivity : AppCompatActivity() {

    private lateinit var etFromCity: EditText
    private lateinit var etToCity: EditText
    private lateinit var etDate: EditText
    private lateinit var btnSearch: Button
    private lateinit var cardBookings: CardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initializeViews()
        setupClickListeners()
    }

    private fun initializeViews() {
        etFromCity = findViewById(R.id.et_from_city)
        etToCity = findViewById(R.id.et_to_city)
        etDate = findViewById(R.id.et_date)
        btnSearch = findViewById(R.id.btn_search)
        cardBookings = findViewById(R.id.card_bookings)
    }

    private fun setupClickListeners() {
        btnSearch.setOnClickListener {
            navigateToBusList()
        }

        cardBookings.setOnClickListener {
            // Navigate to bookings activity (placeholder)
        }
    }

    private fun navigateToBusList() {
        val intent = Intent(this, BusListActivity::class.java)
        startActivity(intent)
    }
}