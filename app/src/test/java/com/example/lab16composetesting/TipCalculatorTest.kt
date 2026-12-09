package com.example.lab16composetesting

import org.junit.Assert.assertEquals
import org.junit.Test

class TipCalculatorTest {

    @Test
    fun calculateTip_validValues_returnsExpectedTip() {
        val result = calculateTip(amount = 100.0, tipPercent = 15.0)
        assertEquals(15.0, result, 0.01)
    }

    @Test
    fun calculateTip_roundUp_roundsCeiling() {
        val result = calculateTip(amount = 50.0, tipPercent = 15.0, roundUp = true)
        assertEquals(8.0, result, 0.01)
    }

    @Test
    fun calculateTip_negativeAmount_returnsZero() {
        val result = calculateTip(amount = -20.0, tipPercent = 10.0)
        assertEquals(0.0, result, 0.01)
    }

    @Test
    fun calculateTotal_addsAmountAndTip() {
        val total = calculateTotal(amount = 200.0, tip = 20.0)
        assertEquals(220.0, total, 0.01)
    }
}