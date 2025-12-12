package com.devan.moneytracker

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.devan.moneytracker.databinding.FragmentDashboardBinding
import java.util.Locale
import com.devan.moneytracker.Transaction // Pastikan ini diimpor
import com.devan.moneytracker.TransactionAdapter // Pastikan ini diimpor

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    // Menggunakan '!!' (non-null assertion) untuk mengakses binding setelah onCreateView
    private val binding get() = _binding!!

    // Data simulasi
    private val dummyTransactions = listOf(
        Transaction(1, "Gaji Bulanan", 8500000.0, "1 Des 2025", true),
        Transaction(2, "Bayar Kost/Kontrakan", 2500000.0, "2 Des 2025", false),
        Transaction(3, "Makan Siang", 35000.0, "5 Des 2025", false),
        Transaction(4, "Bonus Proyek", 1500000.0, "6 Des 2025", true),
        Transaction(5, "Beli Sepatu Baru", 800000.0, "7 Des 2025", false)
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inflate layout FragmentDashboard.xml
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Hitung dan Tampilkan Saldo dan Ringkasan
        calculateAndDisplayBalance()

        // 2. Konfigurasi RecyclerView untuk Transaksi Terbaru
        setupRecyclerView()
    }

    private fun calculateAndDisplayBalance() {
        val totalIncome = dummyTransactions.filter { it.isIncome }.sumOf { it.amount }
        val totalExpense = dummyTransactions.filter { !it.isIncome }.sumOf { it.amount }
        val currentBalance = totalIncome - totalExpense

        // Format Rupiah
        val localeID = Locale("in", "ID")
        val numberFormat = java.text.NumberFormat.getCurrencyInstance(localeID)
        numberFormat.setMaximumFractionDigits(0)

        // Set teks ke TextViews
        // !!! LOKASI KRITIS: Pastikan ID ini ada di fragment_dashboard.xml
        binding.tvCurrentBalance.text = numberFormat.format(currentBalance)
        binding.tvMonthlyIncome.text = numberFormat.format(totalIncome)
        binding.tvMonthlyExpense.text = numberFormat.format(totalExpense)
    }

    private fun setupRecyclerView() {
        val recentTransactions = dummyTransactions.take(4)
        val adapter = TransactionAdapter(recentTransactions)

        // !!! LOKASI KRITIS: Pastikan ID ini ada di fragment_dashboard.xml
        binding.rvTransactions.apply {
            layoutManager = LinearLayoutManager(context)
            this.adapter = adapter
            setHasFixedSize(true)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // Penting: Hilangkan referensi binding untuk menghindari memory leaks
        _binding = null
    }
}