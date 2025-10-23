package com.example.desafioandroid

import com.example.desafioandroid.challenges.logic.plen.countChars
import org.junit.Assert.assertEquals
import org.junit.Test

class CountCharsUnitTest {
    @Test
    fun `given repeating chars then return char count like csv`() {
        val input = "kcbewdjchlikwebcjwdbcjdbcjhbhhhaksnmaagshwbshbw{[]]]][[[#mmnmsnsssaaaaaa"
        val expected = "k,3;c,5;b,7;e,2;w,5;d,3;j,4;h,7;l,1;i,1;a,9;s,7;n,3;m,4;g,1;{,1;[,4;],4;#,1"
        val actual = countChars(input)
        assertEquals(expected, actual)
    }

    @Test
    fun `given repeating chars then return char count like csv2`() {
        val input = "mmbcjkdwbjkcwgfuerwgyufgeiockndwklcnkdbchscgxcvshbqwjkklooooodvsnbb()#(#&#&#*#*"
        val expected = "m,2;b,6;c,7;j,3;k,7;d,4;w,5;g,4;f,2;u,2;e,2;r,1;y,1;i,1;o,6;n,3;l,2;h,2;s,3;x,1;v,2;q,1;(,2;),1;#,5;&,2;*,2"
        val actual = countChars(input)
        assertEquals(expected, actual)
    }

    @Test
    fun `given repeating chars then return char count like csv3`() {
        val input = "    ,,,kwnjkhediehdiuehduiehujhx   kdjekhdkjehdjebdjebdnebdnebdnbd'''[[deheh0008833////"
        val expected = " ,7;,,3;k,5;w,1;n,4;j,6;h,9;e,12;d,12;i,3;u,3;x,1;b,5;',3;[,2;0,3;8,2;3,2;/,4"
        val actual = countChars(input)
        assertEquals(expected, actual)
    }
}