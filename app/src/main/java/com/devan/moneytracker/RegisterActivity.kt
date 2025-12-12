package com.devan.moneytracker

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.widget.Toast
import com.devan.moneytracker.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Logika saat tombol Kembali diklik
        binding.btnBack.setOnClickListener {
            finish() // Menutup activity ini dan kembali ke Activity sebelumnya (LoginActivity)
        }

        // Logika saat tombol Daftar diklik
        binding.btnRegister.setOnClickListener {
            val name = binding.etName.text.toString()
            val email = binding.etEmailReg.text.toString()
            val password = binding.etPasswordReg.text.toString()

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Semua field harus diisi.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // SIMULASI REGISTRASI BERHASIL
            Toast.makeText(this, "Akun berhasil dibuat! Silakan Masuk.", Toast.LENGTH_LONG).show()

            // Setelah registrasi, kembali ke Login (atau langsung ke Home)
            finish()
        }

        // Logika saat teks Masuk diklik (kembali ke Login)
        binding.tvGotoLogin.setOnClickListener {
            finish()
        }
    }
}