package com.devan.moneytracker

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.widget.Toast
import com.devan.moneytracker.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    // --- CREDENTIAL SIMULASI ---
    private val CORRECT_EMAIL = "devan.com"
    private val CORRECT_PASSWORD = "123"
    // ---------------------------

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Logika saat tombol Masuk diklik
        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Email dan Kata Sandi harus diisi.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // --- LOGIKA SIMULASI LOGIN BERHASIL ---
            if (email == CORRECT_EMAIL && password == CORRECT_PASSWORD) {

                Toast.makeText(this, "Login berhasil! Memuat Dashboard...", Toast.LENGTH_SHORT).show()

                // Transisi ke MainActivity
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)

                // Menutup LoginActivity agar user tidak bisa kembali ke halaman login (finish())
                finish()
            } else {
                // Login Gagal
                Toast.makeText(this, "Email atau Kata Sandi salah.", Toast.LENGTH_LONG).show()
            }
        }

        // Koneksi ke RegisterActivity
        binding.tvGotoRegister.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
}