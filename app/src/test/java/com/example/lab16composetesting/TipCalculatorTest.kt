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
    fun calculateTip_negativeAmount_returnsZero() {
        val result = calculateTip(amount = -20.0, tipPercent = 10.0)
        assertEquals(0.0, result, 0.01)
    }
}