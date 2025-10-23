package com.example.desafioandroid

import com.example.desafioandroid.challenges.logic.jr.findGreaterValue
import org.junit.Test

import org.junit.Assert.*

class GreaterNumberUnitTest {

    @Test
    fun `verify greater number in list when is sorted`() {
        val list = listOf(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 20)
        val expected = 20
        val actual = findGreaterValue(list)
        assertEquals(expected, actual)
    }

    @Test
    fun `verify greater number in list when is not sorted`() {
        val list = listOf(4, 3, 9, 15, 0, 34, 2, -1, 7, 12)
        val expected = 34
        val actual = findGreaterValue(list)
        assertEquals(expected, actual)
    }

    @Test
    fun `verify greater number in list when there are repeated numbers`() {
        val list = listOf(4, 3, 9, 4, 0, 35, -1, -1, -1, 12)
        val expected = 35
        val actual = findGreaterValue(list)
        assertEquals(expected, actual)
    }
}