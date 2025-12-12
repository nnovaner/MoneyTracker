package com.devan.moneytracker

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.os.Handler
import android.os.Looper

class SplashScreenActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Handler untuk menunda perpindahan ke Login
        Handler(Looper.getMainLooper()).postDelayed({
            // Buat Intent untuk pindah ke LoginActivity
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)

            // Hapus Splash Screen dari stack agar user tidak bisa kembali
            finish()
        }, 2000) // 2000 milidetik = 2 detik
    }
}