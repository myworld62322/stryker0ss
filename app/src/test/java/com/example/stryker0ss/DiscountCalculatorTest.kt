package com.example.stryker0ss

import org.junit.Assert.assertEquals
import org.junit.Test

class DiscountCalculatorTest {
    private val calculator = DiscountCalculator()

    @Test
    fun zeroPriceGivesZero() {
        assertEquals(0, calculator.discountFor(0, true))
    }

    @Test
    fun negativePriceGivesZero() {
        assertEquals(0, calculator.discountFor(-50, true))
    }

    @Test
    fun memberGetsTwentyPercent() {
        assertEquals(20, calculator.discountFor(100, true))
    }

    @Test
    fun nonMemberGetsTenPercent() {
        assertEquals(10, calculator.discountFor(100, false))
    }
}