package com.devan.moneytracker

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
// Impor R untuk mengakses resource (warna)
// Baris ini sudah benar, asalkan nama package-nya 'com.devan.moneytracker'
import com.devan.moneytracker.R
import com.devan.moneytracker.databinding.ItemTransaksiBinding
// Import class Transaction yang kita definisikan sebelumnya
import com.devan.moneytracker.Transaction

class TransactionAdapter(private val transactions: List<Transaction>) :
    RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder>() {

    // Menggunakan ViewBinding untuk akses elemen UI
    inner class TransactionViewHolder(private val binding: ItemTransaksiBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(transaction: Transaction) {
            // Peringatan Hardcoding String diabaikan, fokus pada fungsionalitas
            binding.tvTransactionTitle.text = transaction.title
            binding.tvTransactionDate.text = transaction.date

            // Format dan warna jumlah
            val amountText: String
            val amountColor: Int

            if (transaction.isIncome) {
                amountText = "+ Rp ${String.format("%,.0f", transaction.amount)}"
                // Akses resource warna melalui ContextCompat
                // Pastikan R.color.income_green sudah didefinisikan di colors.xml
                amountColor = ContextCompat.getColor(binding.root.context, R.color.income_green)
            } else {
                amountText = "- Rp ${String.format("%,.0f", transaction.amount)}"
                // Pastikan R.color.expense_red sudah didefinisikan di colors.xml
                amountColor = ContextCompat.getColor(binding.root.context, R.color.expense_red)
            }

            binding.tvTransactionAmount.text = amountText
            binding.tvTransactionAmount.setTextColor(amountColor)

            // Logika ikon (bisa disederhanakan dulu)
            binding.tvCategoryIcon.text = if (transaction.isIncome) "💰" else "🛍️"
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransactionViewHolder {
        // Logika View Binding untuk membuat ViewHolder sudah benar
        val binding = ItemTransaksiBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TransactionViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TransactionViewHolder, position: Int) {
        holder.bind(transactions[position])
    }

    override fun getItemCount() = transactions.size
}