package com.devan.moneytracker

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Toast
import com.devan.moneytracker.databinding.ActivityTambahTransaksiBinding
import java.text.SimpleDateFormat
import java.util.*

class TambahTransaksiActivity : AppCompatActivity() {
    private lateinit var binding: ActivityTambahTransaksiBinding

    // Variabel untuk menyimpan jenis transaksi yang dipilih
    private var transactionType: String = "Pengeluaran" // Default

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTambahTransaksiBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Setup Toolbar untuk tombol kembali (ikon 'X' atau panah)
        binding.toolbarAddTransaction.setNavigationOnClickListener {
            finish() // Menutup activity
        }

        // 2. Set tanggal hari ini sebagai default di input Tanggal
        val today = SimpleDateFormat("dd MMMM yyyy", Locale("in", "ID")).format(Date())
        binding.etDate.setText(today)

        // 3. Set listener untuk Jenis Transaksi
        binding.rgTransactionType.setOnCheckedChangeListener { _, checkedId ->
            transactionType = when (checkedId) {
                R.id.rb_income -> "Pemasukan"
                R.id.rb_expense -> "Pengeluaran"
                else -> "Pengeluaran"
            }
        }

        // 4. Input Tanggal (Simulasi Date Picker)
        binding.etDate.setOnClickListener {
            // TODO: Implementasi Date Picker Dialog di sini
            Toast.makeText(this, "Membuka Pemilih Tanggal...", Toast.LENGTH_SHORT).show()
        }

        // 5. Input Kategori (Simulasi Modal Kategori)
        binding.etCategory.setOnClickListener {
            // TODO: Implementasi Modal Bottom Sheet/Dialog untuk memilih kategori
            Toast.makeText(this, "Membuka Pemilih Kategori...", Toast.LENGTH_SHORT).show()
        }

        // 6. Logika Simpan Transaksi
        binding.btnSaveTransaction.setOnClickListener {
            val amountText = binding.etAmount.text.toString()
            val category = binding.etCategory.text.toString()
            val date = binding.etDate.text.toString()
            val description = binding.etDescription.text.toString()

            // Validasi input
            if (amountText.isEmpty() || category.isEmpty()) {
                Toast.makeText(this, "Nominal dan Kategori harus diisi.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Konversi nominal (Anda harus menangani format mata uang di aplikasi sungguhan)
            val amount = amountText.toDoubleOrNull()
            if (amount == null || amount <= 0) {
                Toast.makeText(this, "Nominal tidak valid.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // SIMULASI PENYIMPANAN DATA
            val logMessage = "Berhasil menyimpan: $transactionType Rp $amount, Kategori: $category, Catatan: $description"
            Toast.makeText(this, logMessage, Toast.LENGTH_LONG).show()

            // Tutup activity setelah berhasil menyimpan
            finish()
        }
    }
}