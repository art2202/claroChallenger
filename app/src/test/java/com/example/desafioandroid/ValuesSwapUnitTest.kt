package com.example.desafioandroid

import com.example.desafioandroid.challenges.logic.common.valuesSwap
import org.junit.Test

import org.junit.Assert.*

class ValuesSwapUnitTest {
    @Test
    fun `verify if swap values is correct`() {
        val firstValue = 28
        val secondValue = 217

        val swap = valuesSwap(firstValue, secondValue)

        assertEquals(firstValue, swap.second)
        assertEquals(secondValue, swap.first)
    }
}