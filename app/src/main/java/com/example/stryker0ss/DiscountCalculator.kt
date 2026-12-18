package com.example.stryker0ss

class DiscountCalculator {
    fun discountFor(price: Int, isMember: Boolean): Int {
        if (price <= 0) {
            return 0
        }
        val rate = if (isMember) 20 else 10
        return price * rate / 100
    }
}