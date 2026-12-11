package com.appai.qazaqtrip

import org.junit.Assert.assertEquals
import org.junit.Test

class BudgetCalculatorTest {

    @Test
    fun calculate_normalTrip_returnsCorrectBudget() {

        val result = BudgetCalculator.calculate(
            2,
            3,
            15000L,
            8000L,
            4000L,
            5000L
        )

        assertEquals(91000L, result)
    }

    @Test
    fun calculate_oneDayTrip_hasNoHotelCost() {

        val result = BudgetCalculator.calculate(
            1,
            1,
            10000L,
            8000L,
            5000L,
            2000L
        )

        assertEquals(17000L, result)
    }

    @Test
    fun calculate_zeroCosts_returnsZero() {

        val result = BudgetCalculator.calculate(
            2,
            3,
            0L,
            0L,
            0L,
            0L
        )

        assertEquals(0L, result)
    }

    @Test
    fun calculate_groupTrip_returnsCorrectBudget() {

        val result = BudgetCalculator.calculate(
            4,
            5,
            12000L,
            10000L,
            5000L,
            20000L
        )

        assertEquals(328000L, result)
    }

    @Test
    fun calculate_negativeCosts_areIgnored() {

        val result = BudgetCalculator.calculate(
            2,
            3,
            -10000L,
            -5000L,
            -3000L,
            -1000L
        )

        assertEquals(0L, result)
    }

    @Test
    fun calculate_zeroPeople_usesMinimumOne() {

        val result = BudgetCalculator.calculate(
            0,
            2,
            10000L,
            5000L,
            3000L,
            1000L
        )

        assertEquals(22000L, result)
    }

    @Test
    fun calculate_zeroDays_usesMinimumOne() {

        val result = BudgetCalculator.calculate(
            2,
            0,
            10000L,
            5000L,
            3000L,
            1000L
        )

        assertEquals(27000L, result)
    }

    @Test
    fun calculate_largeBudget_supportsLongValues() {

        val result = BudgetCalculator.calculate(
            10,
            10,
            100000000L,
            100000000L,
            100000000L,
            100000000L
        )

        assertEquals(20100000000L, result)
    }
}