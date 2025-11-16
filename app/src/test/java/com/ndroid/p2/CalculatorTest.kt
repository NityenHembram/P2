package com.ndroid.p2

import com.ndroid.p2.testPractice.Calculator
import org.junit.Assert.*
import org.junit.Test


/**
 * Created by Nityen on 07-11-2025.
 */


class CalculatorTest {
    private val calculator = Calculator()

    @Test
    fun addition_isCorrect(){
        val result = calculator.add(3, 4)
        assertEquals(7,result)
    }

    @Test
    fun subtract_isCorrect(){
        val result = calculator.subtract(8,3)
        assertEquals(5,result)
    }

    @Test
    fun multiplication_isCorrect(){
        val result = calculator.multiply(3,4)
        assertEquals(12, result)
    }

    @Test
    fun division_isCorrect(){
        val result = calculator.divide(10,2)
        assertEquals(5, result)
    }

    @Test
    fun divide_byZero_throwException(){
        try {
            val result = calculator.divide(10,0)
            fail("should have throw an exception")
        }catch (e: IllegalArgumentException){
            assertEquals("Cannot divide by zero", e.message)
        }
    }


    @Test
    fun testDifferentAssertion(){
        val result = calculator.add(3,9)

        assertEquals(12, result)
        assertNotEquals(83, result)
        assertTrue(result > 0)
        assertFalse(result < 0)
        assertNotNull(result)
    }






}