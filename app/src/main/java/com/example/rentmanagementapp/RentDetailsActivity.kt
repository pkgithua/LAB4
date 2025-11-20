package com.example.rentmanagementapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

/**
 * RentDetailsActivity - Displays tenant rent details
 * 
 * Features:
 * - Receives data from MainActivity using getStringExtra()
 * - Displays tenant name and rent amount
 * - Contains PaymentHistoryFragment as bonus feature
 */
class RentDetailsActivity : AppCompatActivity() {

    private lateinit var textViewDetails: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rent_details)

        // Initialize TextView for displaying data
        textViewDetails = findViewById(R.id.textViewDetails)

        // Get Intent that started this activity
        val intent = intent

        // Read data using getStringExtra()
        val tenantName = intent.getStringExtra("TENANT_NAME") ?: "Unknown"
        val rentAmount = intent.getStringExtra("RENT_AMOUNT") ?: "0"

        // Display the received data
        val detailsText = """
            Tenant Name: $tenantName
            Rent Amount: $$rentAmount
        """.trimIndent()

        textViewDetails.text = detailsText

        // BONUS FEATURE: Load PaymentHistoryFragment
        // Check if fragment container exists (for fragment bonus feature)
        if (supportFragmentManager.findFragmentById(R.id.fragmentContainer) == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, PaymentHistoryFragment())
                .commit()
        }
    }
}
