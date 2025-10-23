package com.example.desafioandroid

import com.example.desafioandroid.challenges.logic.sr.maxSlidingWindow
import org.junit.Assert.assertArrayEquals
import org.junit.Test

class MaxSlidingWindowUnitTest {
    @Test
    fun `janela normal`() {
        val nums = intArrayOf(1, 3, -1, -3, 5, 3, 6, 7)
        val k = 3
        val expected = intArrayOf(3, 3, 5, 5, 6, 7)
        assertArrayEquals(expected, maxSlidingWindow(nums, k))
    }

    @Test
    fun `janela tamanho 1`() {
        val nums = intArrayOf(4, 2, 12, 3)
        val k = 1
        val expected = intArrayOf(4, 2, 12, 3)
        assertArrayEquals(expected, maxSlidingWindow(nums, k))
    }

    @Test
    fun `janela igual ao tamanho do array`() {
        val nums = intArrayOf(1, 2, 3, 4, 5)
        val k = 5
        val expected = intArrayOf(5)
        assertArrayEquals(expected, maxSlidingWindow(nums, k))
    }

    @Test
    fun `elementos negativos`() {
        val nums = intArrayOf(-4, -2, -12, -3)
        val k = 2
        val expected = intArrayOf(-2, -2, -3)
        assertArrayEquals(expected, maxSlidingWindow(nums, k))
    }

    @Test
    fun `valores repetidos`() {
        val nums = intArrayOf(2, 2, 2, 2)
        val k = 2
        val expected = intArrayOf(2, 2, 2)
        assertArrayEquals(expected, maxSlidingWindow(nums, k))
    }

    @Test
    fun `lista vazia`() {
        val nums = intArrayOf()
        val k = 3
        val expected = intArrayOf()
        assertArrayEquals(expected, maxSlidingWindow(nums, k))
    }

    @Test
    fun `k igual a zero`() {
        val nums = intArrayOf(1, 2, 3)
        val k = 0
        val expected = intArrayOf()  // ou lançar exceção, dependendo da regra
        assertArrayEquals(expected, maxSlidingWindow(nums, k))
    }

    @Test
    fun `k maior que o tamanho do array`() {
        val nums = intArrayOf(1, 2, 3)
        val k = 5
        val expected = intArrayOf()  // ou lançar exceção
        assertArrayEquals(expected, maxSlidingWindow(nums, k))
    }
}