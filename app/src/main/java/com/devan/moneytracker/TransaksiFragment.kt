package com.devan.moneytracker

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.devan.moneytracker.databinding.FragmentTransaksiBinding

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [TransaksiFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class TransaksiFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var _binding: FragmentTransaksiBinding? = null
    private val binding get() = _binding!!

    // Data transaksi global (sebagai simulasi data dari database)
    private val allTransactions = listOf(
        Transaction(1, "Gaji Bulanan", 8500000.0, "1 Des 2025", true),
        Transaction(2, "Bayar Kost/Kontrakan", 2500000.0, "2 Des 2025", false),
        Transaction(3, "Makan Siang", 35000.0, "5 Des 2025", false),
        Transaction(4, "Bonus Proyek", 1500000.0, "6 Des 2025", true),
        Transaction(5, "Beli Sepatu Baru", 800000.0, "7 Des 2025", false),
        Transaction(6, "Tiket Film", 120000.0, "8 Des 2025", false)
    )

    private lateinit var transactionAdapter: TransactionAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTransaksiBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Konfigurasi RecyclerView
        transactionAdapter = TransactionAdapter(allTransactions)
        binding.rvAllTransactions.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = transactionAdapter
            setHasFixedSize(true)
        }

        // 2. Setup Listener Filter
        binding.btnFilterTanggal.setOnClickListener {
            Toast.makeText(context, "Membuka Filter Tanggal...", Toast.LENGTH_SHORT).show()
        }

        binding.btnFilterKategori.setOnClickListener {
            Toast.makeText(context, "Membuka Filter Kategori...", Toast.LENGTH_SHORT).show()
            // Contoh simulasi filter: hanya menampilkan pemasukan
            // filterTransactions(isIncomeOnly = true)
        }

        binding.btnFilterJenis.setOnClickListener {
            Toast.makeText(context, "Membuka Filter Jenis (Pemasukan/Pengeluaran)...", Toast.LENGTH_SHORT).show()
            // TODO: Buka modal pilihan filter jenis
        }
    }

    // Fungsi sederhana untuk simulasi filtering data
    private fun filterTransactions(isIncomeOnly: Boolean? = null) {
        val filteredList = when (isIncomeOnly) {
            true -> allTransactions.filter { it.isIncome }
            false -> allTransactions.filter { !it.isIncome }
            else -> allTransactions // Tidak ada filter
        }

        // Memperbarui data di Adapter (Anda perlu menambahkan fungsi updateList di TransactionAdapter)
        // transactionAdapter.updateList(filteredList)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}