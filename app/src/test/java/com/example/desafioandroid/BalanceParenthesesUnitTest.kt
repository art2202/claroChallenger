package com.example.desafioandroid

import com.example.desafioandroid.challenges.logic.common.balanceParentheses
import com.example.desafioandroid.challenges.logic.jr.findGreaterValue
import org.junit.Test

import org.junit.Assert.*

class BalanceParenthesesUnitTest {
    @Test
    fun `given balanced parenthesis then return true`() {
        val input = listOf(
            "((((()))))",
            "(()())()(())((()))()",
            "(())(((((((())))))))",
            "(()())()()()()(())((()))(()()()())",
            null
        )
        val expected = true
        assertEquals(expected, balanceParentheses(input[0]))
        assertEquals(expected, balanceParentheses(input[1]))
        assertEquals(expected, balanceParentheses(input[2]))
        assertEquals(expected, balanceParentheses(input[3]))
        assertEquals(expected, balanceParentheses(input[4]))
    }

    @Test
    fun `given not balanced parenthesis then return false`() {
        val input = listOf(
            ")()()()",
            "(()())()(())((()))())",
            "(())(((((((((())))))))",
            "(()()))(()()()()(())((()))(()()()())",
            null
        )
        val expected = false
        assertEquals(expected, balanceParentheses(input[0]))
        assertEquals(expected, balanceParentheses(input[1]))
        assertEquals(expected, balanceParentheses(input[2]))
        assertEquals(expected, balanceParentheses(input[3]))
        assertEquals(expected, balanceParentheses(input[4]))
    }
}