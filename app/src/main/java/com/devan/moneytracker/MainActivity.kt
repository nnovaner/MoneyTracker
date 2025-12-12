package com.devan.moneytracker

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.devan.moneytracker.databinding.ActivityMainBinding

// --- Impor Fragment yang Diperlukan ---
import com.devan.moneytracker.DashboardFragment
import com.devan.moneytracker.TransaksiFragment
import com.devan.moneytracker.WalletFragment
import com.devan.moneytracker.ProfileFragment
// ----------------------------------------


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // --- KOREKSI KRUSIAL: Hapus Import dan Logika EdgeToEdge ---
        // Hapus: import androidx.activity.enableEdgeToEdge
        // Hapus: import androidx.core.view.ViewCompat
        // Hapus: import androidx.core.view.WindowInsetsCompat
        // Anda juga harus menghapus baris ViewCompat.setOnApplyWindowInsetsListener(...) jika ada di sini.
        // ------------------------------------------------------------

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Tampilkan DashboardFragment sebagai default
        if (savedInstanceState == null) {
            replaceFragment(DashboardFragment())
        }

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_dashboard -> replaceFragment(DashboardFragment())
                R.id.nav_transaksi -> replaceFragment(TransaksiFragment())
                R.id.nav_wallet -> replaceFragment(WalletFragment())
                R.id.nav_profile -> replaceFragment(ProfileFragment())
                // Jika ada ID menu yang salah di sini, crash terjadi
                else -> false
            }
            true
        }

        // Logika saat FAB diklik
        binding.fabAddTransaction.setOnClickListener {
            // Buka TambahTransaksiActivity
            val intent = Intent(this, TambahTransaksiActivity::class.java)
            startActivity(intent)
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction().apply {
            replace(R.id.fragment_container, fragment)
            commit()
        }
    }
}