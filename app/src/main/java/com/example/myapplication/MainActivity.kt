package com.example.myapplication

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlin.random.Random

data class Transaction(
    val id: String,
    val name: String,
    val date: String,
    val amount: Double,
    val isIncome: Boolean,
    val icon: String
)

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rvTransactions = findViewById<RecyclerView>(R.id.rvTransactions)
        rvTransactions.layoutManager = LinearLayoutManager(this)

        val transactions = generateMockTransactions()
        rvTransactions.adapter = TransactionAdapter(transactions)
    }

    private fun generateMockTransactions(): List<Transaction> {
        val merchants = listOf(
            Triple("Starbucks Coffee", "☕", false),
            Triple("Apple Music", "🎵", false),
            Triple("Uber Ride", "🚗", false),
            Triple("Salary Deposit", "💰", true),
            Triple("Amazon Shopping", "🛒", false),
            Triple("Netflix Subscription", "🎬", false),
            Triple("Grocery Store", "🥦", false),
            Triple("Freelance Payment", "💻", true),
            Triple("Gym Membership", "🏋️", false),
            Triple("Dinner at Luigi's", "🍝", false)
        )

        return merchants.mapIndexed { index, (name, icon, isIncome) ->
            val amount = if (isIncome) {
                Random.nextDouble(500.0, 5000.0)
            } else {
                Random.nextDouble(5.0, 150.0)
            }

            val daysAgo = Random.nextInt(0, 10)
            val time = "${Random.nextInt(1, 12)}:${String.format("%02d", Random.nextInt(0, 60))} ${if (Random.nextBoolean()) "AM" else "PM"}"
            val dateStr = if (daysAgo == 0) "Today, $time" else if (daysAgo == 1) "Yesterday, $time" else "$daysAgo days ago, $time"

            Transaction(
                id = index.toString(),
                name = name,
                date = dateStr,
                amount = amount,
                isIncome = isIncome,
                icon = icon
            )
        }
    }

    class TransactionAdapter(private val transactions: List<Transaction>) :
        RecyclerView.Adapter<TransactionAdapter.ViewHolder>() {

        class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val tvIcon: TextView = view.findViewById(R.id.tvIcon)
            val tvName: TextView = view.findViewById(R.id.tvTransactionName)
            val tvDate: TextView = view.findViewById(R.id.tvTransactionDate)
            val tvAmount: TextView = view.findViewById(R.id.tvTransactionAmount)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_transaction, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val tx = transactions[position]
            holder.tvIcon.text = tx.icon
            holder.tvName.text = tx.name
            holder.tvDate.text = tx.date

            val amountStr = String.format("$%.2f", tx.amount)
            if (tx.isIncome) {
                holder.tvAmount.text = "+$amountStr"
                holder.tvAmount.setTextColor(Color.parseColor("#4CAF50"))
            } else {
                holder.tvAmount.text = "-$amountStr"
                holder.tvAmount.setTextColor(Color.parseColor("#FF5252"))
            }
        }

        override fun getItemCount() = transactions.size
    }
}
