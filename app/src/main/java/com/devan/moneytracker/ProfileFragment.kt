package com.devan.moneytracker

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.fragment.app.Fragment
import com.devan.moneytracker.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Listener untuk Opsi Tema
        binding.optionTheme.setOnClickListener {
            Toast.makeText(requireContext(), "Membuka Pengaturan Tema...", Toast.LENGTH_SHORT).show()
            // TODO: Buka dialog atau activity untuk memilih tema (Light/Dark)
        }

        // Listener untuk Opsi Reset Data
        binding.optionResetData.setOnClickListener {
            // WARNING: Data sensitif. Biasanya membutuhkan konfirmasi Dialog
            Toast.makeText(requireContext(), "Membuka Konfirmasi Reset Data...", Toast.LENGTH_SHORT).show()
        }

        // Listener untuk Opsi Tentang Aplikasi
        binding.optionAbout.setOnClickListener {
            Toast.makeText(requireContext(), "Versi Aplikasi: 1.0.0", Toast.LENGTH_SHORT).show()
        }

        // Listener untuk Tombol Logout
        binding.btnLogout.setOnClickListener {
            Toast.makeText(requireContext(), "Berhasil Keluar! Kembali ke Login.", Toast.LENGTH_SHORT).show()

            // Pindah ke LoginActivity
            val intent = Intent(requireContext(), LoginActivity::class.java)
            // Hapus semua Activity dari stack (clear task)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}