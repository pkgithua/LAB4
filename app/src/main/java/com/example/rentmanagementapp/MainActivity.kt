package com.example.rentmanagementapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

/**
 * MainActivity - Entry point of the Rent Management App
 * 
 * Features:
 * - Input fields for tenant name and rent amount
 * - Navigation to RentDetailsActivity using explicit Intent
 * - Passing data between activities using putExtra()
 */
class MainActivity : AppCompatActivity() {

    // UI Components
    private lateinit var editTextTenantName: EditText
    private lateinit var editTextRentAmount: EditText
    private lateinit var buttonNext: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize UI components using findViewById
        editTextTenantName = findViewById(R.id.editTextTenantName)
        editTextRentAmount = findViewById(R.id.editTextRentAmount)
        buttonNext = findViewById(R.id.btnNext)

        // Set click listener for navigation button
        buttonNext.setOnClickListener {
            // Read input values
            val tenantName = editTextTenantName.text.toString().trim()
            val rentAmount = editTextRentAmount.text.toString().trim()

            // Validate inputs
            if (tenantName.isEmpty()) {
                Toast.makeText(this, "Please enter tenant name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (rentAmount.isEmpty()) {
                Toast.makeText(this, "Please enter rent amount", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Create explicit Intent to navigate to RentDetailsActivity
            val intent = Intent(this, RentDetailsActivity::class.java)

            // Pass data using putExtra()
            intent.putExtra("TENANT_NAME", tenantName)
            intent.putExtra("RENT_AMOUNT", rentAmount)

            // Start the activity
            startActivity(intent)
        }
    }
}
