package com.example.rentmanagementapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.fragment.app.Fragment

/**
 * PaymentHistoryFragment - Bonus feature demonstrating Fragment usage
 * 
 * Displays a simple list of payment history entries
 */
class PaymentHistoryFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the fragment layout
        val view = inflater.inflate(R.layout.fragment_payment_history, container, false)

        // Initialize ListView
        val listViewPayments = view.findViewById<ListView>(R.id.listViewPayments)

        // Dummy payment history data
        val paymentHistory = listOf(
            "January 2024 - Paid - \$1200",
            "December 2023 - Paid - \$1200",
            "November 2023 - Paid - \$1200",
            "October 2023 - Paid - \$1200",
            "September 2023 - Paid - \$1200"
        )

        // Create and set adapter
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_list_item_1,
            paymentHistory
        )
        listViewPayments.adapter = adapter

        return view
    }
}
