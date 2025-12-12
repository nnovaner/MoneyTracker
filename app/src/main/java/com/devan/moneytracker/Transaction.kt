package com.devan.moneytracker

data class Transaction(
    val id: Int,
    val title: String,
    val amount: Double,
    val date: String,
    val isIncome: Boolean // true jika pemasukan, false jika pengeluaran
)