package com.appai.qazaqtrip

object BudgetCalculator {

    fun calculate(
        people: Int,
        days: Int,
        transport: Long,
        hotel: Long,
        food: Long,
        extra: Long
    ): Long {

        val safePeople = people.coerceAtLeast(1)
        val safeDays = days.coerceAtLeast(1)

        val transportTotal =
            transport.coerceAtLeast(0) * safePeople

        val hotelTotal =
            hotel.coerceAtLeast(0) *
                    safePeople * (safeDays - 1)

        val foodTotal =
            food.coerceAtLeast(0) *
                    safePeople * safeDays

        return transportTotal +
                hotelTotal +
                foodTotal +
                extra.coerceAtLeast(0)
    }
}