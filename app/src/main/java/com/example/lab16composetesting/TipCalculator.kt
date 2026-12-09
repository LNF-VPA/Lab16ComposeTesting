package com.example.lab16composetesting

fun calculateTip(amount: Double, tipPercent: Double): Double {
    if (amount <= 0.0 || tipPercent < 0.0) return 0.0
    return (amount * tipPercent) / 100.0
}